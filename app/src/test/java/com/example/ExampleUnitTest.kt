package com.example

import com.example.data.AlphabetData
import com.example.data.GkData
import com.example.data.MathData
import com.example.data.NumberData
import com.example.model.GkCategory
import com.example.model.MathCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun verifyAlphabetDataCompleteness() {
        assertEquals("Must contain all 26 alphabets", 26, AlphabetData.items.size)
        val letters = AlphabetData.items.map { it.letter }
        for (c in 'A'..'Z') {
            assertTrue("Alphabet $c must be present", letters.contains(c))
        }
        AlphabetData.items.forEach { item ->
            assertTrue(item.word.isNotBlank())
            assertTrue(item.hindiMeaning.isNotBlank())
            assertTrue(item.hindiExplanation.isNotBlank())
            assertTrue(item.emoji.isNotBlank())
        }
    }

    @Test
    fun verifyNumberDataCompleteness() {
        assertEquals("Must contain numbers 1 to 20", 20, NumberData.items.size)
        for (i in 1..20) {
            val item = NumberData.items[i - 1]
            assertEquals(i, item.number)
            assertTrue(item.word.isNotBlank())
            assertTrue(item.hindiWord.isNotBlank())
            assertTrue(item.objectName.isNotBlank())
        }
    }

    @Test
    fun verifyMathDataAccuracy() {
        val addProblems = MathData.getProblemsForCategory(MathCategory.ADDITION)
        assertTrue(addProblems.isNotEmpty())
        addProblems.forEach {
            assertEquals("Addition problem answer must be mathematically correct", it.num1 + it.num2, it.answer)
            assertTrue("Options must contain answer", it.options.contains(it.answer))
        }

        val subProblems = MathData.getProblemsForCategory(MathCategory.SUBTRACTION)
        assertTrue(subProblems.isNotEmpty())
        subProblems.forEach {
            assertEquals("Subtraction problem answer must be mathematically correct", it.num1 - it.num2, it.answer)
            assertTrue("Subtractions must have non-negative results", it.answer >= 0)
            assertTrue("Options must contain answer", it.options.contains(it.answer))
        }

        val mulProblems = MathData.getProblemsForCategory(MathCategory.MULTIPLICATION)
        assertTrue(mulProblems.isNotEmpty())
        mulProblems.forEach {
            assertEquals("Multiplication problem answer must be mathematically correct", it.num1 * it.num2, it.answer)
            assertTrue("Options must contain answer", it.options.contains(it.answer))
        }
    }

    @Test
    fun verifyGkDataCompleteness() {
        assertEquals("GK dataset must contain exactly 100 questions", 100, GkData.questions.size)
        assertEquals("All 9 GK categories must be represented", 9, GkCategory.values().size)

        GkData.questions.forEach { q ->
            assertTrue("Question ${q.id} text must not be empty", q.question.isNotBlank())
            assertTrue("Question ${q.id} answer must not be empty", q.answer.isNotBlank())
            assertTrue("Question ${q.id} options must contain the answer", q.options.contains(q.answer))
            assertEquals("Question ${q.id} must have 4 multiple-choice options", 4, q.options.size)
            assertTrue("Question ${q.id} must have Hindi explanation", q.hindiExplanation.isNotBlank())
        }
    }

    @Test
    fun verifyColoringDataCompleteness() {
        assertTrue("Coloring palette must contain at least 20 colors", com.example.data.ColoringData.paletteColors.size >= 20)
        assertEquals("Must contain 30 coloring objects", 30, com.example.data.ColoringData.objects.size)
        assertEquals("Must contain 8 categories", 8, com.example.model.ColoringCategory.values().size)

        com.example.data.ColoringData.objects.forEach { obj ->
            assertTrue("Object ${obj.name} must have a name", obj.name.isNotBlank())
            assertTrue("Object ${obj.name} must have suggested color", obj.suggestedColorName.isNotBlank())
            assertTrue("Object ${obj.name} must have hint", obj.hint.isNotBlank())
            assertTrue("Object ${obj.name} must have at least 1 segment", obj.segments.isNotEmpty())
        }
    }
}
