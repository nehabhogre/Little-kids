package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.model.ColoringCategory
import com.example.model.ColoringObject
import com.example.model.ColoringSegment
import com.example.model.SegmentPathType

object ColoringData {

    // 20 Beautiful Colors Required by Prompt
    val paletteColors = listOf(
        Pair("Red", Color(0xFFFF1744)),
        Pair("Green", Color(0xFF2E7D32)),
        Pair("Blue", Color(0xFF1565C0)),
        Pair("Yellow", Color(0xFFFFEB3B)),
        Pair("Orange", Color(0xFFFF6D00)),
        Pair("Pink", Color(0xFFF06292)),
        Pair("Purple", Color(0xFF7C4DFF)),
        Pair("Brown", Color(0xFF795548)),
        Pair("Black", Color(0xFF212121)),
        Pair("White", Color(0xFFFFFFFF)),
        Pair("Sky Blue", Color(0xFF29B6F6)),
        Pair("Dark Green", Color(0xFF1B5E20)),
        Pair("Light Green", Color(0xFF76FF03)),
        Pair("Violet", Color(0xFF651FFF)),
        Pair("Grey", Color(0xFF9E9E9E)),
        Pair("Peach", Color(0xFFFFAB91)),
        Pair("Magenta", Color(0xFFE040FB)),
        Pair("Cyan", Color(0xFF00E5FF)),
        Pair("Gold", Color(0xFFFFD700)),
        Pair("Light Pink", Color(0xFFFF80AB))
    )

