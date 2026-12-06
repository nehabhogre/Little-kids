package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.ColoringObject
import com.example.model.ColoringSegment
import com.example.model.DrawPoint
import com.example.model.DrawStroke
import com.example.model.SegmentPathType

@Composable
fun ColoringCanvasView(
    coloringObject: ColoringObject,
    segmentFills: Map<String, Long>,
    strokes: List<DrawStroke>,
    currentStroke: DrawStroke?,
    isBucketMode: Boolean,
    onSegmentTapped: (ColoringSegment) -> Unit,
    onStrokeStarted: (Offset) -> Unit,
    onStrokeDragged: (Offset) -> Unit,
    onStrokeEnded: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxSize()
            .testTag("coloring_canvas_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp))
                .background(Color.White)
                .pointerInput(isBucketMode, coloringObject) {
                    if (isBucketMode) {
                        detectTapGestures { tapOffset ->
                            val canvasWidth = size.width.toFloat()
                            val canvasHeight = size.height.toFloat()
                            // Find closest segment to tap
                            var closestSegment: ColoringSegment? = null
                            var minDistance = Float.MAX_VALUE

                            coloringObject.segments.forEach { segment ->
                                val segX = segment.centerXRatio * canvasWidth
                                val segY = segment.centerYRatio * canvasHeight
                                val dist = kotlin.math.hypot(tapOffset.x - segX, tapOffset.y - segY)
                                val radius = (segment.sizeRatio * canvasWidth * 0.5f).coerceAtLeast(60f)
                                if (dist <= radius && dist < minDistance) {
                                    minDistance = dist
                                    closestSegment = segment
                                }
                            }
                            closestSegment?.let { onSegmentTapped(it) }
                        }
                    } else {
                        detectDragGestures(
                            onDragStart = { startOffset ->
                                onStrokeStarted(startOffset)
                            },
                            onDrag = { change, _ ->
                                onStrokeDragged(change.position)
                            },
                            onDragEnd = {
                                onStrokeEnded()
                            },
                            onDragCancel = {
                                onStrokeEnded()
                            }
                        )
                    }
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height

                // LAYER 1: SEGMENT FILLS (Bucket fills)
                coloringObject.segments.forEach { segment ->
                    val fillColor = Color(segmentFills[segment.id] ?: 0xFFFFFFFF)
                    drawSegment(
                        segment = segment,
                        w = w,
                        h = h,
                        fillColor = fillColor,
                        isFill = true
                    )
                }

                // LAYER 2: FREEHAND BRUSH & ERASER STROKES
                val allStrokes = if (currentStroke != null) strokes + currentStroke else strokes
                allStrokes.forEach { stroke ->
                    if (stroke.points.size > 1) {
                        val path = Path().apply {
                            moveTo(stroke.points[0].x, stroke.points[0].y)
                            for (i in 1 until stroke.points.size) {
                                lineTo(stroke.points[i].x, stroke.points[i].y)
                            }
                        }
                        drawPath(
                            path = path,
                            color = if (stroke.isEraser) Color.White else Color(stroke.colorHex),
                            style = Stroke(
                                width = stroke.strokeWidth,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    } else if (stroke.points.size == 1) {
                        drawCircle(
                            color = if (stroke.isEraser) Color.White else Color(stroke.colorHex),
                            radius = stroke.strokeWidth / 2f,
                            center = Offset(stroke.points[0].x, stroke.points[0].y)
                        )
                    }
                }

                // LAYER 3: ORIGINAL OUTLINE ILLUSTRATION (Always on Top)
                coloringObject.segments.forEach { segment ->
                    drawSegment(
                        segment = segment,
                        w = w,
                        h = h,
                        fillColor = Color(0xFF1E293B),
                        isFill = false
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawSegment(
    segment: ColoringSegment,
    w: Float,
    h: Float,
    fillColor: Color,
    isFill: Boolean
) {
    val cx = segment.centerXRatio * w
    val cy = segment.centerYRatio * h
    val r = segment.sizeRatio * minOf(w, h)
    val strokeWidth = 8f
    val style = if (isFill) Fill else Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)

    when (segment.pathType) {
        SegmentPathType.CIRCLE -> {
            drawCircle(
                color = fillColor,
                radius = r * 0.5f,
                center = Offset(cx, cy),
                style = style
            )
        }
        SegmentPathType.OVAL -> {
            drawOval(
                color = fillColor,
                topLeft = Offset(cx - r * 0.6f, cy - r * 0.4f),
                size = Size(r * 1.2f, r * 0.8f),
                style = style
            )
        }
        SegmentPathType.RECTANGLE -> {
            drawRect(
                color = fillColor,
                topLeft = Offset(cx - r * 0.5f, cy - r * 0.5f),
                size = Size(r, r),
                style = style
            )
        }
        SegmentPathType.ROUNDED_RECT -> {
            drawRoundRect(
                color = fillColor,
                topLeft = Offset(cx - r * 0.5f, cy - r * 0.45f),
                size = Size(r, r * 0.9f),
                cornerRadius = CornerRadius(24f, 24f),
                style = style
            )
        }
        SegmentPathType.TRIANGLE -> {
            val path = Path().apply {
                moveTo(cx, cy - r * 0.55f)
                lineTo(cx + r * 0.55f, cy + r * 0.45f)
                lineTo(cx - r * 0.55f, cy + r * 0.45f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.APPLE_BODY, SegmentPathType.TOMATO_BODY, SegmentPathType.ORANGE_BODY -> {
            val path = Path().apply {
                moveTo(cx, cy - r * 0.35f)
                cubicTo(cx + r * 0.4f, cy - r * 0.55f, cx + r * 0.6f, cy + r * 0.2f, cx, cy + r * 0.5f)
                cubicTo(cx - r * 0.6f, cy + r * 0.2f, cx - r * 0.4f, cy - r * 0.55f, cx, cy - r * 0.35f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.APPLE_LEAF, SegmentPathType.CARROT_LEAVES -> {
            val path = Path().apply {
                moveTo(cx - r * 0.4f, cy)
                quadraticTo(cx, cy - r * 0.4f, cx + r * 0.4f, cy)
                quadraticTo(cx, cy + r * 0.4f, cx - r * 0.4f, cy)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.APPLE_STEM, SegmentPathType.BANANA_STEM -> {
            val path = Path().apply {
                moveTo(cx - 8f, cy + r * 0.4f)
                quadraticTo(cx + 12f, cy, cx + 8f, cy - r * 0.4f)
                lineTo(cx - 4f, cy - r * 0.4f)
                quadraticTo(cx, cy, cx - 16f, cy + r * 0.4f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.BANANA_BODY -> {
            val path = Path().apply {
                moveTo(cx - r * 0.45f, cy - r * 0.45f)
                cubicTo(cx + r * 0.2f, cy - r * 0.2f, cx + r * 0.4f, cy + r * 0.3f, cx - r * 0.1f, cy + r * 0.55f)
                cubicTo(cx + r * 0.25f, cy + r * 0.2f, cx + r * 0.05f, cy - r * 0.15f, cx - r * 0.45f, cy - r * 0.45f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.MANGO_BODY -> {
            val path = Path().apply {
                moveTo(cx, cy - r * 0.45f)
                cubicTo(cx + r * 0.6f, cy - r * 0.3f, cx + r * 0.5f, cy + r * 0.4f, cx - r * 0.1f, cy + r * 0.5f)
                cubicTo(cx - r * 0.6f, cy + r * 0.4f, cx - r * 0.3f, cy - r * 0.4f, cx, cy - r * 0.45f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.GRAPE_CLUSTER -> {
            for (dx in listOf(-0.25f, 0f, 0.25f, -0.15f, 0.15f, 0f)) {
                val dy = when (dx) {
                    -0.25f, 0.25f -> -0.15f
                    0f -> if (dx == 0f) -0.2f else 0.25f
                    else -> 0.05f
                }
                drawCircle(
                    color = fillColor,
                    radius = r * 0.22f,
                    center = Offset(cx + dx * r, cy + dy * r),
                    style = style
                )
            }
        }
        SegmentPathType.WATERMELON_RIND, SegmentPathType.WATERMELON_FLESH -> {
            val arcR = if (segment.pathType == SegmentPathType.WATERMELON_RIND) r * 0.55f else r * 0.45f
            val path = Path().apply {
                moveTo(cx - arcR, cy)
                lineTo(cx + arcR, cy)
                arcTo(
                    rect = androidx.compose.ui.geometry.Rect(cx - arcR, cy - arcR, cx + arcR, cy + arcR),
                    startAngleDegrees = 0f,
                    sweepAngleDegrees = 180f,
                    forceMoveTo = false
                )
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.LION_MANE, SegmentPathType.SUN_RAYS -> {
            val points = 12
            val path = Path().apply {
                for (i in 0 until points) {
                    val angle = (i * 360f / points) * (Math.PI / 180f)
                    val nextAngle = ((i + 0.5f) * 360f / points) * (Math.PI / 180f)
                    val outerR = r * 0.55f
                    val innerR = r * 0.38f
                    val ox = cx + (outerR * kotlin.math.cos(angle)).toFloat()
                    val oy = cy + (outerR * kotlin.math.sin(angle)).toFloat()
                    val ix = cx + (innerR * kotlin.math.cos(nextAngle)).toFloat()
                    val iy = cy + (innerR * kotlin.math.sin(nextAngle)).toFloat()
                    if (i == 0) moveTo(ox, oy) else lineTo(ox, oy)
                    lineTo(ix, iy)
                }
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.LION_FACE, SegmentPathType.SUN_CORE, SegmentPathType.FLOWER_CENTER -> {
            drawCircle(
                color = fillColor,
                radius = r * 0.38f,
                center = Offset(cx, cy),
                style = style
            )
        }
        SegmentPathType.ELEPHANT_BODY, SegmentPathType.ELEPHANT_EAR -> {
            drawOval(
                color = fillColor,
                topLeft = Offset(cx - r * 0.5f, cy - r * 0.4f),
                size = Size(r, r * 0.8f),
                style = style
            )
        }
        SegmentPathType.CAT_FACE, SegmentPathType.DOG_FACE, SegmentPathType.RABBIT_FACE, SegmentPathType.TEDDY_HEAD -> {
            drawCircle(
                color = fillColor,
                radius = r * 0.45f,
                center = Offset(cx, cy),
                style = style
            )
        }
        SegmentPathType.CAT_EAR_LEFT, SegmentPathType.CAT_EAR_RIGHT, SegmentPathType.DOG_EAR_LEFT, SegmentPathType.DOG_EAR_RIGHT -> {
            val path = Path().apply {
                moveTo(cx - r * 0.35f, cy + r * 0.3f)
                lineTo(cx, cy - r * 0.45f)
                lineTo(cx + r * 0.35f, cy + r * 0.3f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.RABBIT_EARS, SegmentPathType.TEDDY_EARS -> {
            drawOval(color = fillColor, topLeft = Offset(cx - r * 0.35f, cy - r * 0.4f), size = Size(r * 0.28f, r * 0.7f), style = style)
            drawOval(color = fillColor, topLeft = Offset(cx + r * 0.07f, cy - r * 0.4f), size = Size(r * 0.28f, r * 0.7f), style = style)
        }
        SegmentPathType.BUTTERFLY_LEFT_WING, SegmentPathType.BUTTERFLY_RIGHT_WING -> {
            drawOval(color = fillColor, topLeft = Offset(cx - r * 0.4f, cy - r * 0.4f), size = Size(r * 0.8f, r * 0.8f), style = style)
        }
        SegmentPathType.BUTTERFLY_BODY, SegmentPathType.FLOWER_STEM, SegmentPathType.TREE_TRUNK -> {
            drawRoundRect(color = fillColor, topLeft = Offset(cx - r * 0.15f, cy - r * 0.45f), size = Size(r * 0.3f, r * 0.9f), cornerRadius = CornerRadius(16f, 16f), style = style)
        }
        SegmentPathType.CARROT_ROOT, SegmentPathType.BRINJAL_BODY -> {
            val path = Path().apply {
                moveTo(cx - r * 0.35f, cy - r * 0.35f)
                lineTo(cx + r * 0.35f, cy - r * 0.35f)
                lineTo(cx, cy + r * 0.5f)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        SegmentPathType.CAR_BODY, SegmentPathType.BUS_BODY -> {
            drawRoundRect(color = fillColor, topLeft = Offset(cx - r * 0.5f, cy - r * 0.3f), size = Size(r, r * 0.6f), cornerRadius = CornerRadius(20f, 20f), style = style)
        }
        SegmentPathType.CAR_WINDOW, SegmentPathType.BUS_WINDOWS -> {
            drawRoundRect(color = fillColor, topLeft = Offset(cx - r * 0.4f, cy - r * 0.25f), size = Size(r * 0.8f, r * 0.3f), cornerRadius = CornerRadius(10f, 10f), style = style)
        }
        SegmentPathType.CAR_WHEEL_FRONT, SegmentPathType.CAR_WHEEL_REAR, SegmentPathType.BUS_WHEELS -> {
            drawCircle(color = fillColor, radius = r * 0.4f, center = Offset(cx, cy), style = style)
        }
        SegmentPathType.AIRPLANE_BODY, SegmentPathType.AIRPLANE_WINGS -> {
            drawOval(color = fillColor, topLeft = Offset(cx - r * 0.5f, cy - r * 0.25f), size = Size(r, r * 0.5f), style = style)
        }
        SegmentPathType.FLOWER_PETALS, SegmentPathType.TREE_FOLIAGE -> {
            for (ang in 0 until 6) {
                val rad = (ang * 60f) * (Math.PI / 180f)
                val px = cx + (r * 0.26f * kotlin.math.cos(rad)).toFloat()
                val py = cy + (r * 0.26f * kotlin.math.sin(rad)).toFloat()
                drawCircle(color = fillColor, radius = r * 0.24f, center = Offset(px, py), style = style)
            }
        }
        SegmentPathType.KITE_BODY -> {
            val path = Path().apply {
                moveTo(cx, cy - r * 0.5f)
                lineTo(cx + r * 0.45f, cy)
                lineTo(cx, cy + r * 0.5f)
                lineTo(cx - r * 0.45f, cy)
                close()
            }
            drawPath(path = path, color = fillColor, style = style)
        }
        else -> {
            drawOval(
                color = fillColor,
                topLeft = Offset(cx - r * 0.4f, cy - r * 0.4f),
                size = Size(r * 0.8f, r * 0.8f),
                style = style
            )
        }
    }
}
