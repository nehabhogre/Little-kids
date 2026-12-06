package com.example.model

enum class ScreenRoute {
    HOME,
    ALPHABET_WORLD,
    NUMBER_ADVENTURE,
    MATHS_FUN,
    SMART_GK,
    COLORING_STUDIO,
    PROGRESS,
    REWARDS,
    PROFILE
}

data class AlphabetItem(
    val letter: Char,
    val uppercase: String,
    val lowercase: String,
    val word: String,
    val hindiMeaning: String,
    val hindiExplanation: String,
    val englishPronunciation: String,
    val hindiPronunciation: String,
    val emoji: String,
    val funFact: String,
    val colorHex: Long
)

data class NumberItem(
    val number: Int,
    val word: String,
    val hindiWord: String,
    val hindiExplanation: String,
    val objectEmoji: String,
    val objectName: String,
    val colorHex: Long
)

enum class MathCategory(val title: String, val subtitle: String, val emoji: String) {
    ADDITION("Addition (+)", "Add colorful objects together", "➕"),
    SUBTRACTION("Subtraction (-)", "Take away and see what is left", "➖"),
    MULTIPLICATION("Multiplication (×)", "Count groups of fun objects", "✖️")
}

data class MathProblem(
    val id: Int,
    val category: MathCategory,
    val num1: Int,
    val num2: Int,
    val operationSymbol: String,
    val answer: Int,
    val options: List<Int>,
    val emoji: String,
    val explanation: String
)

enum class GkCategory(val id: Int, val title: String, val hindiTitle: String, val emoji: String, val colorHex: Long) {
    HUMAN_BODY(1, "Human Body", "मानव शरीर", "👀", 0xFFFF7043),
    FRUITS(2, "Fruits", "फल", "🍎", 0xFFE91E63),
    VEGETABLES(3, "Vegetables", "सब्जियां", "🥕", 0xFF4CAF50),
    ANIMALS_BIRDS(4, "Animals & Birds", "जानवर और पक्षी", "🦁", 0xFFFF9800),
    COLORS_SHAPES(5, "Colors & Shapes", "रंग और आकार", "🎨", 0xFF9C27B0),
    NATURE(6, "Nature & Environment", "प्रकृति और पर्यावरण", "☀️", 0xFF00BCD4),
    FOOD_HEALTH(7, "Food & Health", "भोजन और स्वास्थ्य", "🥛", 0xFF8BC34A),
    SAFETY(8, "Daily Life & Safety", "दैनिक जीवन और सुरक्षा", "🚦", 0xFFFF5722),
    GENERAL(9, "Family, School & World", "परिवार, स्कूल और सामान्य ज्ञान", "🏫", 0xFF3F51B5)
}

data class GkQuestion(
    val id: Int,
    val category: GkCategory,
    val question: String,
    val answer: String,
    val options: List<String>,
    val hindiExplanation: String,
    val englishVocab: String,
    val emoji: String
)

data class LevelInfo(
    val levelNumber: Int,
    val title: String,
    val requiredStars: Int,
    val badgeEmoji: String,
    val trophyName: String
)

data class RewardGift(
    val id: String,
    val title: String,
    val emoji: String,
    val description: String,
    val requiredStars: Int,
    val isUnlocked: Boolean = false
)

data class DailyQuest(
    val id: String,
    val title: String,
    val target: Int,
    val current: Int,
    val rewardStars: Int,
    val isCompleted: Boolean = false
)

data class ChildProfile(
    val name: String = "Champion",
    val ageGroup: String = "4-5 yrs (LKG)",
    val avatarEmoji: String = "🦁",
    val totalStars: Int = 25,
    val completedAlphabetCount: Int = 0,
    val completedNumberCount: Int = 0,
    val completedMathCount: Int = 0,
    val completedGkCount: Int = 0,
    val completedColoringCount: Int = 0,
    val quizzesCompleted: Int = 0,
    val streakDays: Int = 1
)
