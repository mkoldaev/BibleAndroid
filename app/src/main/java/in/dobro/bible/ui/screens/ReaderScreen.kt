package `in`.dobro.bible.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.dobro.bible.BibleUiState
import `in`.dobro.bible.data.BibleMeta
import `in`.dobro.bible.data.ChapterPage
import `in`.dobro.bible.data.ReaderFontFamily
import `in`.dobro.bible.data.ReaderSettings
import `in`.dobro.bible.data.Verse
import `in`.dobro.bible.ui.components.buildHighlightedVerse
import `in`.dobro.bible.ui.components.readerGestures
import `in`.dobro.bible.ui.theme.LocalReaderPalette
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun ReaderScreen(
    state: BibleUiState,
    meta: BibleMeta,
    loadVerses: suspend (Int, Int) -> List<Verse>,
    onPageSelected: (Int) -> Unit,
    onNextChapter: () -> ChapterPage?,
    onPreviousChapter: () -> ChapterPage?,
    onNextBook: () -> ChapterPage?,
    onPreviousBook: () -> ChapterPage?,
    onFontSizeChange: (Float) -> Unit,
    onScrollPositionChanged: (bookId: Int, chapter: Int, scrollIndex: Int, scrollOffset: Int) -> Unit,
    onConsumeScrollRestore: () -> Unit,
    onOpenBooks: () -> Unit,
    onOpenSearch: () -> Unit,
    onOpenAppearance: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onToggleVerseSelection: (String?) -> Unit,
    onToggleBookmark: (ChapterPage, Verse) -> Unit,
) {
    val palette = LocalReaderPalette.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val pagerState = rememberPagerState(
        initialPage = state.currentPageIndex.coerceIn(0, (state.pages.size - 1).coerceAtLeast(0)),
        pageCount = { state.pages.size },
    )

    // Синхронизируем свайпы пользователя -> ViewModel
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.currentPage }
            .distinctUntilChanged()
            .collect { pageIdx ->
                onPageSelected(pageIdx)
            }
    }

    // Синхронизируем программные переходы (выбор книги / жесты / поиск / закладки) -> Pager
    LaunchedEffect(state.currentPageIndex) {
        if (state.pages.isNotEmpty() && pagerState.currentPage != state.currentPageIndex) {
            if (kotlin.math.abs(pagerState.currentPage - state.currentPageIndex) == 1) {
                pagerState.animateScrollToPage(state.currentPageIndex)
            } else {
                pagerState.scrollToPage(state.currentPageIndex)
            }
        }
    }

    val currentPage = state.currentPage
    val bookmarkedKeys = remember(state.bookmarks) { state.bookmarkedKeys }

    // Краткая строгая плашка-подсказка при жесте зума или смены книги
    var gestureHudText by remember { mutableStateOf<String?>(null) }
    var gestureHudNonce by remember { mutableStateOf(0) }
    LaunchedEffect(gestureHudNonce) {
        if (gestureHudText != null) {
            delay(1100)
            gestureHudText = null
        }
    }
    fun showHud(text: String) {
        gestureHudText = text
        gestureHudNonce++
    }

    // Текущий выделенный стих для нижней панели действий
    var selectedVerseData by remember { mutableStateOf<Pair<ChapterPage, Verse>?>(null) }
    LaunchedEffect(state.selectedVerseKey) {
        if (state.selectedVerseKey == null) {
            selectedVerseData = null
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // 1. Строгая плоская верхняя панель
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            // Кнопка выбора книги и главы
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onOpenBooks)
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = if (currentPage != null) "${currentPage.bookName} ${currentPage.chapter}" else meta.nativeName,
                    fontSize = 18.sp,
                    fontFamily = FontFamily.SansSerif,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.textPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Filled.KeyboardArrowDown,
                    contentDescription = null,
                    tint = palette.textSecondary,
                    modifier = Modifier.size(18.dp),
                )
            }

            // Строгие иконки справа: Поиск, Aa (шрифт/тема), Закладки
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onOpenSearch) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = meta.str("ui_search_title", "Search"),
                        tint = palette.textPrimary,
                        modifier = Modifier.size(21.dp),
                    )
                }

                Box(
                    modifier = Modifier
                        .clickable(onClick = onOpenAppearance)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "Aa",
                        fontSize = 16.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                    )
                }

                IconButton(onClick = onOpenBookmarks) {
                    Icon(
                        imageVector = if (state.bookmarks.isNotEmpty()) Icons.Filled.Star else Icons.Outlined.Star,
                        contentDescription = meta.str("ui_bookmarks_title", "Bookmarks"),
                        tint = if (state.bookmarks.isNotEmpty()) palette.accent else palette.textSecondary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }

            // Строгий плавающий индикатор жеста (шрифт / книга / глава)
            AnimatedVisibility(
                visible = gestureHudText != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = palette.surfaceElevated.copy(alpha = 0.94f),
                    border = BorderStroke(0.5.dp, palette.accent.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = gestureHudText.orEmpty(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
            }
        }

        HorizontalDivider(color = palette.divider, thickness = 0.5.dp)

        // 2. Полотно чтения глав (HorizontalPager + мультитач жесты)
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .readerGestures(
                    currentFontSizeSp = state.settings.fontSizeSp,
                    onNextChapter = {
                        onNextChapter()?.let { next ->
                            val chLabel = if (next.bookId == 19) meta.psalmLabel else meta.chapterLabel
                            showHud("${next.bookName} · $chLabel ${next.chapter}")
                        }
                    },
                    onPreviousChapter = {
                        onPreviousChapter()?.let { prev ->
                            val chLabel = if (prev.bookId == 19) meta.psalmLabel else meta.chapterLabel
                            showHud("${prev.bookName} · $chLabel ${prev.chapter}")
                        }
                    },
                    onNextBook = {
                        onNextBook()?.let { next ->
                            showHud(next.bookName)
                        }
                    },
                    onPreviousBook = {
                        onPreviousBook()?.let { prev ->
                            showHud(prev.bookName)
                        }
                    },
                    onFontSizeChange = { newSize ->
                        onFontSizeChange(newSize)
                        showHud("${newSize.roundToInt()} pt")
                    },
                ),
        ) {
            if (state.pages.isNotEmpty()) {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    userScrollEnabled = false,
                    beyondViewportPageCount = 1,
                ) { pageIndex ->
                    val page = state.pages[pageIndex]
                    val isCurrent = pageIndex == state.currentPageIndex
                    ChapterPageView(
                        page = page,
                        meta = meta,
                        settings = state.settings,
                        loadVerses = loadVerses,
                        isCurrent = isCurrent,
                        pendingScrollRestore = if (isCurrent) state.pendingScrollRestore else null,
                        onScrollPositionChanged = onScrollPositionChanged,
                        onConsumeScrollRestore = onConsumeScrollRestore,
                        bookmarkedKeys = bookmarkedKeys,
                        selectedVerseKey = if (isCurrent) state.selectedVerseKey else null,
                        highlightVerseNumber = if (isCurrent) state.highlightVerseNumber else null,
                        highlightTerms = if (isCurrent) state.highlightTerms else emptyList(),
                        onVerseTap = { verse ->
                            val key = "${page.bookId}:${page.chapter}:${verse.verse}"
                            if (state.selectedVerseKey == key) {
                                onToggleVerseSelection(null)
                                selectedVerseData = null
                            } else {
                                onToggleVerseSelection(key)
                                selectedVerseData = page to verse
                            }
                        },
                    )
                }
            }

            // Строгий плавающий индикатор жеста (шрифт / книга / глава)
            AnimatedVisibility(
                visible = gestureHudText != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = palette.surfaceElevated.copy(alpha = 0.94f),
                    border = BorderStroke(0.5.dp, palette.accent.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = gestureHudText.orEmpty(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
            }
        }

        // 3. Панель действий для выделенного стиха (или тонкая строка навигации)
        val activeSelection = selectedVerseData
        HorizontalDivider(color = palette.divider, thickness = 0.5.dp)

        if (activeSelection != null && state.selectedVerseKey != null) {
            val (selPage, selVerse) = activeSelection
            val isBookmarked = bookmarkedKeys.contains("${selPage.bookId}:${selPage.chapter}:${selVerse.verse}")
            val formattedText = "${selPage.bookName} ${selPage.chapter}:${selVerse.verse} — ${selVerse.text}"

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(palette.surface)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "${selPage.bookName} ${selPage.chapter}:${selVerse.verse}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ActionPill(
                        label = meta.str("ui_copy", "Copy"),
                        onClick = {
                            copyToClipboard(context, formattedText)
                            Toast.makeText(context, meta.str("ui_copied", "Copied"), Toast.LENGTH_SHORT).show()
                            onToggleVerseSelection(null)
                        },
                    )
                    ActionPill(
                        label = meta.str("ui_share", "Share"),
                        onClick = {
                            shareVerse(context, formattedText)
                            onToggleVerseSelection(null)
                        },
                    )
                    ActionPill(
                        label = if (isBookmarked) "★" else "☆",
                        highlighted = isBookmarked,
                        onClick = { onToggleBookmark(selPage, selVerse) },
                    )
                }
            }

            // Строгий плавающий индикатор жеста (шрифт / книга / глава)
            AnimatedVisibility(
                visible = gestureHudText != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = palette.surfaceElevated.copy(alpha = 0.94f),
                    border = BorderStroke(0.5.dp, palette.accent.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = gestureHudText.orEmpty(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
            }
        } else {
            // Тонкая нижняя строка навигации по главам (в стиле BibleFullSearch)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .background(palette.background)
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                IconButton(
                    onClick = {
                        if (pagerState.currentPage > 0) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) }
                        }
                    },
                    enabled = pagerState.currentPage > 0,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = null,
                        tint = if (pagerState.currentPage > 0) palette.textSecondary else palette.divider,
                    )
                }

                if (currentPage != null) {
                    val chLabel = if (currentPage.bookId == 19) meta.psalmLabel else meta.chapterLabel
                    Text(
                        text = "${currentPage.bookName} · $chLabel ${currentPage.chapter} / ${currentPage.totalChaptersInBook}",
                        fontSize = 12.sp,
                        color = palette.textSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .weight(1f)
                            .clickable(onClick = onOpenBooks),
                        textAlign = TextAlign.Center,
                    )
                }

                IconButton(
                    onClick = {
                        if (pagerState.currentPage < state.pages.lastIndex) {
                            scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                        }
                    },
                    enabled = pagerState.currentPage < state.pages.lastIndex,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = if (pagerState.currentPage < state.pages.lastIndex) palette.textSecondary else palette.divider,
                    )
                }
            }

            // Строгий плавающий индикатор жеста (шрифт / книга / глава)
            AnimatedVisibility(
                visible = gestureHudText != null,
                enter = fadeIn(),
                exit = fadeOut(),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = palette.surfaceElevated.copy(alpha = 0.94f),
                    border = BorderStroke(0.5.dp, palette.accent.copy(alpha = 0.5f)),
                ) {
                    Text(
                        text = gestureHudText.orEmpty(),
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = palette.textPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun ChapterPageView(
    page: ChapterPage,
    meta: BibleMeta,
    settings: ReaderSettings,
    loadVerses: suspend (Int, Int) -> List<Verse>,
    isCurrent: Boolean,
    pendingScrollRestore: Pair<Int, Int>?,
    onScrollPositionChanged: (bookId: Int, chapter: Int, scrollIndex: Int, scrollOffset: Int) -> Unit,
    onConsumeScrollRestore: () -> Unit,
    bookmarkedKeys: Set<String>,
    selectedVerseKey: String?,
    highlightVerseNumber: Int?,
    highlightTerms: List<String>,
    onVerseTap: (Verse) -> Unit,
) {
    val palette = LocalReaderPalette.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val listState = rememberLazyListState()
    var verses by remember(page.bookId, page.chapter) { mutableStateOf<List<Verse>>(emptyList()) }

    LaunchedEffect(page.bookId, page.chapter) {
        verses = loadVerses(page.bookId, page.chapter)
    }

    // Восстанавливаем точную позицию курсора при повторном запуске приложения
    LaunchedEffect(verses, pendingScrollRestore, isCurrent) {
        val restore = pendingScrollRestore ?: return@LaunchedEffect
        if (!isCurrent || verses.isEmpty()) return@LaunchedEffect
        val maxIdx = verses.size // item 0 — заголовок, 1..verses.size — стихи
        val targetIdx = restore.first.coerceIn(0, maxIdx)
        val targetOffset = restore.second.coerceAtLeast(0)
        listState.scrollToItem(targetIdx, targetOffset)
        onConsumeScrollRestore()
    }

    // Автоскролл к найденному стиху при переходе из поиска или закладок
    LaunchedEffect(verses, highlightVerseNumber) {
        val target = highlightVerseNumber ?: return@LaunchedEffect
        val idx = verses.indexOfFirst { it.verse == target }
        if (idx >= 0) {
            listState.scrollToItem(idx + 1)
            onScrollPositionChanged(page.bookId, page.chapter, idx + 1, 0)
        }
    }

    // Сохраняем позицию прокрутки после каждой остановки скролла
    LaunchedEffect(listState, isCurrent, page.bookId, page.chapter) {
        if (!isCurrent) return@LaunchedEffect
        snapshotFlow { listState.isScrollInProgress }
            .distinctUntilChanged()
            .collect { scrolling ->
                if (!scrolling && verses.isNotEmpty() && pendingScrollRestore == null) {
                    onScrollPositionChanged(
                        page.bookId,
                        page.chapter,
                        listState.firstVisibleItemIndex,
                        listState.firstVisibleItemScrollOffset,
                    )
                }
            }
    }

    // Гарантированно сохраняем позицию курсора при уходе в фон / выходе из приложения
    DisposableEffect(lifecycleOwner, isCurrent, page.bookId, page.chapter) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP && isCurrent && verses.isNotEmpty()) {
                onScrollPositionChanged(
                    page.bookId,
                    page.chapter,
                    listState.firstVisibleItemIndex,
                    listState.firstVisibleItemScrollOffset,
                )
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    val bodyFont = if (settings.fontFamily == ReaderFontFamily.SERIF) FontFamily.Serif else FontFamily.SansSerif
    val fontSize = settings.fontSizeSp.sp
    val lineHeight = (settings.fontSizeSp * settings.lineHeightMultiplier).sp
    val verseNumSize = (settings.fontSizeSp * 0.72f).coerceIn(10f, 16f).sp

    LazyColumn(
        state = listState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 20.dp, bottom = 48.dp),
    ) {
        // Строгий книжный заголовок главы
        item(key = "header_${page.bookId}_${page.chapter}") {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = page.bookName,
                    fontSize = (settings.fontSizeSp + 5f).coerceIn(21f, 32f).sp,
                    fontFamily = bodyFont,
                    fontWeight = FontWeight.SemiBold,
                    color = palette.textPrimary,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(4.dp))
                val chTitle = if (page.bookId == 19) {
                    "${meta.psalmLabel} ${page.chapter}"
                } else {
                    "${meta.chapterLabel} ${page.chapter}"
                }
                Text(
                    text = chTitle,
                    fontSize = 13.sp,
                    letterSpacing = 0.8.sp,
                    color = palette.accent,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .width(44.dp)
                        .height(1.dp)
                        .background(palette.accent.copy(alpha = 0.45f)),
                )
            }
        }

        items(verses, key = { it.id }) { verse ->
            val vKey = "${page.bookId}:${page.chapter}:${verse.verse}"
            val isSelected = selectedVerseKey == vKey
            val isHighlighted = highlightVerseNumber == verse.verse
            val isBookmarked = bookmarkedKeys.contains(vKey)

            val rowBg = when {
                isSelected -> palette.selectionBg
                isHighlighted -> palette.selectionBg.copy(alpha = 0.75f)
                else -> Color.Transparent
            }

            val annotatedBody = remember(verse.text, highlightTerms, isHighlighted, palette) {
                val contentText = if (isHighlighted && highlightTerms.isNotEmpty()) {
                    buildHighlightedVerse(
                        text = verse.text,
                        terms = highlightTerms,
                        useYoNorm = meta.useYoNorm,
                        matchBg = palette.matchBg,
                        matchText = palette.matchText,
                    )
                } else {
                    buildAnnotatedString { append(verse.text) }
                }

                buildAnnotatedString {
                    withStyle(
                        SpanStyle(
                            fontSize = verseNumSize,
                            fontFamily = FontFamily.SansSerif,
                            fontWeight = FontWeight.Medium,
                            color = palette.verseNumber,
                            baselineShift = BaselineShift(0.22f),
                        )
                    ) {
                        append("${verse.verse} ")
                    }
                    append(contentText)
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(rowBg)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                    ) { onVerseTap(verse) }
                    .padding(horizontal = 20.dp, vertical = 5.dp),
            ) {
                if (isBookmarked) {
                    Box(
                        modifier = Modifier
                            .padding(end = 8.dp, top = 4.dp)
                            .width(2.5.dp)
                            .height((settings.fontSizeSp * 1.15f).dp)
                            .background(palette.accent, RoundedCornerShape(2.dp)),
                    )
                }
                Text(
                    text = annotatedBody,
                    fontSize = fontSize,
                    lineHeight = lineHeight,
                    fontFamily = bodyFont,
                    color = palette.textPrimary,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun ActionPill(
    label: String,
    highlighted: Boolean = false,
    onClick: () -> Unit,
) {
    val palette = LocalReaderPalette.current
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        color = if (highlighted) palette.selectionBg else palette.background,
        border = BorderStroke(0.5.dp, if (highlighted) palette.accent else palette.divider),
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium,
            color = if (highlighted) palette.accent else palette.textPrimary,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
        )
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText("Bible verse", text))
}

private fun shareVerse(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }
    context.startActivity(Intent.createChooser(intent, null))
}
