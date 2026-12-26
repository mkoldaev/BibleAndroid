package `in`.dobro.bible.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight

/**
 * Подсвечивает найденные слова/фразы в тексте стиха с учётом регистра и ё -> е.
 */
fun buildHighlightedVerse(
    text: String,
    terms: List<String>,
    useYoNorm: Boolean,
    matchBg: Color,
    matchText: Color,
): AnnotatedString {
    if (terms.isEmpty() || text.isEmpty()) {
        return AnnotatedString(text)
    }

    // Приводим строку 1-в-1 по длине для точного совпадения индексов
    val folded = buildString(text.length) {
        for (ch in text) {
            val lower = ch.lowercaseChar()
            append(if (useYoNorm && lower == 'ё') 'е' else lower)
        }
    }

    val ranges = mutableListOf<IntRange>()
    for (rawTerm in terms) {
        val needle = buildString(rawTerm.length) {
            for (ch in rawTerm) {
                val lower = ch.lowercaseChar()
                append(if (useYoNorm && lower == 'ё') 'е' else lower)
            }
        }.trim()
        if (needle.isEmpty()) continue
        var start = folded.indexOf(needle, 0)
        while (start >= 0) {
            val end = (start + needle.length).coerceAtMost(text.length)
            ranges.add(start until end)
            start = folded.indexOf(needle, start + needle.length.coerceAtLeast(1))
        }
    }

    if (ranges.isEmpty()) return AnnotatedString(text)

    // Сливаем пересекающиеся интервалы
    ranges.sortBy { it.first }
    val merged = mutableListOf<IntRange>()
    for (r in ranges) {
        val last = merged.lastOrNull()
        if (last != null && r.first <= last.last + 1) {
            merged[merged.lastIndex] = last.first..maxOf(last.last, r.last)
        } else {
            merged.add(r)
        }
    }

    return buildAnnotatedString {
        append(text)
        val style = SpanStyle(
            background = matchBg,
            color = matchText,
            fontWeight = FontWeight.Medium,
        )
        for (r in merged) {
            addStyle(style, r.first, r.last + 1)
        }
    }
}
