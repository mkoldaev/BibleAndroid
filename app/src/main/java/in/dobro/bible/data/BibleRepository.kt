package `in`.dobro.bible.data

import android.content.Context
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.sqlite.execSQL
import `in`.dobro.bible.BuildConfig
import `in`.dobro.bible.search.ParsedQuery
import `in`.dobro.bible.search.QueryBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

class BibleRepository(private val context: Context) {

    private val driver = BundledSQLiteDriver()
    private val dbMutex = Mutex()
    private var connection: SQLiteConnection? = null
    private var cachedMeta: BibleMeta? = null
    private var cachedBooks: List<Book>? = null

    private fun ensureDatabaseFile(): File {
        val dbName = "bible_${BuildConfig.BIBLE_LANG}_v${BuildConfig.DB_VERSION}.db"
        val target = File(context.filesDir, dbName)
        if (!target.exists() || target.length() < 1024L) {
            // Удаляем устаревшие копии БД от прошлых версий
            context.filesDir.listFiles { f ->
                f.name.startsWith("bible_") && f.name.endsWith(".db") && f.name != dbName
            }?.forEach { it.delete() }

            val tmp = File(context.filesDir, "$dbName.tmp")
            context.assets.open("bible.db").use { input ->
                tmp.outputStream().use { output ->
                    input.copyTo(output, bufferSize = 64 * 1024)
                }
            }
            if (target.exists()) target.delete()
            tmp.renameTo(target)
        }
        return target
    }

    private fun openConnectionLocked(): SQLiteConnection {
        connection?.let { return it }
        val dbFile = ensureDatabaseFile()
        val conn = driver.open(dbFile.absolutePath)
        // Оптимизация памяти под read-only БД: лимит кэша 1.5 МБ вместо 8 МБ по умолчанию
        runCatching {
            conn.execSQL("PRAGMA query_only = ON;")
            conn.execSQL("PRAGMA cache_size = -1500;")
            conn.execSQL("PRAGMA temp_store = MEMORY;")
            conn.execSQL("PRAGMA mmap_size = 0;")
        }
        connection = conn
        return conn
    }

    suspend fun shrinkMemory() = withContext(Dispatchers.IO) {
        dbMutex.withLock {
            connection?.let { conn ->
                runCatching { conn.execSQL("PRAGMA shrink_memory;") }
            }
        }
    }

    suspend fun loadMeta(): BibleMeta = withContext(Dispatchers.IO) {
        cachedMeta?.let { return@withContext it }
        dbMutex.withLock {
            cachedMeta?.let { return@withLock it }
            val conn = openConnectionLocked()
            val map = mutableMapOf<String, String>()
            conn.prepare("SELECT key, value FROM meta").use { stmt ->
                while (stmt.step()) {
                    map[stmt.getText(0)] = stmt.getText(1)
                }
            }
            BibleMeta(
                langCode = map["lang_code"] ?: BuildConfig.BIBLE_LANG,
                nativeName = map["native_name"] ?: "",
                translationName = map["translation_name"] ?: "",
                chapterLabel = map["chapter_label"] ?: "Chapter",
                psalmLabel = map["psalm_label"] ?: "Psalm",
                isRtl = map["is_rtl"] == "1",
                ftsTokenizer = map["fts_tokenizer"] ?: "unicode61",
                useYoNorm = map["use_yo_norm"] == "1",
                ui = map,
            ).also { cachedMeta = it }
        }
    }

    suspend fun loadBooks(): List<Book> = withContext(Dispatchers.IO) {
        cachedBooks?.let { return@withContext it }
        dbMutex.withLock {
            cachedBooks?.let { return@withLock it }
            val conn = openConnectionLocked()
            val list = mutableListOf<Book>()
            conn.prepare("SELECT id, name, chapters_count FROM books ORDER BY id").use { stmt ->
                while (stmt.step()) {
                    list.add(
                        Book(
                            id = stmt.getInt(0),
                            name = stmt.getText(1),
                            chaptersCount = stmt.getInt(2),
                        )
                    )
                }
            }
            list.also { cachedBooks = it }
        }
    }

