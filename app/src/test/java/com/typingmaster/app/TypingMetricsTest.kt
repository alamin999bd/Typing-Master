package com.typingmaster.app

import org.junit.Assert.*
import org.junit.Test

class TypingMetricsTest {
    @Test fun englishAccuracy() {
        val s = TypingMetrics.score("cat", "car")
        assertEquals(2, s.correct)
        assertEquals(1, s.errors)
        assertEquals(3, s.typed)
    }
    @Test fun emptyAndExtra() {
        assertEquals(0, TypingMetrics.score("", "abc").typed)
        assertEquals(1, TypingMetrics.score("abcd", "abc").errors)
    }
    @Test fun banglaMarksAndConjuncts() {
        assertEquals(listOf("কি", "ন্ত", "া").size, 3)
        assertEquals(1, TypingMetrics.clusters("কি").size)
        assertEquals(1, TypingMetrics.clusters("ক্ত").size)
        assertEquals(0, TypingMetrics.score("বাংলা", "বাংলা").errors)
    }
    @Test fun canonicalEquivalence() {
        assertEquals(0, TypingMetrics.score("\u09A1\u09BC", "\u09DC").errors)
    }
}
