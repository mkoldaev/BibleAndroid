package `in`.dobro.bible.search

import java.text.Normalizer

data class ParsedQuery(
    val ftsQuery: String?,
    val likeFallbackTerms: List<String>,
    val highlightTerms: List<String>,
)

object QueryBuilder {

    private val tokenRegex = Regex("\"([^\"]+)\"|(\\S+)")

    /**
     * Нормализует запрос точно так же, как build_bible_db.py нормализует текст при индексации.
     */
    fun normalize(text: String, useYoNorm: Boolean, isRtl: Boolean): String {
        var s = Normalizer.normalize(text, Normalizer.Form.NFKC).lowercase()
        if (useYoNorm) {
            s = s.replace('ё', 'е')
        }
        if (isRtl) {
            val decomposed = Normalizer.normalize(s, Normalizer.Form.NFD)
            val sb = StringBuilder(decomposed.length)
            for (ch in decomposed) {
                val type = Character.getType(ch)
                if (type != Character.NON_SPACING_MARK.toInt() &&
                    type != Character.ENCLOSING_MARK.toInt()
                ) {
                    sb.append(ch)
                }
            }
            s = sb.toString()
                .replace('أ', 'ا')
                .replace('إ', 'ا')
                .replace('آ', 'ا')
                .replace('ى', 'ي')
            s = Normalizer.normalize(s, Normalizer.Form.NFC)
        }
        return s
    }

    /**
     * Преобразует пользовательский запрос в безопасное FTS5-выражение.
     * Поддерживает:
     * - точные фразы в кавычках ("да будет свет")
     * - префиксы (возлюб*)
     * - несколько слов через неявный AND
     * - для trigram-языков (zh/jap/th/ko/...) при коротких фрагментах (< 3 символов)
     *   автоматически включает LIKE fallback, так как FTS5 trigram требует минимум 3 символа.
     */
    fun build(
        rawQuery: String,
        ftsTokenizer: String,
        useYoNorm: Boolean,
        isRtl: Boolean,
    ): ParsedQuery {
        val trimmed = rawQuery.trim()
        if (trimmed.isEmpty()) {
            return ParsedQuery(null, emptyList(), emptyList())
        }

        val isTrigram = ftsTokenizer == "trigram"
        val ftsParts = mutableListOf<String>()
        val likeTerms = mutableListOf<String>()
        val highlights = mutableListOf<String>()

        for (match in tokenRegex.findAll(trimmed)) {
            val phrase = match.groupValues[1]
            val word = match.groupValues[2]

            if (phrase.isNotEmpty()) {
                val cleanPhrase = normalize(phrase, useYoNorm, isRtl).trim()
                if (cleanPhrase.isEmpty()) continue
                highlights.add(cleanPhrase)
                val escaped = cleanPhrase.replace("\"", "\"\"")
                if (isTrigram && cleanPhrase.length < 3) {
                    likeTerms.add(cleanPhrase)
                } else {
                    ftsParts.add("\"$escaped\"")
                }
            } else if (word.isNotEmpty()) {
                val isPrefix = word.endsWith("*") && word.length > 1
                val rawCore = if (isPrefix) word.dropLast(1) else word
                val normCore = normalize(rawCore, useYoNorm, isRtl)
                    .replace(Regex("[\"'()^:+]"), "")
                    .trim()
                if (normCore.isEmpty()) continue
                highlights.add(normCore)

                if (isTrigram) {
                    if (normCore.length < 3) {
                        likeTerms.add(normCore)
                    } else {
                        val escaped = normCore.replace("\"", "\"\"")
                        ftsParts.add("\"$escaped\"")
                    }
                } else {
                    val escaped = normCore.replace("\"", "\"\"")
                    if (isPrefix) {
                        ftsParts.add("\"$escaped\"*")
                    } else {
                        ftsParts.add("\"$escaped\"")
                    }
                }
            }
        }

        val ftsQuery = if (ftsParts.isNotEmpty() && likeTerms.isEmpty()) {
            ftsParts.joinToString(" ")
        } else {
            null
        }

        val allLike = if (ftsQuery == null) {
            (likeTerms + highlights).distinct()
        } else {
            emptyList()
        }

        return ParsedQuery(
            ftsQuery = ftsQuery,
            likeFallbackTerms = allLike,
            highlightTerms = highlights.distinct(),
        )
    }
}
