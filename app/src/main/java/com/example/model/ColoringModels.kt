package com.example.model

import androidx.compose.ui.graphics.Color

enum class ColoringCategory(val title: String, val emoji: String) {
    FRUITS("Fruits", "🍎"),
    ANIMALS("Animals", "🦁"),
    BIRDS("Birds", "🦜"),
    VEGETABLES("Vegetables", "🥕"),
    TOYS("Toys", "🧸"),
    VEHICLES("Vehicles", "🚗"),
    NATURE("Nature & Flowers", "🌸"),
    SHAPES("Shapes", "🔺")
}

data class ColoringSegment(
    val id: String,
    val name: String,
    val pathType: SegmentPathType,
    val centerXRatio: Float,
    val centerYRatio: Float,
    val sizeRatio: Float = 0.5f,
    val defaultColorHex: Long = 0xFFFFFFFF
)

enum class SegmentPathType {
    // Shapes
    CIRCLE,
    OVAL,
    RECTANGLE,
    ROUNDED_RECT,
    TRIANGLE,
    STAR,
    // Custom organ/segment paths
    APPLE_BODY,
    APPLE_LEAF,
    APPLE_STEM,
    BANANA_BODY,
    BANANA_STEM,
    MANGO_BODY,
    ORANGE_BODY,
    ORANGE_SLICE,
    GRAPE_CLUSTER,
    WATERMELON_RIND,
    WATERMELON_FLESH,
    LION_MANE,
    LION_FACE,
    ELEPHANT_BODY,
    ELEPHANT_EAR,
    CAT_FACE,
    CAT_EAR_LEFT,
    CAT_EAR_RIGHT,
    DOG_FACE,
    DOG_EAR_LEFT,
    DOG_EAR_RIGHT,
    RABBIT_FACE,
    RABBIT_EARS,
    BUTTERFLY_LEFT_WING,
    BUTTERFLY_RIGHT_WING,
    BUTTERFLY_BODY,
    PARROT_BODY,
    PARROT_BEAK,
    PARROT_WING,
    PEACOCK_FAN,
    PEACOCK_BODY,
    DUCK_BODY,
    DUCK_BEAK,
    CARROT_ROOT,
    CARROT_LEAVES,
    TOMATO_BODY,
    TOMATO_CAP,
    BRINJAL_BODY,
    BRINJAL_CAP,
    BALL_SEGMENT_1,
    BALL_SEGMENT_2,
    BALL_SEGMENT_3,
    TEDDY_HEAD,
    TEDDY_BODY,
    TEDDY_EARS,
    KITE_BODY,
    KITE_TAIL,
    CAR_BODY,
    CAR_WHEEL_FRONT,
    CAR_WHEEL_REAR,
    CAR_WINDOW,
    BUS_BODY,
    BUS_WINDOWS,
    BUS_WHEELS,
    AIRPLANE_BODY,
    AIRPLANE_WINGS,
    FLOWER_PETALS,
    FLOWER_CENTER,
    FLOWER_STEM,
    TREE_FOLIAGE,
    TREE_TRUNK,
    SUN_CORE,
    SUN_RAYS
}

data class ColoringObject(
    val id: String,
    val name: String,
    val category: ColoringCategory,
    val thumbnailEmoji: String,
    val suggestedColorName: String,
    val suggestedColor: Color,
    val hint: String,
    val segments: List<ColoringSegment>
)

data class DrawPoint(
    val x: Float,
    val y: Float
)

data class DrawStroke(
    val points: List<DrawPoint>,
    val colorHex: Long,
    val strokeWidth: Float,
    val isEraser: Boolean = false
)

sealed class ColoringAction {
    data class StrokeAction(val stroke: DrawStroke) : ColoringAction()
    data class BucketFillAction(val segmentId: String, val previousColorHex: Long, val newColorHex: Long) : ColoringAction()
}

data class SavedArtwork(
    val id: String,
    val objectId: String,
    val objectName: String,
    val categoryName: String,
    val dateFormatted: String,
    val segmentFills: Map<String, Long>,
    val strokeCount: Int
)
