package `in`.dobro.bible.data

data class BibleMeta(
    val langCode: String,
    val nativeName: String,
    val translationName: String,
    val chapterLabel: String,
    val psalmLabel: String,
    val isRtl: Boolean,
    val ftsTokenizer: String,
    val useYoNorm: Boolean,
    val ui: Map<String, String>,
) {
    fun str(key: String, fallback: String): String = ui[key] ?: fallback
}

data class Book(
    val id: Int,
    val name: String,
    val chaptersCount: Int,
)

data class Verse(
    val id: Int,
    val bookId: Int,
    val chapter: Int,
    val verse: Int,
    val text: String,
)

data class ChapterPage(
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val totalChaptersInBook: Int,
)

data class ReadingPosition(
    val bookId: Int = 1,
    val chapter: Int = 1,
    val scrollIndex: Int = 0,
    val scrollOffset: Int = 0,
)

data class SearchHit(
    val verseId: Int,
    val bookId: Int,
    val bookName: String,
    val chapter: Int,
    val verse: Int,
    val text: String,
)

enum class SearchScope {
    ALL,
    OLD_TESTAMENT,
    NEW_TESTAMENT,
    CURRENT_BOOK,
}

data class Bookmark(
    val bookId: Int,
    val chapter: Int,
    val verse: Int,
    val bookName: String,
    val preview: String,
) {
    val key: String get() = "$bookId:$chapter:$verse"
}

enum class ReaderThemeMode {
    SYSTEM,
    PAPER,
    LIGHT,
    DARK,
}

enum class ReaderFontFamily {
    SERIF,
    SANS,
}

data class ReaderSettings(
    val fontSizeSp: Float = DEFAULT_FONT_SIZE_SP,
    val fontFamily: ReaderFontFamily = ReaderFontFamily.SANS,
    val lineHeightMultiplier: Float = 1.55f,
    val themeMode: ReaderThemeMode = ReaderThemeMode.SYSTEM,
) {
    companion object {
        const val DEFAULT_FONT_SIZE_SP = 17f
        const val MIN_FONT_SIZE_SP = 13f
        const val MAX_FONT_SIZE_SP = 36f
    }
}
