package `in`.dobro.bible

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import `in`.dobro.bible.data.BibleMeta
import `in`.dobro.bible.data.BibleRepository
import `in`.dobro.bible.data.Book
import `in`.dobro.bible.data.Bookmark
import `in`.dobro.bible.data.ChapterPage
import `in`.dobro.bible.data.PreferencesStore
import `in`.dobro.bible.data.ReaderFontFamily
import `in`.dobro.bible.data.ReaderSettings
import `in`.dobro.bible.data.ReaderThemeMode
import `in`.dobro.bible.data.SearchHit
import `in`.dobro.bible.data.SearchScope
import `in`.dobro.bible.data.Verse
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BibleUiState(
    val isLoading: Boolean = true,
    val meta: BibleMeta? = null,
    val books: List<Book> = emptyList(),
    val pages: List<ChapterPage> = emptyList(),
    val currentPageIndex: Int = 0,
    val pendingScrollRestore: Pair<Int, Int>? = null,
    val settings: ReaderSettings = ReaderSettings(),
    val bookmarks: List<Bookmark> = emptyList(),
    val selectedVerseKey: String? = null,
    val highlightVerseNumber: Int? = null,
    val highlightTerms: List<String> = emptyList(),
    val searchQuery: String = "",
    val searchScope: SearchScope = SearchScope.ALL,
    val searchResults: List<SearchHit> = emptyList(),
    val searchHighlightTerms: List<String> = emptyList(),
    val isSearching: Boolean = false,
) {
    val currentPage: ChapterPage? get() = pages.getOrNull(currentPageIndex)
    val bookmarkedKeys: Set<String> get() = bookmarks.mapTo(HashSet()) { it.key }
}

class BibleViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BibleRepository(application.applicationContext)
    private val prefs = PreferencesStore(application.applicationContext)

    private val _uiState = MutableStateFlow(
        BibleUiState(
            settings = prefs.loadSettings(),
            bookmarks = prefs.loadBookmarks(),
        )
    )
    val uiState: StateFlow<BibleUiState> = _uiState.asStateFlow()

    private val chapterCache = LinkedHashMap<Pair<Int, Int>, List<Verse>>(10, 0.75f, true)
    private var searchJob: Job? = null
    private var saveSettingsJob: Job? = null
    private var settingsDirty: Boolean = false

    init {
        viewModelScope.launch {
            val meta = repository.loadMeta()
            val books = repository.loadBooks()
            val pages = buildList {
                for (b in books) {
                    for (ch in 1..b.chaptersCount) {
                        add(ChapterPage(b.id, b.name, ch, b.chaptersCount))
                    }
                }
            }
            val savedPos = prefs.loadPosition()
            val startIndex = pages.indexOfFirst {
                it.bookId == savedPos.bookId && it.chapter == savedPos.chapter
            }.takeIf { it >= 0 } ?: 0

            val restoreScroll = if (
                startIndex >= 0 &&
                (savedPos.scrollIndex > 0 || savedPos.scrollOffset > 0)
            ) {
                savedPos.scrollIndex to savedPos.scrollOffset
            } else {
                null
            }

            _uiState.update {
                it.copy(
                    isLoading = false,
                    meta = meta,
                    books = books,
                    pages = pages,
                    currentPageIndex = startIndex,
                    pendingScrollRestore = restoreScroll,
                )
            }
        }
    }

    suspend fun getVerses(bookId: Int, chapter: Int): List<Verse> {
        val key = bookId to chapter
        synchronized(chapterCache) {
            chapterCache[key]?.let { return it }
        }
        val loaded = repository.loadChapter(bookId, chapter)
        synchronized(chapterCache) {
            if (chapterCache.size >= MAX_CACHED_CHAPTERS) {
                val eldest = chapterCache.entries.firstOrNull()?.key
                if (eldest != null) chapterCache.remove(eldest)
            }
            chapterCache[key] = loaded
        }
        return loaded
    }

    fun onTrimMemory() {
        synchronized(chapterCache) {
            chapterCache.clear()
        }
        viewModelScope.launch {
            repository.shrinkMemory()
        }
    }

    fun flushPendingSettings() {
        saveSettingsJob?.cancel()
        if (settingsDirty) {
            settingsDirty = false
            prefs.saveSettings(_uiState.value.settings)
        }
    }

    fun onPageSelected(index: Int) {
        val state = _uiState.value
        val page = state.pages.getOrNull(index) ?: return
        if (state.currentPageIndex == index) return
        prefs.savePosition(page.bookId, page.chapter, scrollIndex = 0, scrollOffset = 0)
        _uiState.update { cur ->
            cur.copy(
                currentPageIndex = index,
                pendingScrollRestore = null,
                selectedVerseKey = null,
                highlightVerseNumber = null,
                highlightTerms = emptyList(),
            )
        }
    }

    fun onScrollPositionChanged(bookId: Int, chapter: Int, scrollIndex: Int, scrollOffset: Int) {
        val current = _uiState.value.currentPage ?: return
        if (current.bookId != bookId || current.chapter != chapter) return
        prefs.savePosition(bookId, chapter, scrollIndex, scrollOffset)
    }

    fun consumePendingScrollRestore() {
        _uiState.update { it.copy(pendingScrollRestore = null) }
    }

    fun navigateTo(
        bookId: Int,
        chapter: Int,
        highlightVerse: Int? = null,
        highlightTerms: List<String> = emptyList(),
    ): Int {
        val idx = _uiState.value.pages.indexOfFirst { it.bookId == bookId && it.chapter == chapter }
        if (idx < 0) return _uiState.value.currentPageIndex
        val initialIdx = if (highlightVerse != null) highlightVerse else 0
        prefs.savePosition(bookId, chapter, scrollIndex = initialIdx, scrollOffset = 0)
        _uiState.update {
            it.copy(
                currentPageIndex = idx,
                pendingScrollRestore = null,
                selectedVerseKey = null,
                highlightVerseNumber = highlightVerse,
                highlightTerms = highlightTerms,
            )
        }
        return idx
    }

    fun goToNextChapter(): ChapterPage? {
        val state = _uiState.value
        val nextIdx = state.currentPageIndex + 1
        if (nextIdx > state.pages.lastIndex) return null
        onPageSelected(nextIdx)
        return state.pages[nextIdx]
    }

    fun goToPreviousChapter(): ChapterPage? {
        val state = _uiState.value
        val prevIdx = state.currentPageIndex - 1
        if (prevIdx < 0) return null
        onPageSelected(prevIdx)
        return state.pages[prevIdx]
    }

    fun goToNextBook(): ChapterPage? {
        val state = _uiState.value
        val curBookId = state.currentPage?.bookId ?: return null
        val curBookIdx = state.books.indexOfFirst { it.id == curBookId }
        if (curBookIdx < 0 || curBookIdx >= state.books.lastIndex) return null
        val nextBook = state.books[curBookIdx + 1]
        val newPageIdx = navigateTo(nextBook.id, 1)
        return state.pages.getOrNull(newPageIdx)
    }

    fun goToPreviousBook(): ChapterPage? {
        val state = _uiState.value
        val curBookId = state.currentPage?.bookId ?: return null
        val curBookIdx = state.books.indexOfFirst { it.id == curBookId }
        if (curBookIdx <= 0) return null
        val prevBook = state.books[curBookIdx - 1]
        val newPageIdx = navigateTo(prevBook.id, 1)
        return state.pages.getOrNull(newPageIdx)
    }

    fun clearHighlight() {
        _uiState.update { it.copy(highlightVerseNumber = null, highlightTerms = emptyList()) }
    }

    fun toggleVerseSelection(verseKey: String?) {
        _uiState.update { state ->
            state.copy(selectedVerseKey = if (state.selectedVerseKey == verseKey) null else verseKey)
        }
    }

    fun toggleBookmark(page: ChapterPage, verse: Verse) {
        val key = "${page.bookId}:${page.chapter}:${verse.verse}"
        _uiState.update { state ->
            val existing = state.bookmarks.any { it.key == key }
            val updated = if (existing) {
                state.bookmarks.filterNot { it.key == key }
            } else {
                listOf(
                    Bookmark(
                        bookId = page.bookId,
                        chapter = page.chapter,
                        verse = verse.verse,
                        bookName = page.bookName,
                        preview = verse.text.take(140),
                    )
                ) + state.bookmarks
            }
            prefs.saveBookmarks(updated)
            state.copy(bookmarks = updated)
        }
    }

    fun removeBookmark(key: String) {
        _uiState.update { state ->
            val updated = state.bookmarks.filterNot { it.key == key }
            prefs.saveBookmarks(updated)
            state.copy(bookmarks = updated)
        }
    }

    fun updateFontSize(sizeSp: Float) {
        val clamped = sizeSp.coerceIn(ReaderSettings.MIN_FONT_SIZE_SP, ReaderSettings.MAX_FONT_SIZE_SP)
        updateSettings(debounced = true) { it.copy(fontSizeSp = clamped) }
    }

    fun updateFontFamily(family: ReaderFontFamily) {
        updateSettings(debounced = false) { it.copy(fontFamily = family) }
    }

    fun updateLineSpacing(multiplier: Float) {
        updateSettings(debounced = false) { it.copy(lineHeightMultiplier = multiplier) }
    }

    fun updateThemeMode(mode: ReaderThemeMode) {
        updateSettings(debounced = false) { it.copy(themeMode = mode) }
    }

    fun resetAppearance() {
        updateSettings(debounced = false) { ReaderSettings() }
    }

    private fun updateSettings(debounced: Boolean, transform: (ReaderSettings) -> ReaderSettings) {
        var updated: ReaderSettings? = null
        _uiState.update { state ->
            transform(state.settings).also {
                updated = it
            }.let { state.copy(settings = it) }
        }
        val toSave = updated ?: return
        if (debounced) {
            settingsDirty = true
            saveSettingsJob?.cancel()
            saveSettingsJob = viewModelScope.launch {
                delay(250)
                settingsDirty = false
                prefs.saveSettings(toSave)
            }
        } else {
            saveSettingsJob?.cancel()
            settingsDirty = false
            prefs.saveSettings(toSave)
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        triggerSearch()
    }

    fun onSearchScopeChanged(scope: SearchScope) {
        _uiState.update { it.copy(searchScope = scope) }
        triggerSearch()
    }

    private fun triggerSearch() {
        searchJob?.cancel()
        val query = _uiState.value.searchQuery
        val scope = _uiState.value.searchScope
        val currentBookId = _uiState.value.currentPage?.bookId ?: 1

        if (query.isBlank()) {
            _uiState.update {
                it.copy(searchResults = emptyList(), searchHighlightTerms = emptyList(), isSearching = false)
            }
            return
        }

        searchJob = viewModelScope.launch {
            _uiState.update { it.copy(isSearching = true) }
            delay(140)
            val (parsed, hits) = repository.search(query, scope, currentBookId)
            _uiState.update {
                it.copy(
                    searchResults = hits,
                    searchHighlightTerms = parsed.highlightTerms,
                    isSearching = false,
                )
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        flushPendingSettings()
        repository.close()
    }

    private companion object {
        const val MAX_CACHED_CHAPTERS = 8
    }
}
