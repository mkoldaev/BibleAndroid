package `in`.dobro.bible.search

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QueryBuilderTest {

    @Test
    fun russianPhraseAndYoNormalization() {
        val parsed = QueryBuilder.build(
            rawQuery = "\"да будет свет\" ёлка возлюб*",
            ftsTokenizer = "unicode61",
            useYoNorm = true,
            isRtl = false,
        )
        assertEquals("\"да будет свет\" \"елка\" \"возлюб\"*", parsed.ftsQuery)
        assertTrue(parsed.likeFallbackTerms.isEmpty())
        assertEquals(listOf("да будет свет", "елка", "возлюб"), parsed.highlightTerms)
    }

    @Test
    fun arabicDiacriticsAndAlefNormalization() {
        val parsed = QueryBuilder.build(
            rawQuery = "فِي الْبَدْءِ أَرْض",
            ftsTokenizer = "unicode61",
            useYoNorm = false,
            isRtl = true,
        )
        assertEquals("\"في\" \"البدء\" \"ارض\"", parsed.ftsQuery)
    }

    @Test
    fun chineseTrigramAndShortLikeFallback() {
        val longQuery = QueryBuilder.build(
            rawQuery = "起初神创造",
            ftsTokenizer = "trigram",
            useYoNorm = false,
            isRtl = false,
        )
        assertEquals("\"起初神创造\"", longQuery.ftsQuery)

        val shortQuery = QueryBuilder.build(
            rawQuery = "起初",
            ftsTokenizer = "trigram",
            useYoNorm = false,
            isRtl = false,
        )
        assertNull(shortQuery.ftsQuery)
        assertEquals(listOf("起初"), shortQuery.likeFallbackTerms)
    }
}
