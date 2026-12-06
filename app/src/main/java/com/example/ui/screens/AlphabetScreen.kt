package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ViewCarousel
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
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
import com.example.data.AlphabetData
import com.example.data.AudioHelper
import com.example.model.AlphabetItem
import com.example.ui.components.ConfettiCelebration
import com.example.ui.components.InteractiveFlashcard
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SkyBluePrimary

enum class AlphabetTab {
    EXPLORE_GRID,
    FLASHCARDS,
    QUIZ_GAMES
}

enum class AlphabetQuizType(val title: String) {
    FIND_PICTURE("Find Picture"),
    FIND_LETTER("Find Letter"),
    MISSING_LETTER("Missing Letter"),
    MATCH_PAIRS("Match Pairs")
}

@Composable
fun AlphabetScreen(
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onBack: () -> Unit,
    onLessonCompleted: () -> Unit,
    onQuizPassed: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedTab by remember { mutableStateOf(AlphabetTab.EXPLORE_GRID) }
    var selectedAlphabetIndex by remember { mutableIntStateOf(0) }
    var activeQuizType by remember { mutableStateOf(AlphabetQuizType.FIND_PICTURE) }
    var showConfetti by remember { mutableStateOf(false) }

    val currentItem = AlphabetData.items[selectedAlphabetIndex]

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Bar with Back button and Title
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("alphabet_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back to Home",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "ABC Alphabet World",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Learn A to Z with Voice & Quizzes",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B)
                    )
                }

                IconButton(
                    onClick = {
                        audioHelper.speakBilingual(
                            currentItem.englishPronunciation,
                            currentItem.hindiPronunciation,
                            isMuted
                        )
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFFFF3CD))
                ) {
                    Icon(
                        imageVector = Icons.Default.VolumeUp,
                        contentDescription = "Play Pronunciation",
                        tint = Color(0xFFE65100),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Tabs: Explore (Grid), Flashcards (Swiper), Quiz Games
            ScrollableTabRow(
                selectedTabIndex = selectedTab.ordinal,
                containerColor = Color.White,
                contentColor = SkyBluePrimary,
                edgePadding = 16.dp
            ) {
                Tab(
                    selected = selectedTab == AlphabetTab.EXPLORE_GRID,
                    onClick = { selectedTab = AlphabetTab.EXPLORE_GRID },
                    text = { Text("🔤 All Letters", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = selectedTab == AlphabetTab.FLASHCARDS,
                    onClick = { selectedTab = AlphabetTab.FLASHCARDS },
                    text = { Text("🃏 Flashcards", fontWeight = FontWeight.Bold) }
                )
                Tab(
                    selected = selectedTab == AlphabetTab.QUIZ_GAMES,
                    onClick = { selectedTab = AlphabetTab.QUIZ_GAMES },
                    text = { Text("🎮 4 Quiz Games", fontWeight = FontWeight.Bold) }
                )
            }

            when (selectedTab) {
                AlphabetTab.EXPLORE_GRID -> {
                    AlphabetGridView(
                        items = AlphabetData.items,
                        onSelectItem = { item, index ->
                            selectedAlphabetIndex = index
                            audioHelper.speakBilingual(
                                item.englishPronunciation,
                                item.hindiPronunciation,
                                isMuted
                            )
                            onLessonCompleted()
                            selectedTab = AlphabetTab.FLASHCARDS
                        }
                    )
                }
                AlphabetTab.FLASHCARDS -> {
                    AlphabetFlashcardView(
                        item = currentItem,
                        currentIndex = selectedAlphabetIndex,
                        totalCount = AlphabetData.items.size,
                        onPrevious = {
                            if (selectedAlphabetIndex > 0) {
                                selectedAlphabetIndex--
                                val item = AlphabetData.items[selectedAlphabetIndex]
                                audioHelper.speakBilingual(
                                    item.englishPronunciation,
                                    item.hindiPronunciation,
                                    isMuted
                                )
                                onLessonCompleted()
                            }
                        },
                        onNext = {
                            if (selectedAlphabetIndex < AlphabetData.items.size - 1) {
                                selectedAlphabetIndex++
                                val item = AlphabetData.items[selectedAlphabetIndex]
                                audioHelper.speakBilingual(
                                    item.englishPronunciation,
                                    item.hindiPronunciation,
                                    isMuted
                                )
                                onLessonCompleted()
                            }
                        },
                        onSpeak = {
                            audioHelper.speakBilingual(
                                currentItem.englishPronunciation,
                                currentItem.hindiPronunciation,
                                isMuted
                            )
                        }
                    )
                }
                AlphabetTab.QUIZ_GAMES -> {
                    AlphabetQuizSection(
                        activeQuizType = activeQuizType,
                        onSelectQuizType = { activeQuizType = it },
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
fun AlphabetGridView(
    items: List<AlphabetItem>,
    onSelectItem: (AlphabetItem, Int) -> Unit
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items.size) { index ->
            val item = items[index]
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectItem(item, index) }
                    .testTag("letter_card_${item.letter}"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = item.emoji,
                        fontSize = 32.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${item.uppercase} ${item.lowercase}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(item.colorHex)
                    )
                    Text(
                        text = item.word,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF64748B)
                    )
                }
            }
        }
    }
}

@Composable
fun AlphabetFlashcardView(
    item: AlphabetItem,
    currentIndex: Int,
    totalCount: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSpeak: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Counter indicator
        Text(
            text = "Letter ${currentIndex + 1} of $totalCount",
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF64748B)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 3D Flashcard
        InteractiveFlashcard(
            bigSymbol = item.uppercase,
            subSymbol = item.lowercase,
            title = "${item.word} • ${item.hindiMeaning}",
            emoji = item.emoji,
            hindiMeaning = "${item.word} यानी ${item.hindiMeaning}",
            hindiExplanation = item.hindiExplanation,
            englishPronunciation = item.englishPronunciation,
            accentColor = Color(item.colorHex),
            onSpeak = onSpeak
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Navigation controls (Prev / Speak / Next)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onPrevious,
                enabled = currentIndex > 0,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE2E8F0), contentColor = Color(0xFF1E293B)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous")
                Spacer(modifier = Modifier.width(4.dp))
                Text("Previous")
            }

            IconButton(
                onClick = onSpeak,
                modifier = Modifier
                    .size(54.dp)
                    .clip(CircleShape)
                    .background(ChampionGold)
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Speak",
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }

            Button(
                onClick = onNext,
                enabled = currentIndex < totalCount - 1,
                colors = ButtonDefaults.buttonColors(containerColor = SkyBluePrimary),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Next")
                Spacer(modifier = Modifier.width(4.dp))
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Next")
            }
        }
    }
}

