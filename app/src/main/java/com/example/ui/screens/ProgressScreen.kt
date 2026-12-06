package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.UserProgressManager
import com.example.model.ChildProfile
import com.example.model.LevelInfo
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.CoralFun
import com.example.ui.theme.MintGreen
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SkyBluePrimary

@Composable
fun ProgressScreen(
    profile: ChildProfile,
    currentLevel: LevelInfo,
    nextLevel: LevelInfo?,
    progressPercentage: Float,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val starsToNext = if (nextLevel != null) maxOf(0, nextLevel.requiredStars - profile.totalStars) else 0

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Current Champion Rank Banner
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("leaderboard_banner"),
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                listOf(ChampionGold, Color(0xFFFF7043))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "🏆 Rank #1 Superstar 🏆",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White.copy(alpha = 0.9f)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${currentLevel.badgeEmoji} ${currentLevel.title}",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${profile.totalStars} Total Champion Stars",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFFFF9C4)
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        if (nextLevel != null) {
                            Text(
                                text = "Only $starsToNext stars to unlock ${nextLevel.title}!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        } else {
                            Text(
                                text = "You have unlocked the Ultimate Champion Rank!",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }

        // 2. Streaks and Stats Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🔥", fontSize = 28.sp)
                        Text(text = "${profile.streakDays} Days", fontSize = 16.sp, fontWeight = FontWeight.Black)
                        Text(text = "Learning Streak", fontSize = 11.sp, color = Color(0xFF64748B))
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "🎯", fontSize = 28.sp)
                        Text(text = "${profile.quizzesCompleted}", fontSize = 16.sp, fontWeight = FontWeight.Black)
                        Text(text = "Quizzes Won", fontSize = 11.sp, color = Color(0xFF64748B))
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "⚡", fontSize = 28.sp)
                        Text(text = "${(progressPercentage * 100).toInt()}%", fontSize = 16.sp, fontWeight = FontWeight.Black)
                        Text(text = "Completed", fontSize = 11.sp, color = Color(0xFF64748B))
                    }
                }
            }
        }

        // 3. Learning Subject Breakdown
        item {
            Text(
                text = "📊 Subject Progress",
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ProgressSubjectBar(
                        emoji = "🔤",
                        name = "ABC Alphabet World",
                        completed = profile.completedAlphabetCount,
                        total = 26,
                        color = CoralFun
                    )
                    ProgressSubjectBar(
                        emoji = "🔢",
                        name = "Number Adventure",
                        completed = profile.completedNumberCount,
                        total = 20,
                        color = SkyBluePrimary
                    )
                    ProgressSubjectBar(
                        emoji = "➕",
                        name = "Maths Fun",
                        completed = profile.completedMathCount,
                        total = 30,
                        color = RoyalPurple
                    )
                    ProgressSubjectBar(
                        emoji = "🧠",
                        name = "Smart Kids GK",
                        completed = profile.completedGkCount,
                        total = 100,
                        color = MintGreen
                    )
                    ProgressSubjectBar(
                        emoji = "🎨",
                        name = "Coloring Fun (Art Studio)",
                        completed = profile.completedColoringCount,
                        total = 30,
                        color = Color(0xFFFF4081)
                    )
                }
            }
        }

        // 4. All 7 Champion Levels List
        item {
            Text(
                text = "🏅 All 7 Champion Levels",
                fontSize = 17.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(UserProgressManager.LEVELS) { level ->
            val isUnlocked = profile.totalStars >= level.requiredStars
            val isCurrent = level.levelNumber == currentLevel.levelNumber

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCurrent) Color(0xFFFFF9E6) else Color.White
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = if (isCurrent) 4.dp else 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = level.badgeEmoji, fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Level ${level.levelNumber}: ${level.title}",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else Color(0xFF94A3B8)
                                )
                                if (isCurrent) {
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(ChampionGold)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(text = "CURRENT", fontSize = 9.sp, fontWeight = FontWeight.Black, color = Color.White)
                                    }
                                }
                            }
                            Text(
                                text = "${level.trophyName} • ${level.requiredStars} Stars",
                                fontSize = 11.sp,
                                color = Color(0xFF64748B)
                            )
                        }
                    }

                    Text(
                        text = if (isUnlocked) "✅ Unlocked" else "🔒 Locked",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isUnlocked) MintGreen else Color(0xFF94A3B8)
                    )
                }
            }
        }
    }
}

@Composable
fun ProgressSubjectBar(
    emoji: String,
    name: String,
    completed: Int,
    total: Int,
    color: Color
) {
    val progress = (completed.toFloat() / total.toFloat()).coerceIn(0f, 1f)
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = emoji, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = name, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
            Text(
                text = "$completed / $total",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = color,
            trackColor = Color(0xFFF1F5F9)
        )
    }
}
