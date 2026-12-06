package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AudioHelper
import com.example.data.GkData
import com.example.model.GkCategory
import com.example.model.GkQuestion
import com.example.ui.components.ConfettiCelebration
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SkyBluePrimary

enum class GkTab {
    EXPLORE_QUESTIONS,
    INTERACTIVE_QUIZ
}

@Composable
fun GkScreen(
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onBack: () -> Unit,
    onLessonCompleted: () -> Unit,
    onQuizPassed: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableStateOf(GkTab.EXPLORE_QUESTIONS) }
    var selectedCategoryFilter by remember { mutableStateOf<GkCategory?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    val allQuestions = GkData.questions
    val filteredQuestions = if (selectedCategoryFilter != null) {
        allQuestions.filter { it.category == selectedCategoryFilter }
    } else {
        allQuestions
    }

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("gk_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Smart Kids GK (100 Qs)",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "9 Categories in English & Hindi",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B)
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFFE8F5E9))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "100 Facts",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MintGreen
                    )
                }
            }

            // Tab Row
            TabRow(
                selectedTabIndex = selectedTab.ordinal,
                containerColor = Color.White,
                contentColor = MintGreen
            ) {
                Tab(
                    selected = selectedTab == GkTab.EXPLORE_QUESTIONS,
                    onClick = { selectedTab = GkTab.EXPLORE_QUESTIONS },
                    text = { Text("📚 Browse 100 Qs", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = selectedTab == GkTab.INTERACTIVE_QUIZ,
                    onClick = { selectedTab = GkTab.INTERACTIVE_QUIZ },
                    text = { Text("🎯 GK Quiz Mode", fontWeight = FontWeight.Bold) }
                )
            }

            // Category Chips Row
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    val isAll = selectedCategoryFilter == null
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isAll) MintGreen else Color.White)
                            .clickable { selectedCategoryFilter = null }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "All (100)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isAll) Color.White else Color(0xFF1E293B)
                        )
                    }
                }
                items(GkCategory.values()) { cat ->
                    val isSelected = selectedCategoryFilter == cat
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isSelected) MintGreen else Color.White)
                            .clickable { selectedCategoryFilter = cat }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "${cat.emoji} ${cat.title}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else Color(0xFF1E293B)
                        )
                    }
                }
            }

            when (selectedTab) {
                GkTab.EXPLORE_QUESTIONS -> {
                    GkQuestionsListView(
                        questions = filteredQuestions,
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onCompleted = onLessonCompleted
                    )
                }
                GkTab.INTERACTIVE_QUIZ -> {
                    GkInteractiveQuizView(
                        questions = filteredQuestions,
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onSuccess = { stars ->
                            showConfetti = true
                            onQuizPassed(stars)
                        }
                    )
                }
            }
        }

        ConfettiCelebration(isActive = showConfetti)
    }
}

@Composable
fun GkQuestionsListView(
    questions: List<GkQuestion>,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onCompleted: () -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(questions) { q ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("gk_card_${q.id}"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                            Text(text = q.emoji, fontSize = 28.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(q.category.colorHex).copy(alpha = 0.15f))
                                    .padding(horizontal = 8.dp, vertical = 2.dp)
                            ) {
                                Text(
                                    text = "Q${q.id} • ${q.category.title}",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(q.category.colorHex)
                                )
                            }
                        }

                        IconButton(
                            onClick = {
                                audioHelper.speakBilingual(
                                    "${q.question} Answer is: ${q.answer}.",
                                    q.hindiExplanation,
                                    isMuted
                                )
                                onCompleted()
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE8F5E9))
                        ) {
                            Icon(
                                imageVector = Icons.Default.VolumeUp,
                                contentDescription = "Listen Question",
                                tint = MintGreen,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = q.question,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Answer Pill
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(0xFFE1F5FE))
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Answer: ", fontSize = 12.sp, color = SkyBluePrimary, fontWeight = FontWeight.SemiBold)
                        Text(text = q.answer, fontSize = 13.sp, fontWeight = FontWeight.Black, color = SkyBluePrimary)
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Hindi: ${q.hindiExplanation}",
                        fontSize = 13.sp,
                        color = Color(0xFF2E7D32),
                        fontWeight = FontWeight.Medium,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun GkInteractiveQuizView(
    questions: List<GkQuestion>,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onSuccess: (Int) -> Unit
) {
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<String?>(null) }
    var isAnswerCorrect by remember { mutableStateOf<Boolean?>(null) }

    val currentQ = questions[currentIndex % questions.size]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Question
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Question ${(currentIndex % questions.size) + 1} of ${questions.size}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF64748B)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = currentQ.emoji,
                        fontSize = 58.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = currentQ.question,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 22.sp
                    )
                }

                // 4 Multiple Choice Options
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    currentQ.options.forEachIndexed { i, opt ->
                        val isChosen = selectedOption == opt
                        val isThisCorrect = opt == currentQ.answer

                        val bg = when {
                            isChosen && isThisCorrect -> Color(0xFFE8F5E9)
                            isChosen && !isThisCorrect -> Color(0xFFFFEBEE)
                            else -> Color(0xFFF8FAFC)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .clickable(enabled = isAnswerCorrect != true) {
                                    selectedOption = opt
                                    if (isThisCorrect) {
                                        isAnswerCorrect = true
                                        audioHelper.speakEnglish("Excellent! That is the correct answer!", isMuted)
                                        onSuccess(5)
                                    } else {
                                        isAnswerCorrect = false
                                        audioHelper.speakEnglish("Try again, Little Champion!", isMuted)
                                    }
                                }
                                .testTag("gk_opt_$i"),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = bg)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 14.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(
                                    text = opt,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isChosen && isThisCorrect) MintGreen else Color(0xFF1E293B)
                                )
                            }
                        }
                    }
                }

                // Feedback & Next Button
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    if (isAnswerCorrect == true) {
                        Text(
                            text = "Hindi: ${currentQ.hindiExplanation}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF2E7D32),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = {
                                currentIndex++
                                selectedOption = null
                                isAnswerCorrect = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ChampionGold),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Next GK Question ⭐", fontWeight = FontWeight.Black, fontSize = 15.sp, color = Color.White)
                        }
                    } else if (isAnswerCorrect == false) {
                        Text(
                            text = "Think carefully and choose again! 🌟",
                            color = Color(0xFFE65100),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                    }
                }
            }
        }
    }
}
