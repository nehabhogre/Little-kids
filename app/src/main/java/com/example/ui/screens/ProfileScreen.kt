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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChildProfile
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.CoralFun
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SkyBluePrimary

@Composable
fun ProfileScreen(
    profile: ChildProfile,
    isMuted: Boolean,
    onToggleMute: () -> Unit,
    onUpdateProfile: (name: String, ageGroup: String, avatar: String) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    var childName by remember { mutableStateOf(profile.name) }
    var selectedAge by remember { mutableStateOf(profile.ageGroup) }
    var selectedAvatar by remember { mutableStateOf(profile.avatarEmoji) }

    var isParentDashboardUnlocked by remember { mutableStateOf(false) }
    var showParentGateDialog by remember { mutableStateOf(false) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }
    var parentGateAnswer by remember { mutableStateOf("") }
    var parentGateError by remember { mutableStateOf(false) }

    val ageOptions = listOf("3-4 yrs (Playgroup/Nursery)", "4-5 yrs (LKG)", "5-6 yrs (UKG)", "6-7 yrs (1st Std)")
    val avatarOptions = listOf("🦁", "🐘", "🐰", "🧸", "🐶", "🐯", "🦸", "👑")

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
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
                        text = "👤 Child Profile & Parent Zone",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Customize profile and parental controls",
                        fontSize = 12.sp,
                        color = Color(0xFF64748B)
                    )
                }
            }
        }

        // Child Profile Customizer Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Text(
                        text = "Child Profile Settings",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Nickname input
                    OutlinedTextField(
                        value = childName,
                        onValueChange = {
                            childName = it
                            onUpdateProfile(it, selectedAge, selectedAvatar)
                        },
                        label = { Text("Child's Nickname") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("child_name_input"),
                        shape = RoundedCornerShape(14.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Choose Mascot Avatar
                    Text(text = "Choose Mascot Avatar:", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(avatarOptions) { av ->
                            val isChosen = selectedAvatar == av
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(if (isChosen) ChampionGold else Color(0xFFF1F5F9))
                                    .clickable {
                                        selectedAvatar = av
                                        onUpdateProfile(childName, selectedAge, av)
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = av, fontSize = 24.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Age Group Selector
                    Text(text = "Select Age Group / Class:", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ageOptions.forEach { age ->
                            val isSelected = selectedAge == age
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) Color(0xFFE1F5FE) else Color(0xFFF8FAFC))
                                    .clickable {
                                        selectedAge = age
                                        onUpdateProfile(childName, age, selectedAvatar)
                                    }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = age,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) SkyBluePrimary else Color(0xFF334155)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Sound & Speech Settings
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Voice Pronunciation & Sound", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Text(text = if (isMuted) "Audio is Muted" else "English & Hindi audio active", fontSize = 12.sp, color = Color(0xFF64748B))
                    }
                    Switch(
                        checked = !isMuted,
                        onCheckedChange = { onToggleMute() },
                        colors = SwitchDefaults.colors(checkedThumbColor = ChampionGold, checkedTrackColor = Color(0xFFFFF3CD))
                    )
                }
            }
        }

        // PARENT DASHBOARD (GATED)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isParentDashboardUnlocked) Color.White else Color(0xFFF8FAFC)
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (isParentDashboardUnlocked) Icons.Default.Security else Icons.Default.Lock,
                                contentDescription = null,
                                tint = if (isParentDashboardUnlocked) MintGreen else CoralFun
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Parent Dashboard",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Black
                            )
                        }

                        if (!isParentDashboardUnlocked) {
                            Button(
                                onClick = {
                                    parentGateAnswer = ""
                                    parentGateError = false
                                    showParentGateDialog = true
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = SkyBluePrimary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Unlock 🔒", fontSize = 12.sp)
                            }
                        }
                    }

                    if (isParentDashboardUnlocked) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "✅ Parental Access Granted",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = MintGreen
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        // Learning Analytics
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(text = "• Total Stars Earned: ${profile.totalStars}", fontSize = 13.sp)
                            Text(text = "• Quizzes Solved: ${profile.quizzesCompleted}", fontSize = 13.sp)
                            Text(text = "• Alphabets Completed: ${profile.completedAlphabetCount}/26", fontSize = 13.sp)
                            Text(text = "• Numbers Completed: ${profile.completedNumberCount}/20", fontSize = 13.sp)
                            Text(text = "• GK Facts Explored: ${profile.completedGkCount}/100", fontSize = 13.sp)
                            Text(text = "• Artworks Colored: ${profile.completedColoringCount}/30", fontSize = 13.sp)
                            Text(text = "• Streak: ${profile.streakDays} active days", fontSize = 13.sp)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Reset Progress Button
                        Button(
                            onClick = { showResetConfirmDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE), contentColor = Color(0xFFD32F2F)),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reset Learning Progress", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Protected by a simple parental gate so children cannot accidentally reset data.",
                            fontSize = 12.sp,
                            color = Color(0xFF64748B)
                        )
                    }
                }
            }
        }
    }

    // Parental Gate Math Question Dialog
    if (showParentGateDialog) {
        AlertDialog(
            onDismissRequest = { showParentGateDialog = false },
            title = {
                Text(text = "Parental Gate 🛡️", fontWeight = FontWeight.Bold)
            },
            text = {
                Column {
                    Text(text = "Parents Only: Please solve this math equation to continue:")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "What is 7 + 5 = ?", fontWeight = FontWeight.Black, fontSize = 20.sp, color = SkyBluePrimary)
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = parentGateAnswer,
                        onValueChange = { parentGateAnswer = it },
                        label = { Text("Your Answer") },
                        isError = parentGateError,
                        shape = RoundedCornerShape(12.dp)
                    )
                    if (parentGateError) {
                        Text(text = "Incorrect answer, please try again.", color = Color(0xFFD32F2F), fontSize = 12.sp)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (parentGateAnswer.trim() == "12") {
                            isParentDashboardUnlocked = true
                            showParentGateDialog = false
                        } else {
                            parentGateError = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBluePrimary)
                ) {
                    Text("Unlock")
                }
            },
            dismissButton = {
                TextButton(onClick = { showParentGateDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Reset Confirmation Dialog
    if (showResetConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showResetConfirmDialog = false },
            title = { Text("Reset All Progress?", fontWeight = FontWeight.Bold) },
            text = { Text("This will reset all stars, quiz scores, and unlocked badges. Are you sure?") },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetConfirmDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Text("Yes, Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
