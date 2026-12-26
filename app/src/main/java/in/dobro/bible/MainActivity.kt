package `in`.dobro.bible

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.view.WindowCompat
import `in`.dobro.bible.ui.screens.AppearanceSheet
import `in`.dobro.bible.ui.screens.BookChapterSheet
import `in`.dobro.bible.ui.screens.BookmarksSheet
import `in`.dobro.bible.ui.screens.ReaderScreen
import `in`.dobro.bible.ui.screens.SearchScreen
import `in`.dobro.bible.ui.theme.BibleReaderTheme
import `in`.dobro.bible.ui.theme.LocalReaderPalette

class MainActivity : ComponentActivity() {

    private val viewModel: BibleViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BibleAppRoot(viewModel = viewModel)
        }
    }

    override fun onStop() {
        super.onStop()
        viewModel.flushPendingSettings()
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= TRIM_MEMORY_UI_HIDDEN) {
            viewModel.onTrimMemory()
        }
    }
}

@Composable
private fun BibleAppRoot(viewModel: BibleViewModel) {
    val state by viewModel.uiState.collectAsState()

    var showSearch by rememberSaveable { mutableStateOf(false) }
    var showBooks by rememberSaveable { mutableStateOf(false) }
    var showAppearance by rememberSaveable { mutableStateOf(false) }
    var showBookmarks by rememberSaveable { mutableStateOf(false) }

    BibleReaderTheme(themeMode = state.settings.themeMode) {
        val palette = LocalReaderPalette.current
        val view = LocalView.current

        SideEffect {
            val window = (view.context as? ComponentActivity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !palette.isDark
                isAppearanceLightNavigationBars = !palette.isDark
            }
        }

        val meta = state.meta
        if (state.isLoading || meta == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(palette.background),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(color = palette.accent)
            }
            return@BibleReaderTheme
        }

        val layoutDir = if (meta.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
        CompositionLocalProvider(LocalLayoutDirection provides layoutDir) {
            if (showSearch) {
                BackHandler { showSearch = false }
                SearchScreen(
                    meta = meta,
                    settings = state.settings,
                    query = state.searchQuery,
                    scope = state.searchScope,
                    results = state.searchResults,
                    highlightTerms = state.searchHighlightTerms,
                    isSearching = state.isSearching,
                    onQueryChange = viewModel::onSearchQueryChanged,
                    onScopeChange = viewModel::onSearchScopeChanged,
                    onHitClick = { hit ->
                        viewModel.navigateTo(
                            bookId = hit.bookId,
                            chapter = hit.chapter,
                            highlightVerse = hit.verse,
                            highlightTerms = state.searchHighlightTerms,
                        )
                        showSearch = false
                    },
                    onClose = { showSearch = false },
                )
            } else {
                ReaderScreen(
                    state = state,
                    meta = meta,
                    loadVerses = viewModel::getVerses,
                    onPageSelected = viewModel::onPageSelected,
                    onNextChapter = viewModel::goToNextChapter,
                    onPreviousChapter = viewModel::goToPreviousChapter,
                    onNextBook = viewModel::goToNextBook,
                    onPreviousBook = viewModel::goToPreviousBook,
                    onFontSizeChange = viewModel::updateFontSize,
                    onScrollPositionChanged = viewModel::onScrollPositionChanged,
                    onConsumeScrollRestore = viewModel::consumePendingScrollRestore,
                    onOpenBooks = { showBooks = true },
                    onOpenSearch = { showSearch = true },
                    onOpenAppearance = { showAppearance = true },
                    onOpenBookmarks = { showBookmarks = true },
                    onToggleVerseSelection = viewModel::toggleVerseSelection,
                    onToggleBookmark = viewModel::toggleBookmark,
                )
            }

            if (showBooks) {
                val cur = state.currentPage
                BookChapterSheet(
                    meta = meta,
                    books = state.books,
                    currentBookId = cur?.bookId ?: 1,
                    currentChapter = cur?.chapter ?: 1,
                    onSelect = { bookId, chapter ->
                        viewModel.navigateTo(bookId, chapter)
                        showBooks = false
                    },
                    onDismiss = { showBooks = false },
                )
            }

            if (showAppearance) {
                AppearanceSheet(
                    meta = meta,
                    settings = state.settings,
                    onFontSizeChange = viewModel::updateFontSize,
                    onFontFamilyChange = viewModel::updateFontFamily,
                    onLineSpacingChange = viewModel::updateLineSpacing,
                    onThemeModeChange = viewModel::updateThemeMode,
                    onReset = viewModel::resetAppearance,
                    onDismiss = { showAppearance = false },
                )
            }

            if (showBookmarks) {
                BookmarksSheet(
                    meta = meta,
                    bookmarks = state.bookmarks,
                    onSelect = { bm ->
                        viewModel.navigateTo(bm.bookId, bm.chapter, highlightVerse = bm.verse)
                        showBookmarks = false
                    },
                    onRemove = viewModel::removeBookmark,
                    onDismiss = { showBookmarks = false },
                )
            }
        }
    }
}