    // Complete 30 Coloring Objects Across 8 Categories
    val objects: List<ColoringObject> = listOf(
        // 1. FRUITS (6)
        ColoringObject(
            id = "fruit_apple",
            name = "Apple",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🍎",
            suggestedColorName = "Red",
            suggestedColor = Color(0xFFFF1744),
            hint = "Apples are delicious and red! Leaves are green.",
            segments = listOf(
                ColoringSegment("apple_stem", "Stem", SegmentPathType.APPLE_STEM, 0.5f, 0.22f, 0.12f),
                ColoringSegment("apple_leaf", "Leaf", SegmentPathType.APPLE_LEAF, 0.62f, 0.24f, 0.16f),
                ColoringSegment("apple_body", "Apple Body", SegmentPathType.APPLE_BODY, 0.5f, 0.58f, 0.58f)
            )
        ),
        ColoringObject(
            id = "fruit_banana",
            name = "Banana",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🍌",
            suggestedColorName = "Yellow",
            suggestedColor = Color(0xFFFFEB3B),
            hint = "Bananas are sweet and bright yellow!",
            segments = listOf(
                ColoringSegment("banana_stem", "Stem", SegmentPathType.BANANA_STEM, 0.35f, 0.28f, 0.12f),
                ColoringSegment("banana_body", "Banana Peel", SegmentPathType.BANANA_BODY, 0.52f, 0.52f, 0.6f)
            )
        ),
        ColoringObject(
            id = "fruit_mango",
            name = "Mango",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🥭",
            suggestedColorName = "Gold / Yellow",
            suggestedColor = Color(0xFFFFD700),
            hint = "Mango is the King of Fruits! Color it golden yellow.",
            segments = listOf(
                ColoringSegment("mango_stem", "Stem", SegmentPathType.APPLE_STEM, 0.5f, 0.22f, 0.12f),
                ColoringSegment("mango_leaf", "Leaf", SegmentPathType.APPLE_LEAF, 0.62f, 0.22f, 0.18f),
                ColoringSegment("mango_body", "Mango Fruit", SegmentPathType.MANGO_BODY, 0.5f, 0.56f, 0.58f)
            )
        ),
        ColoringObject(
            id = "fruit_orange",
            name = "Orange",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🍊",
            suggestedColorName = "Orange",
            suggestedColor = Color(0xFFFF6D00),
            hint = "Oranges are juicy and full of Vitamin C!",
            segments = listOf(
                ColoringSegment("orange_leaf", "Leaf", SegmentPathType.APPLE_LEAF, 0.58f, 0.24f, 0.16f),
                ColoringSegment("orange_body", "Orange Body", SegmentPathType.ORANGE_BODY, 0.5f, 0.56f, 0.56f)
            )
        ),
        ColoringObject(
            id = "fruit_grapes",
            name = "Grapes",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🍇",
            suggestedColorName = "Purple or Green",
            suggestedColor = Color(0xFF7C4DFF),
            hint = "Grapes grow in bunches! Color them purple or green.",
            segments = listOf(
                ColoringSegment("grape_stem", "Vine Stem", SegmentPathType.APPLE_STEM, 0.5f, 0.24f, 0.14f),
                ColoringSegment("grape_leaf", "Vine Leaf", SegmentPathType.APPLE_LEAF, 0.64f, 0.26f, 0.18f),
                ColoringSegment("grape_cluster", "Grape Cluster", SegmentPathType.GRAPE_CLUSTER, 0.5f, 0.58f, 0.56f)
            )
        ),
        ColoringObject(
            id = "fruit_watermelon",
            name = "Watermelon",
            category = ColoringCategory.FRUITS,
            thumbnailEmoji = "🍉",
            suggestedColorName = "Red & Green",
            suggestedColor = Color(0xFFFF1744),
            hint = "Green on the outside rind, sweet red on the inside!",
            segments = listOf(
                ColoringSegment("wm_rind", "Green Rind", SegmentPathType.WATERMELON_RIND, 0.5f, 0.62f, 0.62f),
                ColoringSegment("wm_flesh", "Red Juicy Flesh", SegmentPathType.WATERMELON_FLESH, 0.5f, 0.52f, 0.5f)
            )
        ),

        // 2. ANIMALS (6)
        ColoringObject(
            id = "animal_lion",
            name = "Lion",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🦁",
            suggestedColorName = "Gold / Brown",
            suggestedColor = Color(0xFFFFD700),
            hint = "The King of the Jungle has a majestic golden-brown mane!",
            segments = listOf(
                ColoringSegment("lion_mane", "Fluffy Mane", SegmentPathType.LION_MANE, 0.5f, 0.5f, 0.66f),
                ColoringSegment("lion_face", "Lion Face", SegmentPathType.LION_FACE, 0.5f, 0.5f, 0.42f)
            )
        ),
        ColoringObject(
            id = "animal_elephant",
            name = "Elephant",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🐘",
            suggestedColorName = "Grey",
            suggestedColor = Color(0xFF9E9E9E),
            hint = "Elephants are gentle giants with big flapping ears!",
            segments = listOf(
                ColoringSegment("ele_body", "Elephant Body", SegmentPathType.ELEPHANT_BODY, 0.52f, 0.54f, 0.58f),
                ColoringSegment("ele_ear", "Big Ear", SegmentPathType.ELEPHANT_EAR, 0.36f, 0.44f, 0.28f)
            )
        ),
        ColoringObject(
            id = "animal_cat",
            name = "Cat",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🐱",
            suggestedColorName = "Orange / Peach",
            suggestedColor = Color(0xFFFFAB91),
            hint = "Cats say Meow! Color its pointy ears and cute face.",
            segments = listOf(
                ColoringSegment("cat_ear_l", "Left Ear", SegmentPathType.CAT_EAR_LEFT, 0.35f, 0.32f, 0.18f),
                ColoringSegment("cat_ear_r", "Right Ear", SegmentPathType.CAT_EAR_RIGHT, 0.65f, 0.32f, 0.18f),
                ColoringSegment("cat_face", "Cat Face", SegmentPathType.CAT_FACE, 0.5f, 0.56f, 0.48f)
            )
        ),
        ColoringObject(
            id = "animal_dog",
            name = "Dog",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🐶",
            suggestedColorName = "Brown",
            suggestedColor = Color(0xFF795548),
            hint = "Man's best friend with floppy wagging ears!",
            segments = listOf(
                ColoringSegment("dog_ear_l", "Left Ear", SegmentPathType.DOG_EAR_LEFT, 0.32f, 0.42f, 0.22f),
                ColoringSegment("dog_ear_r", "Right Ear", SegmentPathType.DOG_EAR_RIGHT, 0.68f, 0.42f, 0.22f),
                ColoringSegment("dog_face", "Dog Face", SegmentPathType.DOG_FACE, 0.5f, 0.54f, 0.46f)
            )
        ),
        ColoringObject(
            id = "animal_rabbit",
            name = "Rabbit",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🐰",
            suggestedColorName = "White / Pink",
            suggestedColor = Color(0xFFFF80AB),
            hint = "Rabbits love to hop and have tall furry ears!",
            segments = listOf(
                ColoringSegment("rabbit_ears", "Long Ears", SegmentPathType.RABBIT_EARS, 0.5f, 0.3f, 0.36f),
                ColoringSegment("rabbit_face", "Bunny Face", SegmentPathType.RABBIT_FACE, 0.5f, 0.6f, 0.46f)
            )
        ),
        ColoringObject(
            id = "animal_butterfly",
            name = "Butterfly",
            category = ColoringCategory.ANIMALS,
            thumbnailEmoji = "🦋",
            suggestedColorName = "Cyan & Magenta",
            suggestedColor = Color(0xFF00E5FF),
            hint = "Butterflies have beautiful rainbow wings!",
            segments = listOf(
                ColoringSegment("bf_wing_l", "Left Wing", SegmentPathType.BUTTERFLY_LEFT_WING, 0.32f, 0.5f, 0.38f),
                ColoringSegment("bf_wing_r", "Right Wing", SegmentPathType.BUTTERFLY_RIGHT_WING, 0.68f, 0.5f, 0.38f),
                ColoringSegment("bf_body", "Body & Antennae", SegmentPathType.BUTTERFLY_BODY, 0.5f, 0.5f, 0.16f)
            )
        ),

        // 3. BIRDS (3)
        ColoringObject(
            id = "bird_parrot",
            name = "Parrot",
            category = ColoringCategory.BIRDS,
            thumbnailEmoji = "🦜",
            suggestedColorName = "Green & Red",
            suggestedColor = Color(0xFF2E7D32),
            hint = "Parrots have vibrant green feathers and bright red beaks!",
            segments = listOf(
                ColoringSegment("parrot_beak", "Curved Beak", SegmentPathType.PARROT_BEAK, 0.64f, 0.38f, 0.16f),
                ColoringSegment("parrot_wing", "Feather Wing", SegmentPathType.PARROT_WING, 0.44f, 0.58f, 0.32f),
                ColoringSegment("parrot_body", "Parrot Body", SegmentPathType.PARROT_BODY, 0.48f, 0.52f, 0.54f)
            )
        ),
        ColoringObject(
            id = "bird_peacock",
            name = "Peacock",
            category = ColoringCategory.BIRDS,
            thumbnailEmoji = "🦚",
            suggestedColorName = "Blue & Cyan",
            suggestedColor = Color(0xFF1565C0),
            hint = "India's National Bird with spectacular fan feathers!",
            segments = listOf(
                ColoringSegment("peacock_fan", "Feather Fan", SegmentPathType.PEACOCK_FAN, 0.5f, 0.42f, 0.62f),
                ColoringSegment("peacock_body", "Slender Body", SegmentPathType.PEACOCK_BODY, 0.5f, 0.62f, 0.34f)
            )
        ),
        ColoringObject(
            id = "bird_duck",
            name = "Duck",
            category = ColoringCategory.BIRDS,
            thumbnailEmoji = "🦆",
            suggestedColorName = "Yellow & Orange",
            suggestedColor = Color(0xFFFFEB3B),
            hint = "Ducks paddle happily in the pond saying Quack Quack!",
            segments = listOf(
                ColoringSegment("duck_beak", "Flat Beak", SegmentPathType.DUCK_BEAK, 0.66f, 0.42f, 0.16f),
                ColoringSegment("duck_body", "Duck Body", SegmentPathType.DUCK_BODY, 0.48f, 0.56f, 0.54f)
            )
        ),

        // 4. VEGETABLES (3)
        ColoringObject(
            id = "veg_carrot",
            name = "Carrot",
            category = ColoringCategory.VEGETABLES,
            thumbnailEmoji = "🥕",
            suggestedColorName = "Orange & Green",
            suggestedColor = Color(0xFFFF6D00),
            hint = "Carrots are crunchy orange vegetables loved by rabbits!",
            segments = listOf(
                ColoringSegment("carrot_leaves", "Leafy Top", SegmentPathType.CARROT_LEAVES, 0.5f, 0.26f, 0.24f),
                ColoringSegment("carrot_root", "Carrot Root", SegmentPathType.CARROT_ROOT, 0.5f, 0.62f, 0.54f)
            )
        ),
        ColoringObject(
            id = "veg_tomato",
            name = "Tomato",
            category = ColoringCategory.VEGETABLES,
            thumbnailEmoji = "🍅",
            suggestedColorName = "Red & Green",
            suggestedColor = Color(0xFFFF1744),
            hint = "Tomatoes are bright red and juicy!",
            segments = listOf(
                ColoringSegment("tomato_cap", "Green Stem Cap", SegmentPathType.TOMATO_CAP, 0.5f, 0.28f, 0.2f),
                ColoringSegment("tomato_body", "Tomato Body", SegmentPathType.TOMATO_BODY, 0.5f, 0.58f, 0.54f)
            )
        ),
        ColoringObject(
            id = "veg_brinjal",
            name = "Brinjal",
            category = ColoringCategory.VEGETABLES,
            thumbnailEmoji = "🍆",
            suggestedColorName = "Purple / Violet",
            suggestedColor = Color(0xFF651FFF),
            hint = "Brinjal (Eggplant) has a royal purple coat and crown!",
            segments = listOf(
                ColoringSegment("brinjal_cap", "Green Crown", SegmentPathType.BRINJAL_CAP, 0.5f, 0.26f, 0.2f),
                ColoringSegment("brinjal_body", "Purple Body", SegmentPathType.BRINJAL_BODY, 0.5f, 0.6f, 0.56f)
            )
        ),

        // 5. TOYS (3)
        ColoringObject(
            id = "toy_ball",
            name = "Ball",
            category = ColoringCategory.TOYS,
            thumbnailEmoji = "⚽",
            suggestedColorName = "Rainbow Stripes",
            suggestedColor = Color(0xFF29B6F6),
            hint = "Color each section of the ball with your favorite colors!",
            segments = listOf(
                ColoringSegment("ball_sec_1", "Section 1", SegmentPathType.BALL_SEGMENT_1, 0.38f, 0.5f, 0.5f),
                ColoringSegment("ball_sec_2", "Section 2", SegmentPathType.BALL_SEGMENT_2, 0.5f, 0.5f, 0.5f),
                ColoringSegment("ball_sec_3", "Section 3", SegmentPathType.BALL_SEGMENT_3, 0.62f, 0.5f, 0.5f)
            )
        ),
        ColoringObject(
            id = "toy_teddy",
            name = "Teddy Bear",
            category = ColoringCategory.TOYS,
            thumbnailEmoji = "🧸",
            suggestedColorName = "Brown / Peach",
            suggestedColor = Color(0xFF795548),
            hint = "Cuddly soft teddy bear with round cozy ears!",
            segments = listOf(
                ColoringSegment("teddy_ears", "Ears", SegmentPathType.TEDDY_EARS, 0.5f, 0.32f, 0.36f),
                ColoringSegment("teddy_head", "Head & Face", SegmentPathType.TEDDY_HEAD, 0.5f, 0.44f, 0.38f),
                ColoringSegment("teddy_body", "Plush Body", SegmentPathType.TEDDY_BODY, 0.5f, 0.68f, 0.46f)
            )
        ),
        ColoringObject(
            id = "toy_kite",
            name = "Kite",
            category = ColoringCategory.TOYS,
            thumbnailEmoji = "🪁",
            suggestedColorName = "Yellow & Magenta",
            suggestedColor = Color(0xFFFFEB3B),
            hint = "Kites soar high in the sunny sky!",
            segments = listOf(
                ColoringSegment("kite_body", "Diamond Body", SegmentPathType.KITE_BODY, 0.5f, 0.45f, 0.52f),
                ColoringSegment("kite_tail", "Ribbon Tail", SegmentPathType.KITE_TAIL, 0.5f, 0.76f, 0.28f)
            )
        ),

        // 6. VEHICLES (3)
        ColoringObject(
            id = "veh_car",
            name = "Car",
            category = ColoringCategory.VEHICLES,
            thumbnailEmoji = "🚗",
            suggestedColorName = "Red / Blue",
            suggestedColor = Color(0xFFFF1744),
            hint = "Beep beep! Color the car body and dark round wheels.",
            segments = listOf(
                ColoringSegment("car_body", "Car Body", SegmentPathType.CAR_BODY, 0.5f, 0.5f, 0.64f),
                ColoringSegment("car_window", "Windows", SegmentPathType.CAR_WINDOW, 0.5f, 0.42f, 0.36f),
                ColoringSegment("car_w1", "Front Wheel", SegmentPathType.CAR_WHEEL_FRONT, 0.34f, 0.64f, 0.16f),
                ColoringSegment("car_w2", "Rear Wheel", SegmentPathType.CAR_WHEEL_REAR, 0.66f, 0.64f, 0.16f)
            )
        ),
        ColoringObject(
            id = "veh_bus",
            name = "Bus",
            category = ColoringCategory.VEHICLES,
            thumbnailEmoji = "🚌",
            suggestedColorName = "Yellow (School Bus)",
            suggestedColor = Color(0xFFFFD700),
            hint = "The wheels on the bus go round and round!",
            segments = listOf(
                ColoringSegment("bus_body", "Bus Body", SegmentPathType.BUS_BODY, 0.5f, 0.5f, 0.64f),
                ColoringSegment("bus_windows", "Windows", SegmentPathType.BUS_WINDOWS, 0.5f, 0.42f, 0.48f),
                ColoringSegment("bus_wheels", "Wheels", SegmentPathType.BUS_WHEELS, 0.5f, 0.66f, 0.54f)
            )
        ),
        ColoringObject(
            id = "veh_airplane",
            name = "Airplane",
            category = ColoringCategory.VEHICLES,
            thumbnailEmoji = "✈️",
            suggestedColorName = "Sky Blue & White",
            suggestedColor = Color(0xFF29B6F6),
            hint = "Airplanes zoom above the fluffy white clouds!",
            segments = listOf(
                ColoringSegment("plane_wings", "Wings", SegmentPathType.AIRPLANE_WINGS, 0.5f, 0.52f, 0.58f),
                ColoringSegment("plane_body", "Fuselage Body", SegmentPathType.AIRPLANE_BODY, 0.5f, 0.5f, 0.64f)
            )
        ),

        // 7. NATURE & FLOWERS (3)
        ColoringObject(
            id = "nat_flower",
            name = "Flower",
            category = ColoringCategory.NATURE,
            thumbnailEmoji = "🌸",
            suggestedColorName = "Pink & Yellow",
            suggestedColor = Color(0xFFF06292),
            hint = "Flowers bloom in pretty garden colors with a sunny center!",
            segments = listOf(
                ColoringSegment("flower_stem", "Stem & Leaf", SegmentPathType.FLOWER_STEM, 0.5f, 0.72f, 0.34f),
                ColoringSegment("flower_petals", "Petals", SegmentPathType.FLOWER_PETALS, 0.5f, 0.44f, 0.52f),
                ColoringSegment("flower_center", "Flower Center", SegmentPathType.FLOWER_CENTER, 0.5f, 0.44f, 0.22f)
            )
        ),
        ColoringObject(
            id = "nat_tree",
            name = "Tree",
            category = ColoringCategory.NATURE,
            thumbnailEmoji = "🌳",
            suggestedColorName = "Green & Brown",
            suggestedColor = Color(0xFF2E7D32),
            hint = "Trees give us cool shade and clean fresh air!",
            segments = listOf(
                ColoringSegment("tree_trunk", "Wood Trunk", SegmentPathType.TREE_TRUNK, 0.5f, 0.72f, 0.32f),
                ColoringSegment("tree_foliage", "Green Foliage", SegmentPathType.TREE_FOLIAGE, 0.5f, 0.42f, 0.54f)
            )
        ),
        ColoringObject(
            id = "nat_sun",
            name = "Sun",
            category = ColoringCategory.NATURE,
            thumbnailEmoji = "☀️",
            suggestedColorName = "Yellow & Gold",
            suggestedColor = Color(0xFFFFEB3B),
            hint = "The bright smiling Sun warms our earth every morning!",
            segments = listOf(
                ColoringSegment("sun_rays", "Sun Rays", SegmentPathType.SUN_RAYS, 0.5f, 0.5f, 0.68f),
                ColoringSegment("sun_core", "Sun Center", SegmentPathType.SUN_CORE, 0.5f, 0.5f, 0.42f)
            )
        ),

        // 8. SHAPES (3)
        ColoringObject(
            id = "shp_circle",
            name = "Circle",
            category = ColoringCategory.SHAPES,
            thumbnailEmoji = "⭕",
            suggestedColorName = "Red / Blue",
            suggestedColor = Color(0xFFFF1744),
            hint = "Circles are round with zero corners!",
            segments = listOf(
                ColoringSegment("circle_ring", "Outer Ring", SegmentPathType.ROUNDED_RECT, 0.5f, 0.5f, 0.62f),
                ColoringSegment("circle_core", "Inner Circle", SegmentPathType.CIRCLE, 0.5f, 0.5f, 0.48f)
            )
        ),
        ColoringObject(
            id = "shp_square",
            name = "Square",
            category = ColoringCategory.SHAPES,
            thumbnailEmoji = "🟩",
            suggestedColorName = "Green / Gold",
            suggestedColor = Color(0xFF2E7D32),
            hint = "Squares have 4 equal sides and 4 equal corners!",
            segments = listOf(
                ColoringSegment("square_outer", "Outer Square", SegmentPathType.RECTANGLE, 0.5f, 0.5f, 0.58f),
                ColoringSegment("square_inner", "Inner Square", SegmentPathType.ROUNDED_RECT, 0.5f, 0.5f, 0.42f)
            )
        ),
        ColoringObject(
            id = "shp_triangle",
            name = "Triangle",
            category = ColoringCategory.SHAPES,
            thumbnailEmoji = "🔺",
            suggestedColorName = "Yellow / Orange",
            suggestedColor = Color(0xFFFFD700),
            hint = "Triangles have 3 straight sides and 3 sharp corners!",
            segments = listOf(
                ColoringSegment("tri_body", "Triangle Shape", SegmentPathType.TRIANGLE, 0.5f, 0.52f, 0.58f)
            )
        )
    )
}