@Composable
fun AlphabetQuizSection(
    activeQuizType: AlphabetQuizType,
    onSelectQuizType: (AlphabetQuizType) -> Unit,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onSuccess: (Int) -> Unit
) {
    var questionSeed by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswerCorrect by remember { mutableStateOf<Boolean?>(null) }
    var hintText by remember { mutableStateOf<String?>(null) }

    // Prepare randomized quiz question based on active quiz type
    val allItems = AlphabetData.items
    val currentLetter = allItems[questionSeed % allItems.size]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Quiz Type Selector Pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            AlphabetQuizType.values().forEach { quizType ->
                val isSelected = activeQuizType == quizType
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (isSelected) SkyBluePrimary else Color(0xFFF1F5F9))
                        .clickable {
                            onSelectQuizType(quizType)
                            selectedAnswer = null
                            isAnswerCorrect = null
                            hintText = null
                        }
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = quizType.title,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.White else Color(0xFF64748B)
                    )
                }
            }
        }

        // Quiz Card Container
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Question Header
                when (activeQuizType) {
                    AlphabetQuizType.FIND_PICTURE -> {
                        Text(
                            text = "Which picture starts with '${currentLetter.uppercase}'?",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = "Letter: ${currentLetter.uppercase} ${currentLetter.lowercase}",
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Black,
                            color = Color(currentLetter.colorHex)
                        )
                    }
                    AlphabetQuizType.FIND_LETTER -> {
                        Text(
                            text = "Which letter does this start with?",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = currentLetter.emoji,
                            fontSize = 64.sp
                        )
                        Text(
                            text = currentLetter.word,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1E293B)
                        )
                    }
                    AlphabetQuizType.MISSING_LETTER -> {
                        val idx = questionSeed % 23
                        val l1 = allItems[idx].uppercase
                        val l2 = allItems[idx + 1].uppercase
                        val missing = allItems[idx + 2].uppercase
                        val l4 = allItems[idx + 3].uppercase

                        Text(
                            text = "Fill in the missing letter!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(vertical = 12.dp)
                        ) {
                            Text(text = "$l1,  $l2, ", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(Color(0xFFFFF3CD)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isAnswerCorrect == true) missing else "?",
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Black,
                                    color = Color(0xFFE65100)
                                )
                            }
                            Text(text = ",  $l4", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    AlphabetQuizType.MATCH_PAIRS -> {
                        Text(
                            text = "Match the letter to its buddy!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "${currentLetter.uppercase} ${currentLetter.lowercase}",
                                fontSize = 42.sp,
                                fontWeight = FontWeight.Black,
                                color = Color(currentLetter.colorHex)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(text = "🤝 ?", fontSize = 34.sp)
                        }
                    }
                }

                // Multiple Choice Options (4 Choices)
                val options = remember(questionSeed, activeQuizType) {
                    when (activeQuizType) {
                        AlphabetQuizType.FIND_PICTURE -> {
                            val wrong = allItems.filter { it.letter != currentLetter.letter }.shuffled().take(3)
                            (listOf(currentLetter) + wrong).shuffled()
                        }
                        AlphabetQuizType.FIND_LETTER -> {
                            val wrong = allItems.filter { it.letter != currentLetter.letter }.shuffled().take(3)
                            (listOf(currentLetter) + wrong).shuffled()
                        }
                        AlphabetQuizType.MISSING_LETTER -> {
                            val missing = allItems[(questionSeed % 23) + 2]
                            val wrong = allItems.filter { it.letter != missing.letter }.shuffled().take(3)
                            (listOf(missing) + wrong).shuffled()
                        }
                        AlphabetQuizType.MATCH_PAIRS -> {
                            val wrong = allItems.filter { it.letter != currentLetter.letter }.shuffled().take(3)
                            (listOf(currentLetter) + wrong).shuffled()
                        }
                    }
                }

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(options.size) { i ->
                        val opt = options[i]
                        val isChosen = selectedAnswer == opt.word || selectedAnswer == opt.uppercase
                        val isThisCorrect = when (activeQuizType) {
                            AlphabetQuizType.MISSING_LETTER -> opt.letter == allItems[(questionSeed % 23) + 2].letter
                            else -> opt.letter == currentLetter.letter
                        }

                        val cardBg = when {
                            isChosen && isThisCorrect -> Color(0xFFE8F5E9)
                            isChosen && !isThisCorrect -> Color(0xFFFFEBEE)
                            else -> Color(0xFFF8FAFC)
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(72.dp)
                                .clickable(enabled = isAnswerCorrect != true) {
                                    val answerKey = if (activeQuizType == AlphabetQuizType.FIND_LETTER) opt.uppercase else opt.word
                                    selectedAnswer = answerKey
                                    if (isThisCorrect) {
                                        isAnswerCorrect = true
                                        hintText = "Super! ${currentLetter.uppercase} for ${currentLetter.word}!"
                                        audioHelper.speakEnglish("Excellent! You found the right answer!", isMuted)
                                        onSuccess(5)
                                    } else {
                                        isAnswerCorrect = false
                                        hintText = "Oops! Try again, Little Champion!"
                                        audioHelper.speakEnglish("Try again! You can do it!", isMuted)
                                    }
                                }
                                .testTag("quiz_option_$i"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (activeQuizType == AlphabetQuizType.FIND_PICTURE) {
                                    Text(text = opt.emoji, fontSize = 28.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = opt.word, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                } else {
                                    Text(
                                        text = "${opt.uppercase} ${opt.lowercase}",
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color(opt.colorHex)
                                    )
                                }
                            }
                        }
                    }
                }

                // Feedback & Next Button
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (hintText != null) {
                        Text(
                            text = hintText!!,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isAnswerCorrect == true) MintGreen else Color(0xFFD32F2F)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    if (isAnswerCorrect == true) {
                        Button(
                            onClick = {
                                questionSeed++
                                selectedAnswer = null
                                isAnswerCorrect = null
                                hintText = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ChampionGold),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Next Question ⭐", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color.White)
                        }
                    }
                }
            }
        }
    }
}
