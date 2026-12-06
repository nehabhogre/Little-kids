package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AudioHelper
import com.example.data.UserProgressManager
import com.example.model.RewardGift
import com.example.ui.components.ConfettiCelebration
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.CoralFun
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SkyBluePrimary
import kotlinx.coroutines.launch

@Composable
fun RewardsScreen(
    totalStars: Int,
    openedGifts: Set<String>,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    onOpenGift: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var selectedGiftToReveal by remember { mutableStateOf<RewardGift?>(null) }
    var showConfetti by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    // Gift Box Animation
    val infiniteTransition = rememberInfiniteTransition(label = "gift_wiggle")
    val wiggleOffset by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 350, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wiggle"
    )

    Box(modifier = modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(
                            text = "🎁 My Gift Box & Rewards",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Tap to open special champion surprises!",
                            fontSize = 12.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
            }

            // Big Mystery Gift Box Card
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val nextToOpen = UserProgressManager.ALL_GIFTS.firstOrNull {
                                totalStars >= it.requiredStars && !openedGifts.contains(it.id)
                            } ?: UserProgressManager.ALL_GIFTS.first()

                            selectedGiftToReveal = nextToOpen
                            onOpenGift(nextToOpen.id)
                            showConfetti = true
                            audioHelper.speakEnglish(
                                "Congratulations Little Champion! You opened ${nextToOpen.title}!",
                                isMuted
                            )
                        }
                        .testTag("mystery_gift_box"),
                    shape = RoundedCornerShape(26.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0xFFFF8A80), Color(0xFFFF5252))
                                )
                            )
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(90.dp)
                                    .offset { IntOffset(wiggleOffset.toInt(), 0) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "🎁",
                                    fontSize = 72.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "TAP TO OPEN MYSTERY GIFT!",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Black,
                                color = Color.White
                            )

                            Text(
                                text = "New gifts unlock with more stars ⭐",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            // Unwrapped Gift Dialog / Preview Banner if active
            if (selectedGiftToReveal != null) {
                item {
                    val gift = selectedGiftToReveal!!
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9E6)),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = "🎉 SPECIAL GIFT UNLOCKED! 🎉", fontWeight = FontWeight.Black, color = Color(0xFFE65100), fontSize = 15.sp)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = gift.emoji, fontSize = 56.sp)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = gift.title, fontSize = 20.sp, fontWeight = FontWeight.Black)
                            Text(text = gift.description, fontSize = 13.sp, color = Color(0xFF64748B), textAlign = TextAlign.Center)
                            Spacer(modifier = Modifier.height(10.dp))
                            Button(
                                onClick = { selectedGiftToReveal = null },
                                colors = ButtonDefaults.buttonColors(containerColor = ChampionGold),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Text("Yay! Keep Learning ⭐", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            // All Rewards Collection List
            item {
                Text(
                    text = "🏆 All Digital Trophies & Stickers",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            items(UserProgressManager.ALL_GIFTS) { gift ->
                val isUnlocked = totalStars >= gift.requiredStars
                val isOpened = openedGifts.contains(gift.id)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = isUnlocked) {
                            selectedGiftToReveal = gift
                            onOpenGift(gift.id)
                            showConfetti = true
                            audioHelper.speakEnglish("You have unlocked ${gift.title}!", isMuted)
                        }
                        .testTag("gift_item_${gift.id}"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isOpened) Color(0xFFF0FDF4) else if (isUnlocked) Color.White else Color(0xFFF8FAFC)
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isOpened) Color(0xFFDCFCE7) else if (isUnlocked) Color(0xFFFFF3CD) else Color(0xFFE2E8F0)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isUnlocked) gift.emoji else "🔒",
                                    fontSize = 24.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Text(
                                    text = gift.title,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else Color(0xFF94A3B8)
                                )
                                Text(
                                    text = if (isUnlocked) gift.description else "Unlocks at ${gift.requiredStars} Stars ⭐",
                                    fontSize = 11.sp,
                                    color = Color(0xFF64748B)
                                )
                            }
                        }

                        Text(
                            text = if (isOpened) "Opened" else if (isUnlocked) "Open!" else "${gift.requiredStars} ⭐",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isOpened) MintGreen else if (isUnlocked) ChampionGold else Color(0xFF94A3B8)
                        )
                    }
                }
            }
        }

        ConfettiCelebration(isActive = showConfetti)
    }
}