    suspend fun loadChapter(bookId: Int, chapter: Int): List<Verse> = withContext(Dispatchers.IO) {
        dbMutex.withLock {
            val conn = openConnectionLocked()
            val result = mutableListOf<Verse>()
            conn.prepare(
                "SELECT id, book_id, chapter, verse, text FROM verses " +
                    "WHERE book_id = ? AND chapter = ? ORDER BY verse"
            ).use { stmt ->
                stmt.bindInt(1, bookId)
                stmt.bindInt(2, chapter)
                while (stmt.step()) {
                    result.add(
                        Verse(
                            id = stmt.getInt(0),
                            bookId = stmt.getInt(1),
                            chapter = stmt.getInt(2),
                            verse = stmt.getInt(3),
                            text = stmt.getText(4),
                        )
                    )
                }
            }
            result
        }
    }

    suspend fun search(
        rawQuery: String,
        scope: SearchScope,
        currentBookId: Int,
        limit: Int = 250,
    ): Pair<ParsedQuery, List<SearchHit>> = withContext(Dispatchers.IO) {
        val meta = loadMeta()
        val parsed = QueryBuilder.build(
            rawQuery = rawQuery,
            ftsTokenizer = meta.ftsTokenizer,
            useYoNorm = meta.useYoNorm,
            isRtl = meta.isRtl,
        )
        if (parsed.ftsQuery == null && parsed.likeFallbackTerms.isEmpty()) {
            return@withContext parsed to emptyList()
        }

        val scopeClause = when (scope) {
            SearchScope.ALL -> ""
            SearchScope.OLD_TESTAMENT -> " AND v.book_id <= 39"
            SearchScope.NEW_TESTAMENT -> " AND v.book_id >= 40"
            SearchScope.CURRENT_BOOK -> " AND v.book_id = $currentBookId"
        }

        val hits = dbMutex.withLock {
            val conn = openConnectionLocked()
            val list = mutableListOf<SearchHit>()

            if (parsed.ftsQuery != null) {
                val sql = """
                    SELECT v.id, v.book_id, b.name, v.chapter, v.verse, v.text
                    FROM verses_fts f
                    JOIN verses v ON v.id = f.rowid
                    JOIN books b ON b.id = v.book_id
                    WHERE verses_fts MATCH ?$scopeClause
                    ORDER BY bm25(verses_fts), v.id
                    LIMIT ?
                """.trimIndent()
                runCatching {
                    conn.prepare(sql).use { stmt ->
                        stmt.bindText(1, parsed.ftsQuery)
                        stmt.bindInt(2, limit)
                        while (stmt.step()) {
                            list.add(
                                SearchHit(
                                    verseId = stmt.getInt(0),
                                    bookId = stmt.getInt(1),
                                    bookName = stmt.getText(2),
                                    chapter = stmt.getInt(3),
                                    verse = stmt.getInt(4),
                                    text = stmt.getText(5),
                                )
                            )
                        }
                    }
                }
            } else if (parsed.likeFallbackTerms.isNotEmpty()) {
                val likeClauses = parsed.likeFallbackTerms.joinToString(" AND ") { "lower(v.text) LIKE ?" }
                val sql = """
                    SELECT v.id, v.book_id, b.name, v.chapter, v.verse, v.text
                    FROM verses v
                    JOIN books b ON b.id = v.book_id
                    WHERE $likeClauses$scopeClause
                    ORDER BY v.id
                    LIMIT ?
                """.trimIndent()
                conn.prepare(sql).use { stmt ->
                    parsed.likeFallbackTerms.forEachIndexed { idx, term ->
                        stmt.bindText(idx + 1, "%$term%")
                    }
                    stmt.bindInt(parsed.likeFallbackTerms.size + 1, limit)
                    while (stmt.step()) {
                        list.add(
                            SearchHit(
                                verseId = stmt.getInt(0),
                                bookId = stmt.getInt(1),
                                bookName = stmt.getText(2),
                                chapter = stmt.getInt(3),
                                verse = stmt.getInt(4),
                                text = stmt.getText(5),
                            )
                        )
                    }
                }
            }
            list
        }

        parsed to hits
    }

    fun close() {
        runCatching { connection?.close() }
        connection = null
    }
}
