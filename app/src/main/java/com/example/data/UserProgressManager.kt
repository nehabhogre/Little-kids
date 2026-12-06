package com.example.data

import android.content.Context
import android.content.SharedPreferences
import com.example.model.ChildProfile
import com.example.model.DailyQuest
import com.example.model.LevelInfo
import com.example.model.RewardGift
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UserProgressManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("little_champion_prefs", Context.MODE_PRIVATE)

    private val _profile = MutableStateFlow(loadProfile())
    val profile: StateFlow<ChildProfile> = _profile.asStateFlow()

    private val _isMuted = MutableStateFlow(prefs.getBoolean("is_muted", false))
    val isMuted: StateFlow<Boolean> = _isMuted.asStateFlow()

    private val _voiceMode = MutableStateFlow(prefs.getString("voice_mode", "BOTH") ?: "BOTH")
    val voiceMode: StateFlow<String> = _voiceMode.asStateFlow() // "ENGLISH", "HINDI", "BOTH"

    private val _dailyQuests = MutableStateFlow(loadDailyQuests())
    val dailyQuests: StateFlow<List<DailyQuest>> = _dailyQuests.asStateFlow()

    private val _openedGifts = MutableStateFlow(loadOpenedGifts())
    val openedGifts: StateFlow<Set<String>> = _openedGifts.asStateFlow()

    companion object {
        val LEVELS = listOf(
            LevelInfo(1, "Little Explorer", 0, "🌱", "Explorer Trophy"),
            LevelInfo(2, "Smart Learner", 50, "⭐", "Bronze Star Cup"),
            LevelInfo(3, "Super Student", 120, "🚀", "Silver Rocket Trophy"),
            LevelInfo(4, "Rising Champion", 250, "🏅", "Gold Medal Trophy"),
            LevelInfo(5, "Little Genius", 400, "💡", "Genius Star Shield"),
            LevelInfo(6, "Super Champion", 600, "👑", "Royal Champion Crown"),
            LevelInfo(7, "Ultimate Champion", 900, "🏆", "Ultimate Grand Cup")
        )

        val ALL_GIFTS = listOf(
            RewardGift("gift_1", "Golden Star Badge", "⭐", "Awarded for shining bright in your first lessons!", 20),
            RewardGift("gift_2", "Number Ninja Medal", "🏅", "Awarded for counting and solving number quests!", 50),
            RewardGift("gift_3", "Alphabet Master Trophy", "🏆", "Awarded for exploring all A to Z letters!", 100),
            RewardGift("gift_4", "Maths Wizard Crown", "👑", "Awarded for solving addition & subtraction like magic!", 160),
            RewardGift("gift_5", "GK Champion Shield", "🛡️", "Awarded for smart thinking in general knowledge!", 240),
            RewardGift("gift_6", "Super Mascot Sticker", "🦁", "A roaring high-five from our mascot Little Lion!", 350),
            RewardGift("gift_7", "Ultimate Champion Certificate", "📜", "The grand master certificate of preschool knowledge!", 500),
            RewardGift("gift_art_1", "Little Artist Badge", "🎨", "Awarded for completing creative coloring artworks!", 60),
            RewardGift("gift_art_2", "Golden Artist Palette", "🖌️", "Awarded for coloring with wonderful rainbow shades!", 180),
            RewardGift("gift_art_3", "Super Artist Trophy", "🏆", "Awarded for mastering coloring pictures in the art studio!", 320)
        )
    }

    private val _savedArtworks = MutableStateFlow(loadSavedArtworks())
    val savedArtworks: StateFlow<List<com.example.model.SavedArtwork>> = _savedArtworks.asStateFlow()

    private fun loadProfile(): ChildProfile {
        return ChildProfile(
            name = prefs.getString("child_name", "Champion") ?: "Champion",
            ageGroup = prefs.getString("age_group", "4-5 yrs (LKG)") ?: "4-5 yrs (LKG)",
            avatarEmoji = prefs.getString("avatar_emoji", "🦁") ?: "🦁",
            totalStars = prefs.getInt("total_stars", 30),
            completedAlphabetCount = prefs.getInt("completed_alphabet", 4),
            completedNumberCount = prefs.getInt("completed_number", 3),
            completedMathCount = prefs.getInt("completed_math", 2),
            completedGkCount = prefs.getInt("completed_gk", 5),
            completedColoringCount = prefs.getInt("completed_coloring", 1),
            quizzesCompleted = prefs.getInt("quizzes_completed", 3),
            streakDays = prefs.getInt("streak_days", 2)
        )
    }

    private fun loadDailyQuests(): List<DailyQuest> {
        val q1 = prefs.getInt("quest_alphabet_progress", 2)
        val q2 = prefs.getInt("quest_number_progress", 3)
        val q3 = prefs.getInt("quest_math_progress", 1)
        val q4 = prefs.getInt("quest_gk_progress", 2)

        return listOf(
            DailyQuest("quest_1", "Learn 5 Alphabets", 5, q1, 10, q1 >= 5),
            DailyQuest("quest_2", "Count 10 Objects", 10, q2, 10, q2 >= 10),
            DailyQuest("quest_3", "Solve 5 Maths Fun Puzzles", 5, q3, 10, q3 >= 5),
            DailyQuest("quest_4", "Answer 5 Smart GK Questions", 5, q4, 10, q4 >= 5)
        )
    }

    private fun loadOpenedGifts(): Set<String> {
        return prefs.getStringSet("opened_gifts", setOf("gift_1")) ?: setOf("gift_1")
    }

    fun addStars(amount: Int) {
        val current = _profile.value
        val newStars = current.totalStars + amount
        prefs.edit().putInt("total_stars", newStars).apply()
        _profile.value = current.copy(totalStars = newStars)
    }

    fun recordQuizCompletion(isCorrect: Boolean, earnedStars: Int) {
        val current = _profile.value
        val newQuizzes = current.quizzesCompleted + 1
        val newStars = current.totalStars + earnedStars
        prefs.edit()
            .putInt("quizzes_completed", newQuizzes)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(quizzesCompleted = newQuizzes, totalStars = newStars)
    }

    fun incrementAlphabetProgress() {
        val current = _profile.value
        val newCount = minOf(26, current.completedAlphabetCount + 1)
        val newStars = current.totalStars + 1
        prefs.edit()
            .putInt("completed_alphabet", newCount)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(completedAlphabetCount = newCount, totalStars = newStars)
        updateQuestProgress("quest_1", 1)
    }

    fun incrementNumberProgress() {
        val current = _profile.value
        val newCount = minOf(20, current.completedNumberCount + 1)
        val newStars = current.totalStars + 1
        prefs.edit()
            .putInt("completed_number", newCount)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(completedNumberCount = newCount, totalStars = newStars)
        updateQuestProgress("quest_2", 1)
    }

    fun incrementMathProgress() {
        val current = _profile.value
        val newCount = current.completedMathCount + 1
        val newStars = current.totalStars + 2
        prefs.edit()
            .putInt("completed_math", newCount)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(completedMathCount = newCount, totalStars = newStars)
        updateQuestProgress("quest_3", 1)
    }

    fun incrementGkProgress() {
        val current = _profile.value
        val newCount = minOf(100, current.completedGkCount + 1)
        val newStars = current.totalStars + 1
        prefs.edit()
            .putInt("completed_gk", newCount)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(completedGkCount = newCount, totalStars = newStars)
        updateQuestProgress("quest_4", 1)
    }

    fun incrementColoringProgress() {
        val current = _profile.value
        val newCount = minOf(30, current.completedColoringCount + 1)
        val newStars = current.totalStars + 5 // 5 stars for artwork
        prefs.edit()
            .putInt("completed_coloring", newCount)
            .putInt("total_stars", newStars)
            .apply()
        _profile.value = current.copy(completedColoringCount = newCount, totalStars = newStars)
    }

    private fun loadSavedArtworks(): List<com.example.model.SavedArtwork> {
        val raw = prefs.getString("saved_artworks_json", "[]") ?: "[]"
        return try {
            val array = org.json.JSONArray(raw)
            val list = mutableListOf<com.example.model.SavedArtwork>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val fillsObj = obj.getJSONObject("fills")
                val fills = mutableMapOf<String, Long>()
                val keys = fillsObj.keys()
                while (keys.hasNext()) {
                    val k = keys.next()
                    fills[k] = fillsObj.getLong(k)
                }
                list.add(
                    com.example.model.SavedArtwork(
                        id = obj.getString("id"),
                        objectId = obj.getString("objectId"),
                        objectName = obj.getString("objectName"),
                        categoryName = obj.getString("categoryName"),
                        dateFormatted = obj.getString("date"),
                        segmentFills = fills,
                        strokeCount = obj.optInt("strokeCount", 0)
                    )
                )
            }
            list
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveArtwork(artwork: com.example.model.SavedArtwork) {
        val current = _savedArtworks.value.filter { it.id != artwork.id }.toMutableList()
        current.add(0, artwork)
        _savedArtworks.value = current
        saveArtworksToPrefs(current)
        incrementColoringProgress()
    }

    fun deleteArtwork(artworkId: String) {
        val current = _savedArtworks.value.filter { it.id != artworkId }
        _savedArtworks.value = current
        saveArtworksToPrefs(current)
    }

    private fun saveArtworksToPrefs(list: List<com.example.model.SavedArtwork>) {
        try {
            val array = org.json.JSONArray()
            for (a in list) {
                val obj = org.json.JSONObject()
                obj.put("id", a.id)
                obj.put("objectId", a.objectId)
                obj.put("objectName", a.objectName)
                obj.put("categoryName", a.categoryName)
                obj.put("date", a.dateFormatted)
                obj.put("strokeCount", a.strokeCount)
                val fillsObj = org.json.JSONObject()
                for ((k, v) in a.segmentFills) {
                    fillsObj.put(k, v)
                }
                obj.put("fills", fillsObj)
                array.put(obj)
            }
            prefs.edit().putString("saved_artworks_json", array.toString()).apply()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun updateQuestProgress(questId: String, delta: Int) {
        val updated = _dailyQuests.value.map { quest ->
            if (quest.id == questId) {
                val nextVal = minOf(quest.target, quest.current + delta)
                val completedNow = nextVal >= quest.target
                if (completedNow && !quest.isCompleted) {
                    addStars(quest.rewardStars)
                }
                val prefKey = when (questId) {
                    "quest_1" -> "quest_alphabet_progress"
                    "quest_2" -> "quest_number_progress"
                    "quest_3" -> "quest_math_progress"
                    else -> "quest_gk_progress"
                }
                prefs.edit().putInt(prefKey, nextVal).apply()
                quest.copy(current = nextVal, isCompleted = completedNow)
            } else {
                quest
            }
        }
        _dailyQuests.value = updated
    }

    fun openGift(giftId: String) {
        val current = _openedGifts.value.toMutableSet()
        current.add(giftId)
        prefs.edit().putStringSet("opened_gifts", current).apply()
        _openedGifts.value = current
    }

    fun updateProfile(name: String, ageGroup: String, avatarEmoji: String) {
        prefs.edit()
            .putString("child_name", name)
            .putString("age_group", ageGroup)
            .putString("avatar_emoji", avatarEmoji)
            .apply()
        _profile.value = _profile.value.copy(name = name, ageGroup = ageGroup, avatarEmoji = avatarEmoji)
    }

    fun toggleMute() {
        val next = !_isMuted.value
        prefs.edit().putBoolean("is_muted", next).apply()
        _isMuted.value = next
    }

    fun setVoiceMode(mode: String) {
        prefs.edit().putString("voice_mode", mode).apply()
        _voiceMode.value = mode
    }

    fun resetProgress() {
        prefs.edit().clear().apply()
        _profile.value = ChildProfile(totalStars = 10)
        _dailyQuests.value = loadDailyQuests()
        _openedGifts.value = setOf("gift_1")
        _savedArtworks.value = emptyList()
    }

    fun getCurrentLevel(): LevelInfo {
        val stars = _profile.value.totalStars
        return LEVELS.lastOrNull { stars >= it.requiredStars } ?: LEVELS.first()
    }

    fun getNextLevel(): LevelInfo? {
        val currentLevel = getCurrentLevel()
        return LEVELS.firstOrNull { it.levelNumber == currentLevel.levelNumber + 1 }
    }

    fun getProgressPercentage(): Float {
        val p = _profile.value
        val totalLessons = 26 + 20 + 30 + 100 + 30 // 206
        val completed = p.completedAlphabetCount + p.completedNumberCount + p.completedMathCount + p.completedGkCount + p.completedColoringCount
        return (completed.toFloat() / totalLessons.toFloat()).coerceIn(0.05f, 1f)
    }
}
