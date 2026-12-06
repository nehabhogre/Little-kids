package com.example.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AudioHelper
import com.example.data.UserProgressManager
import com.example.model.ScreenRoute
import com.example.ui.components.TopKidBar
import com.example.ui.screens.AlphabetScreen
import com.example.ui.screens.ColoringHomeScreen
import com.example.ui.screens.ColoringWorkspaceScreen
import com.example.ui.screens.GkScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MathScreen
import com.example.ui.screens.NumberScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.RewardsScreen
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.SkyBluePrimary

@Composable
fun MainApp(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val progressManager = remember { UserProgressManager(context) }
    val audioHelper = remember { AudioHelper(context) }

    DisposableEffect(Unit) {
        onDispose {
            audioHelper.release()
        }
    }

    val profile by progressManager.profile.collectAsState()
    val isMuted by progressManager.isMuted.collectAsState()
    val dailyQuests by progressManager.dailyQuests.collectAsState()
    val openedGifts by progressManager.openedGifts.collectAsState()
    val savedArtworks by progressManager.savedArtworks.collectAsState()

    var currentScreen by remember { mutableStateOf(ScreenRoute.HOME) }
    var activeColoringObject by remember { mutableStateOf<com.example.model.ColoringObject?>(null) }
    var activeInitialFills by remember { mutableStateOf<Map<String, Long>>(emptyMap()) }

    val currentLevel = progressManager.getCurrentLevel()
    val nextLevel = progressManager.getNextLevel()
    val progressPercentage = progressManager.getProgressPercentage()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopKidBar(
                childName = profile.name,
                avatarEmoji = profile.avatarEmoji,
                totalStars = profile.totalStars,
                levelInfo = currentLevel,
                isMuted = isMuted,
                onToggleMute = { progressManager.toggleMute() },
                onAvatarClick = { currentScreen = ScreenRoute.PROFILE }
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .testTag("kid_bottom_nav"),
                containerColor = Color.White,
                tonalElevation = 6.dp
            ) {
                NavigationBarItem(
                    selected = currentScreen == ScreenRoute.HOME,
                    onClick = { currentScreen = ScreenRoute.HOME },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = { Text("Home", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SkyBluePrimary,
                        selectedTextColor = SkyBluePrimary,
                        indicatorColor = Color(0xFFE1F5FE)
                    ),
                    modifier = Modifier.testTag("nav_item_home")
                )

                NavigationBarItem(
                    selected = currentScreen == ScreenRoute.PROGRESS,
                    onClick = { currentScreen = ScreenRoute.PROGRESS },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.EmojiEvents,
                            contentDescription = "Progress"
                        )
                    },
                    label = { Text("Progress", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = ChampionGold,
                        selectedTextColor = ChampionGold,
                        indicatorColor = Color(0xFFFFF3CD)
                    ),
                    modifier = Modifier.testTag("nav_item_progress")
                )

                NavigationBarItem(
                    selected = currentScreen == ScreenRoute.REWARDS,
                    onClick = { currentScreen = ScreenRoute.REWARDS },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.CardGiftcard,
                            contentDescription = "Rewards"
                        )
                    },
                    label = { Text("Rewards", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFFF5252),
                        selectedTextColor = Color(0xFFFF5252),
                        indicatorColor = Color(0xFFFFEBEE)
                    ),
                    modifier = Modifier.testTag("nav_item_rewards")
                )

                NavigationBarItem(
                    selected = currentScreen == ScreenRoute.PROFILE,
                    onClick = { currentScreen = ScreenRoute.PROFILE },
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile"
                        )
                    },
                    label = { Text("Profile", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SkyBluePrimary,
                        selectedTextColor = SkyBluePrimary,
                        indicatorColor = Color(0xFFE1F5FE)
                    ),
                    modifier = Modifier.testTag("nav_item_profile")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentScreen) {
                ScreenRoute.HOME -> {
                    HomeScreen(
                        profile = profile,
                        levelInfo = currentLevel,
                        progressPercentage = progressPercentage,
                        dailyQuests = dailyQuests,
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onNavigate = { currentScreen = it }
                    )
                }
                ScreenRoute.ALPHABET_WORLD -> {
                    AlphabetScreen(
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onBack = { currentScreen = ScreenRoute.HOME },
                        onLessonCompleted = { progressManager.incrementAlphabetProgress() },
                        onQuizPassed = { stars -> progressManager.recordQuizCompletion(true, stars) }
                    )
                }
                ScreenRoute.NUMBER_ADVENTURE -> {
                    NumberScreen(
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onBack = { currentScreen = ScreenRoute.HOME },
                        onLessonCompleted = { progressManager.incrementNumberProgress() },
                        onQuizPassed = { stars -> progressManager.recordQuizCompletion(true, stars) }
                    )
                }
                ScreenRoute.MATHS_FUN -> {
                    MathScreen(
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onBack = { currentScreen = ScreenRoute.HOME },
                        onLessonCompleted = { progressManager.incrementMathProgress() },
                        onQuizPassed = { stars -> progressManager.recordQuizCompletion(true, stars) }
                    )
                }
                ScreenRoute.SMART_GK -> {
                    GkScreen(
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onBack = { currentScreen = ScreenRoute.HOME },
                        onLessonCompleted = { progressManager.incrementGkProgress() },
                        onQuizPassed = { stars -> progressManager.recordQuizCompletion(true, stars) }
                    )
                }
                ScreenRoute.COLORING_STUDIO -> {
                    val activeObj = activeColoringObject
                    if (activeObj != null) {
                        ColoringWorkspaceScreen(
                            coloringObject = activeObj,
                            audioHelper = audioHelper,
                            isMuted = isMuted,
                            initialFills = activeInitialFills,
                            onSaveArtwork = { artwork ->
                                progressManager.saveArtwork(artwork)
                            },
                            onBack = {
                                activeColoringObject = null
                            }
                        )
                    } else {
                        ColoringHomeScreen(
                            totalStars = profile.totalStars,
                            completedArtworksCount = profile.completedColoringCount,
                            savedArtworks = savedArtworks,
                            audioHelper = audioHelper,
                            isMuted = isMuted,
                            onSelectObject = { selectedObj, fills ->
                                activeColoringObject = selectedObj
                                activeInitialFills = fills
                            },
                            onDeleteArtwork = { artId ->
                                progressManager.deleteArtwork(artId)
                            },
                            onBack = { currentScreen = ScreenRoute.HOME }
                        )
                    }
                }
                ScreenRoute.PROGRESS -> {
                    ProgressScreen(
                        profile = profile,
                        currentLevel = currentLevel,
                        nextLevel = nextLevel,
                        progressPercentage = progressPercentage,
                        onBack = { currentScreen = ScreenRoute.HOME }
                    )
                }
                ScreenRoute.REWARDS -> {
                    RewardsScreen(
                        totalStars = profile.totalStars,
                        openedGifts = openedGifts,
                        audioHelper = audioHelper,
                        isMuted = isMuted,
                        onOpenGift = { progressManager.openGift(it) },
                        onBack = { currentScreen = ScreenRoute.HOME }
                    )
                }
                ScreenRoute.PROFILE -> {
                    ProfileScreen(
                        profile = profile,
                        isMuted = isMuted,
                        onToggleMute = { progressManager.toggleMute() },
                        onUpdateProfile = { name, age, avatar ->
                            progressManager.updateProfile(name, age, avatar)
                        },
                        onResetProgress = { progressManager.resetProgress() },
                        onBack = { currentScreen = ScreenRoute.HOME }
                    )
                }
            }
        }
    }
}
