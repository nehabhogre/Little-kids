package com.example.data

import com.example.model.MathCategory
import com.example.model.MathProblem

object MathData {
    val additionProblems: List<MathProblem> = listOf(
        MathProblem(1, MathCategory.ADDITION, 1, 1, "+", 2, listOf(2, 3, 4, 1), "🍎", "1 सेब + 1 सेब मिलकर बनते हैं 2 सेब!"),
        MathProblem(2, MathCategory.ADDITION, 2, 1, "+", 3, listOf(3, 4, 2, 5), "🍊", "2 संतरे + 1 संतरा = 3 संतरे!"),
        MathProblem(3, MathCategory.ADDITION, 3, 2, "+", 5, listOf(5, 4, 6, 7), "🍎", "3 सेब + 2 सेब = 5 सेब! शाबाश!"),
        MathProblem(4, MathCategory.ADDITION, 4, 2, "+", 6, listOf(6, 7, 5, 8), "⭐", "4 तारे + 2 तारे = 6 तारे!"),
        MathProblem(5, MathCategory.ADDITION, 5, 3, "+", 8, listOf(8, 7, 9, 6), "🎈", "5 गुब्बारे + 3 गुब्बारे = 8 गुब्बारे!"),
        MathProblem(6, MathCategory.ADDITION, 6, 4, "+", 10, listOf(10, 9, 11, 8), "🌸", "6 फूल + 4 फूल = 10 फूल!"),
        MathProblem(7, MathCategory.ADDITION, 7, 5, "+", 12, listOf(12, 11, 13, 14), "🍫", "7 चॉकलेट + 5 चॉकलेट = 12 चॉकलेट!"),
        MathProblem(8, MathCategory.ADDITION, 8, 4, "+", 12, listOf(12, 10, 14, 13), "🚗", "8 कारें + 4 कारें = 12 कारें!"),
        MathProblem(9, MathCategory.ADDITION, 9, 6, "+", 15, listOf(15, 14, 16, 17), "🍓", "9 स्ट्रॉबेरी + 6 स्ट्रॉबेरी = 15 स्ट्रॉबेरी!"),
        MathProblem(10, MathCategory.ADDITION, 10, 10, "+", 20, listOf(20, 19, 21, 18), "🏅", "10 पदक + 10 पदक = 20 पदक! सुपर!")
    )

    val subtractionProblems: List<MathProblem> = listOf(
        MathProblem(11, MathCategory.SUBTRACTION, 3, 1, "-", 2, listOf(2, 1, 3, 4), "🍌", "3 केले थे, 1 हट गया -> बचे 2 केले!"),
        MathProblem(12, MathCategory.SUBTRACTION, 4, 2, "-", 2, listOf(2, 1, 3, 0), "🍎", "4 सेब थे, 2 हटा दिए -> बचे 2 सेब!"),
        MathProblem(13, MathCategory.SUBTRACTION, 5, 2, "-", 3, listOf(3, 2, 4, 1), "🍌", "5 केले थे, 2 हटाए -> बचे 3 केले!"),
        MathProblem(14, MathCategory.SUBTRACTION, 6, 3, "-", 3, listOf(3, 2, 4, 5), "🍊", "6 संतरे में से 3 हटाए -> बचे 3 संतरे!"),
        MathProblem(15, MathCategory.SUBTRACTION, 7, 4, "-", 3, listOf(3, 4, 2, 5), "🎈", "7 गुब्बारे थे, 4 फूट गए -> बचे 3 गुब्बारे!"),
        MathProblem(16, MathCategory.SUBTRACTION, 8, 3, "-", 5, listOf(5, 4, 6, 3), "⭐", "8 तारे में से 3 तारे छूटे -> बचे 5 तारे!"),
        MathProblem(17, MathCategory.SUBTRACTION, 9, 5, "-", 4, listOf(4, 5, 3, 6), "🌸", "9 फूलों में से 5 तोड़े -> बचे 4 फूल!"),
        MathProblem(18, MathCategory.SUBTRACTION, 10, 4, "-", 6, listOf(6, 5, 7, 8), "🍫", "10 चॉकलेट में से 4 खाईं -> बचीं 6 चॉकलेट!"),
        MathProblem(19, MathCategory.SUBTRACTION, 12, 5, "-", 7, listOf(7, 6, 8, 9), "🚗", "12 कार में से 5 चली गईं -> बचीं 7 कारें!"),
        MathProblem(20, MathCategory.SUBTRACTION, 15, 6, "-", 9, listOf(9, 8, 10, 7), "🍓", "15 स्ट्रॉबेरी में से 6 खाईं -> बचीं 9 स्ट्रॉबेरी!")
    )

    val multiplicationProblems: List<MathProblem> = listOf(
        MathProblem(21, MathCategory.MULTIPLICATION, 2, 2, "×", 4, listOf(4, 5, 6, 3), "🍎", "2 समूह में 2-2 सेब = कुल 4 सेब!"),
        MathProblem(22, MathCategory.MULTIPLICATION, 2, 3, "×", 6, listOf(6, 5, 8, 7), "🍊", "2 समूह में 3-3 संतरे = कुल 6 संतरे!"),
        MathProblem(23, MathCategory.MULTIPLICATION, 3, 2, "×", 6, listOf(6, 7, 5, 9), "⭐", "3 समूह में 2-2 तारे = कुल 6 तारे!"),
        MathProblem(24, MathCategory.MULTIPLICATION, 3, 3, "×", 9, listOf(9, 8, 6, 12), "🎈", "3 समूह में 3-3 गुब्बारे = कुल 9 गुब्बारे!"),
        MathProblem(25, MathCategory.MULTIPLICATION, 4, 2, "×", 8, listOf(8, 6, 10, 9), "🌸", "4 समूह में 2-2 फूल = कुल 8 फूल!"),
        MathProblem(26, MathCategory.MULTIPLICATION, 5, 2, "×", 10, listOf(10, 9, 12, 15), "🍫", "5 समूह में 2-2 चॉकलेट = कुल 10 चॉकलेट!"),
        MathProblem(27, MathCategory.MULTIPLICATION, 4, 3, "×", 12, listOf(12, 10, 14, 15), "🚗", "4 समूह में 3-3 कारें = कुल 12 कारें!"),
        MathProblem(28, MathCategory.MULTIPLICATION, 5, 3, "×", 15, listOf(15, 12, 16, 18), "🍓", "5 समूह में 3-3 स्ट्रॉबेरी = कुल 15 स्ट्रॉबेरी!"),
        MathProblem(29, MathCategory.MULTIPLICATION, 2, 8, "×", 16, listOf(16, 14, 18, 12), "🏅", "2 समूह में 8-8 पदक = कुल 16 पदक!"),
        MathProblem(30, MathCategory.MULTIPLICATION, 3, 6, "×", 18, listOf(18, 16, 20, 15), "👑", "3 समूह में 6-6 मुकुट = कुल 18 मुकुट!")
    )

    fun getProblemsForCategory(category: MathCategory): List<MathProblem> {
        return when (category) {
            MathCategory.ADDITION -> additionProblems
            MathCategory.SUBTRACTION -> subtractionProblems
            MathCategory.MULTIPLICATION -> multiplicationProblems
        }
    }
}
