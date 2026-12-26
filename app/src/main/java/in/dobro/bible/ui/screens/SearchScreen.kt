package `in`.dobro.bible.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import `in`.dobro.bible.data.BibleMeta
import `in`.dobro.bible.data.ReaderFontFamily
import `in`.dobro.bible.data.ReaderSettings
import `in`.dobro.bible.data.SearchHit
import `in`.dobro.bible.data.SearchScope
import `in`.dobro.bible.ui.components.buildHighlightedVerse
import `in`.dobro.bible.ui.theme.LocalReaderPalette

@Composable
fun SearchScreen(
    meta: BibleMeta,
    settings: ReaderSettings,
    query: String,
    scope: SearchScope,
    results: List<SearchHit>,
    highlightTerms: List<String>,
    isSearching: Boolean,
    onQueryChange: (String) -> Unit,
    onScopeChange: (SearchScope) -> Unit,
    onHitClick: (SearchHit) -> Unit,
    onClose: () -> Unit,
) {
    val palette = LocalReaderPalette.current
    val focusRequester = remember { FocusRequester() }
    val bodyFont = if (settings.fontFamily == ReaderFontFamily.SERIF) FontFamily.Serif else FontFamily.SansSerif

    LaunchedEffect(Unit) {
        runCatching { focusRequester.requestFocus() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
    ) {
        // Строгая верхняя строка поиска
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = palette.textPrimary,
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 4.dp),
                contentAlignment = Alignment.CenterStart,
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = meta.str("ui_search_hint", "Search scripture..."),
                        fontSize = 15.sp,
                        color = palette.textSecondary,
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    singleLine = true,
                    textStyle = TextStyle(
                        color = palette.textPrimary,
                        fontSize = 16.sp,
                        fontFamily = FontFamily.SansSerif,
                    ),
                    cursorBrush = SolidColor(palette.accent),
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                )
            }

            if (isSearching) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(18.dp),
                    strokeWidth = 1.8.dp,
                    color = palette.accent,
                )
            } else if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = null,
                        tint = palette.textSecondary,
                    )
                }
            }
        }

        // Фильтр области поиска
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            listOf(
                SearchScope.ALL to meta.str("ui_all_bible", "All"),
                SearchScope.OLD_TESTAMENT to meta.str("ui_old_testament", "Old Testament"),
                SearchScope.NEW_TESTAMENT to meta.str("ui_new_testament", "New Testament"),
                SearchScope.CURRENT_BOOK to meta.str("ui_current_book", "This book"),
            ).forEach { (itemScope, label) ->
                val selected = scope == itemScope
                Surface(
                    onClick = { onScopeChange(itemScope) },
                    shape = RoundedCornerShape(8.dp),
                    color = if (selected) palette.selectionBg else palette.surface,
                    border = BorderStroke(
                        width = if (selected) 1.dp else 0.5.dp,
                        color = if (selected) palette.accent else palette.divider,
                    ),
                ) {
                    Text(
                        text = label,
                        fontSize = 12.sp,
                        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                        color = if (selected) palette.accent else palette.textSecondary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }

        HorizontalDivider(color = palette.divider, thickness = 0.5.dp)

        // Содержимое результатов
        if (query.isBlank()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = meta.str("ui_search_tip", "Use quotes for exact phrase"),
                    fontSize = 14.sp,
                    color = palette.textSecondary,
                )
            }
        } else if (!isSearching && results.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = meta.str("ui_no_results", "No matching verses found"),
                    fontSize = 14.sp,
                    color = palette.textSecondary,
                )
            }
        } else {
            // Счётчик результатов
            val countText = meta.str("ui_results_count", "{count} results")
                .replace("{count}", results.size.toString())
            Text(
                text = countText,
                fontSize = 12.sp,
                color = palette.textSecondary,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp),
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
            ) {
                items(results, key = { it.verseId }, contentType = { "search_hit" }) { hit ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onHitClick(hit) }
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                    ) {
                        Text(
                            text = "${hit.bookName} ${hit.chapter}:${hit.verse}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = palette.accent,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        val annotated = remember(hit.text, highlightTerms, palette) {
                            buildHighlightedVerse(
                                text = hit.text,
                                terms = highlightTerms,
                                useYoNorm = meta.useYoNorm,
                                matchBg = palette.matchBg,
                                matchText = palette.matchText,
                            )
                        }
                        Text(
                            text = annotated,
                            fontSize = settings.fontSizeSp.coerceIn(14f, 22f).sp,
                            lineHeight = (settings.fontSizeSp.coerceIn(14f, 22f) * 1.45f).sp,
                            fontFamily = bodyFont,
                            color = palette.textPrimary,
                        )
                    }
                    HorizontalDivider(
                        color = palette.divider.copy(alpha = 0.6f),
                        thickness = 0.5.dp,
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }
            }
        }
    }
}
