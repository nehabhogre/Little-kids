package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AudioHelper
import com.example.data.MathData
import com.example.model.MathCategory
import com.example.model.MathProblem
import com.example.ui.components.ConfettiCelebration
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.MintGreen
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SkyBluePrimary

@Composable
fun MathScreen(
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onBack: () -> Unit,
    onLessonCompleted: () -> Unit,
    onQuizPassed: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedCategory by remember { mutableStateOf(MathCategory.ADDITION) }
    var problemIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var isCorrect by remember { mutableStateOf<Boolean?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    val problems = remember(selectedCategory) { MathData.getProblemsForCategory(selectedCategory) }
    val currentProblem = problems[problemIndex % problems.size]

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
                    modifier = Modifier.testTag("math_back_btn")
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
                        text = "Maths Fun World",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Addition • Subtraction • Multiplication",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B)
                    )
                }

                IconButton(
                    onClick = {
                        val speech = when (selectedCategory) {
                            MathCategory.ADDITION -> "${currentProblem.num1} plus ${currentProblem.num2} equals what?"
                            MathCategory.SUBTRACTION -> "${currentProblem.num1} minus ${currentProblem.num2} equals what?"
                            MathCategory.MULTIPLICATION -> "${currentProblem.num1} times ${currentProblem.num2} equals what?"
                        }
                        audioHelper.speakBilingual(speech, currentProblem.explanation, isMuted)
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFEDE7F6))
                ) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = "Audio Question",
                        tint = RoyalPurple,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Categories Tab Row
            TabRow(
                selectedTabIndex = selectedCategory.ordinal,
                containerColor = Color.White,
                contentColor = RoyalPurple
            ) {
                MathCategory.values().forEach { cat ->
                    Tab(
                        selected = selectedCategory == cat,
                        onClick = {
                            selectedCategory = cat
                            problemIndex = 0
                            selectedAnswer = null
                            isCorrect = null
                        },
                        text = {
                            Text(
                                text = "${cat.emoji} ${cat.name.lowercase().capitalize()}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    )
                }
            }

            // Question Container Card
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
                    shape = RoundedCornerShape(26.dp),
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
                        // Title & Visual Demonstration
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "Problem ${(problemIndex % problems.size) + 1} of ${problems.size}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF64748B)
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            when (selectedCategory) {
                                MathCategory.ADDITION -> {
                                    val group1 = List(currentProblem.num1) { currentProblem.emoji }.joinToString("")
                                    val group2 = List(currentProblem.num2) { currentProblem.emoji }.joinToString("")
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Text(text = group1, fontSize = 28.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = "+", fontSize = 28.sp, fontWeight = FontWeight.Black, color = RoyalPurple)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(text = group2, fontSize = 28.sp)
                                    }
                                }
                                MathCategory.SUBTRACTION -> {
                                    val totalObjects = List(currentProblem.num1) { currentProblem.emoji }.joinToString("")
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(text = totalObjects, fontSize = 28.sp)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "(Take away ${currentProblem.num2} ${currentProblem.emoji})",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFE53935)
                                        )
                                    }
                                }
                                MathCategory.MULTIPLICATION -> {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "${currentProblem.num1} groups of ${currentProblem.num2} ${currentProblem.emoji}",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = RoyalPurple
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        for (i in 0 until minOf(4, currentProblem.num1)) {
                                            val group = List(currentProblem.num2) { currentProblem.emoji }.joinToString(" ")
                                            Text(text = "Group ${i + 1}: $group", fontSize = 16.sp)
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Big Equation
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "${currentProblem.num1} ${currentProblem.operationSymbol} ${currentProblem.num2} = ",
                                    fontSize = 36.sp,
                                    fontWeight = FontWeight.Black,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(Color(0xFFFFF3CD)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (isCorrect == true) "${currentProblem.answer}" else "?",
                                        fontSize = 32.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color(0xFFE65100)
                                    )
                                }
                            }
                        }

                        // Multiple Choice 4 Options
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(currentProblem.options.size) { i ->
                                val opt = currentProblem.options[i]
                                val isSelected = selectedAnswer == opt
                                val isThisAnswerCorrect = opt == currentProblem.answer

                                val bg = when {
                                    isSelected && isThisAnswerCorrect -> Color(0xFFE8F5E9)
                                    isSelected && !isThisAnswerCorrect -> Color(0xFFFFEBEE)
                                    else -> Color(0xFFF8FAFC)
                                }

                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(64.dp)
                                        .clickable(enabled = isCorrect != true) {
                                            selectedAnswer = opt
                                            if (isThisAnswerCorrect) {
                                                isCorrect = true
                                                showConfetti = true
                                                audioHelper.speakEnglish("Brilliant! You solved it correctly!", isMuted)
                                                onLessonCompleted()
                                                onQuizPassed(5)
                                            } else {
                                                isCorrect = false
                                                audioHelper.speakEnglish("Try counting again! You can do it!", isMuted)
                                            }
                                        }
                                        .testTag("math_opt_$i"),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = bg)
                                ) {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "$opt",
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Black,
                                            color = RoyalPurple
                                        )
                                    }
                                }
                            }
                        }

                        // Explanation & Next Button
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            if (isCorrect == true) {
                                Text(
                                    text = currentProblem.explanation,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MintGreen,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Button(
                                    onClick = {
                                        problemIndex++
                                        selectedAnswer = null
                                        isCorrect = null
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ChampionGold),
                                    shape = RoundedCornerShape(16.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text("Next Math Puzzle ⭐", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color.White)
                                }
                            } else if (isCorrect == false) {
                                Text(
                                    text = "Count the fun shapes and try again! 🌟",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFE65100)
                                )
                            }
                        }
                    }
                }
            }
        }

        ConfettiCelebration(isActive = showConfetti)
    }
}
