package com.example.ui.screens

import android.graphics.Bitmap
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.AutoFixHigh
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FormatColorFill
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AudioHelper
import com.example.data.ColoringData
import com.example.model.ColoringAction
import com.example.model.ColoringObject
import com.example.model.DrawPoint
import com.example.model.DrawStroke
import com.example.model.SavedArtwork
import com.example.ui.components.ColoringCanvasView
import com.example.ui.components.ConfettiCelebration
import com.example.ui.theme.ChampionGold
import com.example.ui.theme.MintGreen
import com.example.ui.theme.SkyBluePrimary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class ColoringTool {
    BRUSH,
    BUCKET_FILL,
    ERASER
}

@Composable
fun ColoringWorkspaceScreen(
    coloringObject: ColoringObject,
    audioHelper: AudioHelper,
    isMuted: Boolean,
    initialFills: Map<String, Long> = emptyMap(),
    onSaveArtwork: (SavedArtwork) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    // Active tool & settings
    var currentTool by remember { mutableStateOf(ColoringTool.BUCKET_FILL) }
    var selectedColorIndex by remember { mutableStateOf(0) }
    var brushSize by remember { mutableFloatStateOf(24f) } // Small: 14f, Medium: 24f, Large: 42f

    // Segment bucket fills map
    val segmentFills = remember {
        mutableStateMapOf<String, Long>().apply {
            putAll(initialFills)
        }
    }

    // Freehand strokes
    val strokes = remember { mutableStateListOf<DrawStroke>() }
    var currentStroke by remember { mutableStateOf<DrawStroke?>(null) }

    // Undo / Redo stacks
    val undoStack = remember { mutableStateListOf<ColoringAction>() }
    val redoStack = remember { mutableStateListOf<ColoringAction>() }

    var showClearConfirmDialog by remember { mutableStateOf(false) }
    var showSavedSuccessDialog by remember { mutableStateOf(false) }
    var showConfetti by remember { mutableStateOf(false) }

    val activeColor = ColoringData.paletteColors[selectedColorIndex].second

    Box(modifier = modifier.fillMaxSize().background(Color(0xFFF1F5F9))) {
        Column(modifier = Modifier.fillMaxSize()) {
            // TOP BAR
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("workspace_back_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Text(
                            text = "${coloringObject.thumbnailEmoji} ${coloringObject.name}",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Black,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Undo, Redo, Save
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (undoStack.isNotEmpty()) {
                                    val action = undoStack.removeLast()
                                    redoStack.add(action)
                                    when (action) {
                                        is ColoringAction.StrokeAction -> {
                                            if (strokes.isNotEmpty()) strokes.removeLast()
                                        }
                                        is ColoringAction.BucketFillAction -> {
                                            segmentFills[action.segmentId] = action.previousColorHex
                                        }
                                    }
                                }
                            },
                            enabled = undoStack.isNotEmpty(),
                            modifier = Modifier.testTag("btn_undo")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Undo,
                                contentDescription = "Undo",
                                tint = if (undoStack.isNotEmpty()) Color(0xFF1E293B) else Color(0xFFCBD5E1)
                            )
                        }

                        IconButton(
                            onClick = {
                                if (redoStack.isNotEmpty()) {
                                    val action = redoStack.removeLast()
                                    undoStack.add(action)
                                    when (action) {
                                        is ColoringAction.StrokeAction -> {
                                            strokes.add(action.stroke)
                                        }
                                        is ColoringAction.BucketFillAction -> {
                                            segmentFills[action.segmentId] = action.newColorHex
                                        }
                                    }
                                }
                            },
                            enabled = redoStack.isNotEmpty(),
                            modifier = Modifier.testTag("btn_redo")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.Redo,
                                contentDescription = "Redo",
                                tint = if (redoStack.isNotEmpty()) Color(0xFF1E293B) else Color(0xFFCBD5E1)
                            )
                        }

                        Button(
                            onClick = {
                                val dateStr = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date())
                                val artwork = SavedArtwork(
                                    id = "art_${System.currentTimeMillis()}",
                                    objectId = coloringObject.id,
                                    objectName = coloringObject.name,
                                    categoryName = coloringObject.category.title,
                                    dateFormatted = dateStr,
                                    segmentFills = segmentFills.toMap(),
                                    strokeCount = strokes.size
                                )
                                onSaveArtwork(artwork)
                                showConfetti = true
                                showSavedSuccessDialog = true
                                audioHelper.speakEnglish(
                                    "Wow! Beautiful artwork! You are a Little Champion Artist!",
                                    isMuted
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MintGreen),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.testTag("btn_save_artwork")
                        ) {
                            Icon(imageVector = Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Save ⭐", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // HINT BANNER
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFF9E6))
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "💡 ${coloringObject.hint}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFD97706)
                    )
                    Text(
                        text = "Idea: ${coloringObject.suggestedColorName}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = coloringObject.suggestedColor
                    )
                }
            }

            // CENTER CANVAS
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(12.dp)
            ) {
                ColoringCanvasView(
                    coloringObject = coloringObject,
                    segmentFills = segmentFills,
                    strokes = strokes,
                    currentStroke = currentStroke,
                    isBucketMode = currentTool == ColoringTool.BUCKET_FILL,
                    onSegmentTapped = { segment ->
                        val prev = segmentFills[segment.id] ?: 0xFFFFFFFF
                        val newColorHex = activeColor.toArgb().toLong()
                        segmentFills[segment.id] = newColorHex
                        val action = ColoringAction.BucketFillAction(segment.id, prev, newColorHex)
                        undoStack.add(action)
                        redoStack.clear()
                    },
                    onStrokeStarted = { pos ->
                        val stroke = DrawStroke(
                            points = listOf(DrawPoint(pos.x, pos.y)),
                            colorHex = activeColor.toArgb().toLong(),
                            strokeWidth = brushSize,
                            isEraser = currentTool == ColoringTool.ERASER
                        )
                        currentStroke = stroke
                    },
                    onStrokeDragged = { pos ->
                        val cur = currentStroke
                        if (cur != null) {
                            currentStroke = cur.copy(points = cur.points + DrawPoint(pos.x, pos.y))
                        }
                    },
                    onStrokeEnded = {
                        val finished = currentStroke
                        if (finished != null && finished.points.isNotEmpty()) {
                            strokes.add(finished)
                            undoStack.add(ColoringAction.StrokeAction(finished))
                            redoStack.clear()
                        }
                        currentStroke = null
                    }
                )
            }

            // BOTTOM TOOLBAR & CONTROLS
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    // Tool Selection & Brush Size Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Tool Switchers (Bucket, Brush, Eraser, Clear)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            ToolButton(
                                icon = Icons.Default.FormatColorFill,
                                label = "Fill",
                                isSelected = currentTool == ColoringTool.BUCKET_FILL,
                                onClick = { currentTool = ColoringTool.BUCKET_FILL }
                            )
                            ToolButton(
                                icon = Icons.Default.Brush,
                                label = "Brush",
                                isSelected = currentTool == ColoringTool.BRUSH,
                                onClick = { currentTool = ColoringTool.BRUSH }
                            )
                            ToolButton(
                                icon = Icons.Default.AutoFixHigh,
                                label = "Eraser",
                                isSelected = currentTool == ColoringTool.ERASER,
                                onClick = { currentTool = ColoringTool.ERASER }
                            )
                            IconButton(
                                onClick = { showClearConfirmDialog = true },
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFFFEBEE))
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear All",
                                    tint = Color(0xFFD32F2F),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        // Brush Size Toggles (S, M, L)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("S" to 14f, "M" to 26f, "L" to 44f).forEach { (lbl, size) ->
                                val isChosen = brushSize == size
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(if (isChosen) SkyBluePrimary else Color(0xFFF1F5F9))
                                        .clickable { brushSize = size },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = lbl,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isChosen) Color.White else Color(0xFF64748B)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // 20 Kid-Friendly Colors Palette
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 4.dp)
                    ) {
                        items(ColoringData.paletteColors.size) { idx ->
                            val (colorName, col) = ColoringData.paletteColors[idx]
                            val isSelected = selectedColorIndex == idx

                            Box(
                                modifier = Modifier
                                    .size(if (isSelected) 42.dp else 36.dp)
                                    .clip(CircleShape)
                                    .background(col)
                                    .border(
                                        width = if (isSelected) 3.dp else 1.dp,
                                        color = if (isSelected) Color(0xFF1E293B) else Color(0xFFE2E8F0),
                                        shape = CircleShape
                                    )
                                    .clickable { selectedColorIndex = idx }
                                    .testTag("color_btn_$colorName"),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = colorName,
                                        tint = if (col == Color.White || col == Color(0xFFFFEB3B)) Color.Black else Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Confetti celebration
        ConfettiCelebration(isActive = showConfetti)
    }

    // Clear Confirmation Dialog
    if (showClearConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showClearConfirmDialog = false },
            title = { Text("Clear Artwork?", fontWeight = FontWeight.Bold) },
            text = { Text("Do you want to clear your painting and start fresh?") },
            confirmButton = {
                Button(
                    onClick = {
                        strokes.clear()
                        segmentFills.clear()
                        undoStack.clear()
                        redoStack.clear()
                        showClearConfirmDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Text("Clear All")
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearConfirmDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Save Success Dialog
    if (showSavedSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSavedSuccessDialog = false },
            title = { Text("🎨 Beautiful Artwork!", fontWeight = FontWeight.Black, color = MintGreen) },
            text = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "⭐ +5 Stars Earned! ⭐", fontWeight = FontWeight.Black, fontSize = 16.sp, color = ChampionGold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Your masterpiece has been saved into My Artworks gallery!")
                }
            },
            confirmButton = {
                Button(
                    onClick = { showSavedSuccessDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = ChampionGold)
                ) {
                    Text("Super Artist! ⭐", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
fun ToolButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) SkyBluePrimary else Color(0xFFF1F5F9))
            .clickable { onClick() }
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isSelected) Color.White else Color(0xFF64748B),
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else Color(0xFF64748B)
            )
        }
    }
}
