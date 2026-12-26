package `in`.dobro.bible.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class PreferencesStore(context: Context) {

    private val prefs = context.getSharedPreferences("bible_reader_prefs", Context.MODE_PRIVATE)

    fun loadPosition(): Pair<Int, Int> {
        val bookId = prefs.getInt(KEY_BOOK_ID, 1)
        val chapter = prefs.getInt(KEY_CHAPTER, 1)
        return bookId to chapter
    }

    fun savePosition(bookId: Int, chapter: Int) {
        prefs.edit()
            .putInt(KEY_BOOK_ID, bookId)
            .putInt(KEY_CHAPTER, chapter)
            .apply()
    }

    fun loadSettings(): ReaderSettings {
        val fontSize = prefs.getFloat(KEY_FONT_SIZE, ReaderSettings.DEFAULT_FONT_SIZE_SP)
            .coerceIn(ReaderSettings.MIN_FONT_SIZE_SP, ReaderSettings.MAX_FONT_SIZE_SP)
        val fontFamily = runCatching {
            ReaderFontFamily.valueOf(prefs.getString(KEY_FONT_FAMILY, ReaderFontFamily.SERIF.name)!!)
        }.getOrDefault(ReaderFontFamily.SERIF)
        val lineSpacing = prefs.getFloat(KEY_LINE_SPACING, 1.6f).coerceIn(1.35f, 2.0f)
        val theme = runCatching {
            ReaderThemeMode.valueOf(prefs.getString(KEY_THEME, ReaderThemeMode.SYSTEM.name)!!)
        }.getOrDefault(ReaderThemeMode.SYSTEM)
        return ReaderSettings(
            fontSizeSp = fontSize,
            fontFamily = fontFamily,
            lineHeightMultiplier = lineSpacing,
            themeMode = theme,
        )
    }

    fun saveSettings(settings: ReaderSettings) {
        prefs.edit()
            .putFloat(KEY_FONT_SIZE, settings.fontSizeSp)
            .putString(KEY_FONT_FAMILY, settings.fontFamily.name)
            .putFloat(KEY_LINE_SPACING, settings.lineHeightMultiplier)
            .putString(KEY_THEME, settings.themeMode.name)
            .apply()
    }

    fun loadBookmarks(): List<Bookmark> {
        val raw = prefs.getString(KEY_BOOKMARKS, null) ?: return emptyList()
        return runCatching {
            val arr = JSONArray(raw)
            buildList(arr.length()) {
                for (i in 0 until arr.length()) {
                    val obj = arr.getJSONObject(i)
                    add(
                        Bookmark(
                            bookId = obj.getInt("b"),
                            chapter = obj.getInt("c"),
                            verse = obj.getInt("v"),
                            bookName = obj.optString("n", ""),
                            preview = obj.optString("p", ""),
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveBookmarks(bookmarks: List<Bookmark>) {
        val arr = JSONArray()
        bookmarks.forEach { bm ->
            arr.put(
                JSONObject().apply {
                    put("b", bm.bookId)
                    put("c", bm.chapter)
                    put("v", bm.verse)
                    put("n", bm.bookName)
                    put("p", bm.preview)
                }
            )
        }
        prefs.edit().putString(KEY_BOOKMARKS, arr.toString()).apply()
    }

    private companion object {
        const val KEY_BOOK_ID = "last_book_id"
        const val KEY_CHAPTER = "last_chapter"
        const val KEY_FONT_SIZE = "font_size_sp"
        const val KEY_FONT_FAMILY = "font_family"
        const val KEY_LINE_SPACING = "line_spacing"
        const val KEY_THEME = "theme_mode"
        const val KEY_BOOKMARKS = "bookmarks_json"
    }
}
