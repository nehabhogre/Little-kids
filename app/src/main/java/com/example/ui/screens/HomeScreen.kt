package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.PlayArrow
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
import com.example.data.AudioHelper
import com.example.data.UserProgressManager
import com.example.model.ChildProfile
import com.example.model.DailyQuest
import com.example.model.LevelInfo
import com.example.model.ScreenRoute
import com.example.ui.components.AnimatedMascot
import com.example.ui.theme.BerryPink
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.CoralFun
import com.example.ui.theme.MintGreen
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SkyBluePrimary

@Composable
fun HomeScreen(
    profile: ChildProfile,
    levelInfo: LevelInfo,
    progressPercentage: Float,
    dailyQuests: List<DailyQuest>,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onNavigate: (ScreenRoute) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Animated Mascot Greeting Card
        item {
            AnimatedMascot(
                message = "Welcome, ${profile.name}! Ready to explore?",
                subMessage = "Tap me to hear my roar! 🌟 Learn • Play • Win",
                mascotEmoji = profile.avatarEmoji,
                onTap = {
                    audioHelper.speakEnglish(
                        "Hello ${profile.name}! Welcome to Little Champion. Let's learn, play, and win today!",
                        isMuted
                    )
                }
            )
        }

        // 2. Learning Progress & Level Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("progress_banner"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = levelInfo.badgeEmoji, fontSize = 26.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "Current Level: ${levelInfo.title}",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "${profile.totalStars} Stars Earned",
                                    fontSize = 12.sp,
                                    color = Color(0xFFE65100),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFE8F5E9))
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "${(progressPercentage * 100).toInt()}% Done",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MintGreen
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    LinearProgressIndicator(
                        progress = { progressPercentage },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = ChampionGold,
                        trackColor = Color(0xFFF1F5F9)
                    )
                }
            }
        }

        // 3. Section Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🎯 Learning Worlds",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // 4. FOUR MAIN LEARNING WORLD CARDS
        // CARD 1: ABC ALPHABET WORLD
        item {
            LearningSectionCard(
                title = "ABC ALPHABET WORLD",
                subtitle = "Learn A to Z with Pictures, Voice & 4 Quizzes",
                badgeText = "26 Letters",
                emoji = "🔤",
                gradient = listOf(Color(0xFFFF5252), Color(0xFFFF7A00)),
                testTag = "card_alphabet_world",
                onClick = {
                    audioHelper.speakEnglish("Welcome to ABC Alphabet World!", isMuted)
                    onNavigate(ScreenRoute.ALPHABET_WORLD)
                }
            )
        }

        // CARD 2: NUMBER ADVENTURE (1 TO 20)
        item {
            LearningSectionCard(
                title = "NUMBER ADVENTURE",
                subtitle = "Learn 1 to 20 with Counting, Tracing & Games",
                badgeText = "Numbers 1-20",
                emoji = "🔢",
                gradient = listOf(Color(0xFF00B0FF), Color(0xFF00E5FF)),
                testTag = "card_number_adventure",
                onClick = {
                    audioHelper.speakEnglish("Welcome to Number Adventure!", isMuted)
                    onNavigate(ScreenRoute.NUMBER_ADVENTURE)
                }
            )
        }

        // CARD 3: MATHS FUN
        item {
            LearningSectionCard(
                title = "MATHS FUN",
                subtitle = "Addition, Subtraction & Single-digit Multiplication",
                badgeText = "+ - × Fun",
                emoji = "➕",
                gradient = listOf(Color(0xFF7C4DFF), Color(0xFFB388FF)),
                testTag = "card_maths_fun",
                onClick = {
                    audioHelper.speakEnglish("Welcome to Maths Fun! Let's solve puzzles!", isMuted)
                    onNavigate(ScreenRoute.MATHS_FUN)
                }
            )
        }

        // CARD 4: SMART KIDS GK (100 Questions)
        item {
            LearningSectionCard(
                title = "SMART KIDS GK",
                subtitle = "100 Questions across 9 Categories in English & Hindi",
                badgeText = "100 Questions",
                emoji = "🧠",
                gradient = listOf(Color(0xFF00C853), Color(0xFF64DD17)),
                testTag = "card_smart_gk",
                onClick = {
                    audioHelper.speakEnglish("Welcome to Smart Kids General Knowledge!", isMuted)
                    onNavigate(ScreenRoute.SMART_GK)
                }
            )
        }

        // CARD 5: COLORING FUN (My Creative Art Studio)
        item {
            LearningSectionCard(
                title = "COLORING FUN 🎨",
                subtitle = "My Creative Art Studio • 30+ Pictures & 20 Colors",
                badgeText = "30 Pictures",
                emoji = "🎨",
                gradient = listOf(Color(0xFFFF4081), Color(0xFFFF9100)),
                testTag = "card_coloring_fun",
                onClick = {
                    audioHelper.speakEnglish("Welcome to Your Art Studio! Let's color!", isMuted)
                    onNavigate(ScreenRoute.COLORING_STUDIO)
                }
            )
        }

        // 5. DAILY LEARNING CHALLENGE SECTION
        item {
            Spacer(modifier = Modifier.height(4.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("daily_challenge_card"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "⚡", fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Daily Learning Challenge",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(0xFFFFF8E1))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "+40 Bonus ⭐",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE65100)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    dailyQuests.forEach { quest ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (quest.isCompleted) Icons.Default.CheckCircle else Icons.Default.Star,
                                    contentDescription = null,
                                    tint = if (quest.isCompleted) MintGreen else ChampionGold,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = quest.title,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (quest.isCompleted) Color(0xFF64748B) else Color(0xFF1E293B)
                                )
                            }
                            Text(
                                text = "${quest.current}/${quest.target}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (quest.isCompleted) MintGreen else SkyBluePrimary
                            )
                        }
                    }
                }
            }
        }

        // 6. QUICK NAVIGATION TO REWARDS & LEADERBOARD
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigate(ScreenRoute.REWARDS) }
                        .testTag("nav_rewards_quick"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9E6)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🎁", fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = "My Rewards", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(text = "Unlock gifts", fontSize = 11.sp, color = Color(0xFF64748B))
                        }
                    }
                }

                Card(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onNavigate(ScreenRoute.PROGRESS) }
                        .testTag("nav_leaderboard_quick"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F4FD)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🏆", fontSize = 28.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = "Leaderboard", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            Text(text = "View rank", fontSize = 11.sp, color = Color(0xFF64748B))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LearningSectionCard(
    title: String,
    subtitle: String,
    badgeText: String,
    emoji: String,
    gradient: List<Color>,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(testTag),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(gradient))
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Left: Text and badge
                Column(modifier = Modifier.weight(1f)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(Color.White.copy(alpha = 0.25f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = badgeText,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = subtitle,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Right: Big Icon and Play Circle
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(Color.White),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = emoji,
                        fontSize = 30.sp
                    )
                }
            }
        }
    }
}
