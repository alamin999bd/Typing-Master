package com.typingmaster.app

import java.text.Normalizer

/** Groups combining marks, Bengali virama conjuncts and joiners for practice scoring.
 * This is a typing-oriented approximation, not a complete Unicode grapheme implementation.
 */
internal object TypingMetrics {
    fun normalize(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)

    fun clusters(text: String): List<String> {
        val normalized = normalize(text)
        val result = mutableListOf<String>()
        var i = 0
        var joinNext = false
        while (i < normalized.length) {
            val cp = Character.codePointAt(normalized, i)
            val piece = String(Character.toChars(cp))
            val type = Character.getType(cp)
            val mark = type == Character.NON_SPACING_MARK.toInt() ||
                type == Character.COMBINING_SPACING_MARK.toInt() ||
                type == Character.ENCLOSING_MARK.toInt()
            val joiner = cp == 0x200D || cp == 0x200C
            if (result.isNotEmpty() && (mark || joiner || joinNext)) {
                result[result.lastIndex] = result.last() + piece
            } else result.add(piece)
            joinNext = cp == 0x09CD || cp == 0x200D
            i += Character.charCount(cp)
        }
        return result
    }

    data class Score(val correct: Int, val errors: Int, val typed: Int, val total: Int)
    fun score(typed: String, target: String): Score {
        val a = clusters(typed)
        val b = clusters(target)
        val correct = a.indices.count { it < b.size && a[it] == b[it] }
        return Score(correct, a.size - correct, a.size, b.size)
    }
}
