package com.example.data

import com.example.model.GkCategory
import com.example.model.GkQuestion

object GkData {
    val questions: List<GkQuestion> = listOf(
        // CATEGORY 1: HUMAN BODY (1-15)
        GkQuestion(1, GkCategory.HUMAN_BODY, "Which body part helps us see?", "Eyes", listOf("Eyes", "Ears", "Nose", "Hands"), "आँखों की मदद से हम दुनिया की सुंदर चीजें देखते हैं।", "Eyes (आँखें)", "👀"),
        GkQuestion(2, GkCategory.HUMAN_BODY, "Which body part helps us hear?", "Ears", listOf("Ears", "Eyes", "Tongue", "Feet"), "कानों की मदद से हम आवाजें और संगीत सुनते हैं।", "Ears (कान)", "👂"),
        GkQuestion(3, GkCategory.HUMAN_BODY, "Which body part helps us smell?", "Nose", listOf("Nose", "Teeth", "Skin", "Hair"), "नाक से हम फूलों और खाने की अच्छी खुशबू सूँघते हैं।", "Nose (नाक)", "👃"),
        GkQuestion(4, GkCategory.HUMAN_BODY, "Which body part helps us taste?", "Tongue", listOf("Tongue", "Lips", "Cheeks", "Nose"), "जीभ से हम मीठे, खट्टे और नमकीन खाने का स्वाद पहचानते हैं।", "Tongue (जीभ)", "👅"),
        GkQuestion(5, GkCategory.HUMAN_BODY, "Which body part helps us walk?", "Legs", listOf("Legs", "Arms", "Ears", "Shoulders"), "पैरों की मदद से हम चलते, दौड़ते और कूदते हैं।", "Legs (पैर)", "🦵"),
        GkQuestion(6, GkCategory.HUMAN_BODY, "Which body part helps us hold things?", "Hands", listOf("Hands", "Feet", "Knees", "Head"), "हाथों और उंगलियों से हम खिलौने और पेंसिल पकड़ते हैं।", "Hands (हाथ)", "✋"),
        GkQuestion(7, GkCategory.HUMAN_BODY, "How many eyes do we have?", "Two", listOf("Two", "One", "Three", "Four"), "हमारे पास देखने के लिए दो प्यारी आँखें होती हैं।", "Two Eyes (दो आँखें)", "👀"),
        GkQuestion(8, GkCategory.HUMAN_BODY, "How many ears do we have?", "Two", listOf("Two", "One", "Three", "Four"), "हमारे पास सुनने के लिए दो कान होते हैं।", "Two Ears (दो कान)", "👂"),
        GkQuestion(9, GkCategory.HUMAN_BODY, "Which body part helps us chew food?", "Teeth", listOf("Teeth", "Tongue", "Lips", "Nose"), "दांतों से हम भोजन को अच्छी तरह चबाकर खाते हैं।", "Teeth (दांत)", "🦷"),
        GkQuestion(10, GkCategory.HUMAN_BODY, "Which body part pumps blood?", "Heart", listOf("Heart", "Lungs", "Stomach", "Liver"), "दिल (हार्ट) हमारे पूरे शरीर में रक्त पहुंचाता है—धक-धक!", "Heart (हृदय)", "❤️"),
        GkQuestion(11, GkCategory.HUMAN_BODY, "Which body part protects our brain?", "Skull", listOf("Skull", "Ribs", "Skin", "Hair"), "खोपड़ी की मजबूत हड्डी हमारे दिमाग को सुरक्षित रखती है।", "Skull (खोपड़ी)", "💀"),
        GkQuestion(12, GkCategory.HUMAN_BODY, "Which body part helps us think?", "Brain", listOf("Brain", "Heart", "Stomach", "Lungs"), "दिमाग हमें सोचने, याद रखने और सीखने में मदद करता है।", "Brain (मस्तिष्क)", "🧠"),
        GkQuestion(13, GkCategory.HUMAN_BODY, "What covers and protects our whole body?", "Skin", listOf("Skin", "Hair", "Nails", "Bones"), "त्वचा (स्किन) हमारे पूरे शरीर को ढककर सुरक्षित रखती है।", "Skin (त्वचा)", "🖐️"),
        GkQuestion(14, GkCategory.HUMAN_BODY, "Which body part helps us speak and smile?", "Mouth", listOf("Mouth", "Nose", "Ears", "Eyebrows"), "मुंह और होठों से हम बातें करते हैं और मुस्कुराते हैं।", "Mouth (मुंह)", "👄"),
        GkQuestion(15, GkCategory.HUMAN_BODY, "Which body part helps us bend our arm?", "Elbow", listOf("Elbow", "Knee", "Ankle", "Wrist"), "कोहनी (एल्बो) की मदद से हम अपने हाथ को मोड़ सकते हैं।", "Elbow (कोहनी)", "💪"),

        // CATEGORY 2: FRUITS (16-25)
        GkQuestion(16, GkCategory.FRUITS, "Which fruit is red or green and crunchy?", "Apple", listOf("Apple", "Banana", "Orange", "Papaya"), "सेब लाल या हरा होता है और हमें सेहतमंद रखता है।", "Apple (सेब)", "🍎"),
        GkQuestion(17, GkCategory.FRUITS, "Which fruit is called the King of Fruits?", "Mango", listOf("Mango", "Apple", "Guava", "Pineapple"), "आम को फलों का राजा कहा जाता है, यह बेहद मीठा होता है।", "Mango (आम)", "🥭"),
        GkQuestion(18, GkCategory.FRUITS, "Which fruit is yellow, sweet and long?", "Banana", listOf("Banana", "Lemon", "Grapes", "Kiwi"), "केला छीलकर खाया जाता है और यह हमें तुरंत ताकत देता है।", "Banana (केला)", "🍌"),
        GkQuestion(19, GkCategory.FRUITS, "Which fruit is juicy and known for Vitamin C?", "Orange", listOf("Orange", "Apple", "Coconut", "Date"), "संतरा खट्टा-मीठा होता है और रोग प्रतिरोधक क्षमता बढ़ाता है।", "Orange (संतरा)", "🍊"),
        GkQuestion(20, GkCategory.FRUITS, "Which red fruit has small seeds on its outside?", "Strawberry", listOf("Strawberry", "Cherry", "Plum", "Peach"), "स्ट्रॉबेरी के छोटे बीज उसकी सतह पर बाहर होते हैं।", "Strawberry (स्ट्रॉबेरी)", "🍓"),
        GkQuestion(21, GkCategory.FRUITS, "Which fruit grows in bunches on vines?", "Grapes", listOf("Grapes", "Watermelon", "Mango", "Papaya"), "अंगूर बेलों पर गुच्छों में उगते हैं और रसीले होते हैं।", "Grapes (अंगूर)", "🍇"),
        GkQuestion(22, GkCategory.FRUITS, "Which fruit is green outside and red inside?", "Watermelon", listOf("Watermelon", "Coconut", "Guava", "Pomegranate"), "तरबूज बाहर से हरा और अंदर से मीठा लाल होता है।", "Watermelon (तरबूज)", "🍉"),
        GkQuestion(23, GkCategory.FRUITS, "Which fruit has a hard shell and sweet water inside?", "Coconut", listOf("Coconut", "Pineapple", "Apple", "Orange"), "नारियल का बाहरी खोल कड़ा होता है और अंदर मीठा पानी होता है।", "Coconut (नारियल)", "🥥"),
        GkQuestion(24, GkCategory.FRUITS, "Which fruit is dried to make sweet raisins (Kishmish)?", "Grapes", listOf("Grapes", "Banana", "Apple", "Orange"), "अंगूर को सुखाकर मीठी किशमिश बनाई जाती है।", "Grapes / Raisins (अंगूर)", "🍇"),
        GkQuestion(25, GkCategory.FRUITS, "Which famous mango comes from Maharashtra?", "Alphonso (Hapus)", listOf("Alphonso (Hapus)", "Langra", "Dasheri", "Chausa"), "हापुस (अल्फांसो) आम अपनी खुशबू और स्वाद के लिए दुनिया में प्रसिद्ध है।", "Alphonso Mango", "🥭"),

        // CATEGORY 3: VEGETABLES (26-35)
        GkQuestion(26, GkCategory.VEGETABLES, "Which crunchy vegetable is orange and liked by rabbits?", "Carrot", listOf("Carrot", "Potato", "Tomato", "Brinjal"), "गाजर आंखों की रोशनी के लिए बहुत फायदेमंद होती है।", "Carrot (गाजर)", "🥕"),
        GkQuestion(27, GkCategory.VEGETABLES, "Which vegetable makes our eyes water when cut?", "Onion", listOf("Onion", "Potato", "Cucumber", "Peas"), "प्याज काटते समय उसकी गंध से आंखों में आंसू आ जाते हैं।", "Onion (प्याज)", "🧅"),
        GkQuestion(28, GkCategory.VEGETABLES, "Which green leafy vegetable gives Popeye super strength?", "Spinach", listOf("Spinach", "Cabbage", "Carrot", "Pumpkin"), "पालक में आयरन और विटामिन्स भरपूर मात्रा में होते हैं।", "Spinach (पालक)", "🥬"),
        GkQuestion(29, GkCategory.VEGETABLES, "Which vegetable is used to make crispy chips and fries?", "Potato", listOf("Potato", "Tomato", "Radish", "Ginger"), "आलू से स्वादिष्ट चिप्स, समोसे और फ्रेंच फ्राइज़ बनते हैं।", "Potato (आलू)", "🥔"),
        GkQuestion(30, GkCategory.VEGETABLES, "Which juicy red vegetable is used in fresh salads?", "Tomato", listOf("Tomato", "Brinjal", "Capsicum", "Onion"), "टमाटर लाल और रसीला होता है, सलाद और सूप में डाला जाता है।", "Tomato (टमाटर)", "🍅"),
        GkQuestion(31, GkCategory.VEGETABLES, "Which green vegetable looks like a mini tree?", "Broccoli", listOf("Broccoli", "Ladyfinger", "Bitter Gourd", "Corn"), "ब्रोकोली एक छोटे पेड़ जैसी दिखती है और बहुत पौष्टिक है।", "Broccoli (ब्रोकोली)", "🥦"),
        GkQuestion(32, GkCategory.VEGETABLES, "Which long, cool green vegetable is eaten in summer salads?", "Cucumber", listOf("Cucumber", "Brinjal", "Chilli", "Garlic"), "खीरा शरीर को ठंडक और ताजगी प्रदान करता है।", "Cucumber (खीरा)", "🥒"),
        GkQuestion(33, GkCategory.VEGETABLES, "Which small round green vegetable is used in pulao?", "Green Peas", listOf("Green Peas", "Corn", "Beans", "Lentils"), "मटर के दाने गोल और मीठे होते हैं।", "Green Peas (मटर)", "🫛"),
        GkQuestion(34, GkCategory.VEGETABLES, "Which vegetable has a deep purple shiny color?", "Brinjal", listOf("Brinjal", "Carrot", "Cucumber", "Radish"), "बैंगन को सब्जियों का राजा भी माना जाता है, इसका मुकुट होता है।", "Brinjal (बैंगन)", "🍆"),
        GkQuestion(35, GkCategory.VEGETABLES, "Which round vegetable is made of many leafy layers?", "Cabbage", listOf("Cabbage", "Spinach", "Tomato", "Potato"), "पत्तागोभी में कई हरी परतें एक-दूसरे पर लिपटी होती हैं।", "Cabbage (पत्तागोभी)", "🥬"),

        // CATEGORY 4: ANIMALS AND BIRDS (36-50)
        GkQuestion(36, GkCategory.ANIMALS_BIRDS, "Which animal is known as the King of the Jungle?", "Lion", listOf("Lion", "Tiger", "Fox", "Bear"), "शेर जंगल का राजा होता है और गर्व से दहाड़ता है।", "Lion (शेर)", "🦁"),
        GkQuestion(37, GkCategory.ANIMALS_BIRDS, "Which friendly domestic animal gives us healthy milk?", "Cow", listOf("Cow", "Dog", "Cat", "Horse"), "गाय हमें पौष्टिक दूध देती है जिससे हम मजबूत बनते हैं।", "Cow (गाय)", "🐄"),
        GkQuestion(38, GkCategory.ANIMALS_BIRDS, "Which huge animal has big ears and a long trunk?", "Elephant", listOf("Elephant", "Giraffe", "Hippo", "Rhino"), "हाथी अपनी लंबी सूंड से पानी पीता है और चीजें उठाता है।", "Elephant (हाथी)", "🐘"),
        GkQuestion(39, GkCategory.ANIMALS_BIRDS, "Which animal is known as man's best friend?", "Dog", listOf("Dog", "Cat", "Monkey", "Sheep"), "कुत्ता बहुत वफादार होता है और हमारे घर की रखवाली करता है।", "Dog (कुत्ता)", "🐶"),
        GkQuestion(40, GkCategory.ANIMALS_BIRDS, "Which cute pet animal says 'Meow Meow'?", "Cat", listOf("Cat", "Dog", "Goat", "Duck"), "बिल्ली म्याऊं-म्याऊं करती है और बहुत फुर्तीली होती है।", "Cat (बिल्ली)", "🐱"),
        GkQuestion(41, GkCategory.ANIMALS_BIRDS, "Which animal has black and white zebra stripes?", "Zebra", listOf("Zebra", "Horse", "Donkey", "Deer"), "जेब्रा के शरीर पर काली-सफेद धारियां होती हैं।", "Zebra (जेब्रा)", "🦓"),
        GkQuestion(42, GkCategory.ANIMALS_BIRDS, "Which tallest animal has a very long neck?", "Giraffe", listOf("Giraffe", "Camel", "Kangaroo", "Zebra"), "जिराफ ऊंचे पेड़ों की ताजी पत्तियां आसानी से खा लेता है।", "Giraffe (जिराफ)", "🦒"),
        GkQuestion(43, GkCategory.ANIMALS_BIRDS, "Which gentle animal gives us warm wool for sweaters?", "Sheep", listOf("Sheep", "Goat", "Cow", "Horse"), "भेड़ के बालों से ऊन बनता है जो हमें सर्दियों में गर्म रखता है।", "Sheep (भेड़)", "🐑"),
        GkQuestion(44, GkCategory.ANIMALS_BIRDS, "Which animal says 'Ribbit' and can live in water and land?", "Frog", listOf("Frog", "Fish", "Crab", "Duck"), "मेंढक पानी में और जमीन पर दोनों जगह रह सकता है।", "Frog (मेंढक)", "🐸"),
        GkQuestion(45, GkCategory.ANIMALS_BIRDS, "Which green bird has a red beak and can talk?", "Parrot", listOf("Parrot", "Crow", "Sparrow", "Pigeon"), "तोता इंसानों की तरह प्यारी आवाजें निकाल सकता है।", "Parrot (तोता)", "🦜"),
        GkQuestion(46, GkCategory.ANIMALS_BIRDS, "Which is the National Bird of India with colorful feathers?", "Peacock", listOf("Peacock", "Parrot", "Eagle", "Swan"), "मोर बारिश में अपने पंख फैलाकर खुशी से नाचता है।", "Peacock (मोर)", "🦚"),
        GkQuestion(47, GkCategory.ANIMALS_BIRDS, "Which bird clucks and lays eggs?", "Hen", listOf("Hen", "Duck", "Crow", "Parrot"), "मुर्गी 'कुकड़ू-कूं' बोलती है और अंडे देती है।", "Hen (मुर्गी)", "🐔"),
        GkQuestion(48, GkCategory.ANIMALS_BIRDS, "Which nocturnal bird can see clearly at night?", "Owl", listOf("Owl", "Eagle", "Pigeon", "Woodpecker"), "उल्लू रात में जागता है और उसकी आंखें गोल-बड़ी होती हैं।", "Owl (उल्लू)", "🦉"),
        GkQuestion(49, GkCategory.ANIMALS_BIRDS, "Which Australian animal carries its baby in a pouch and hops?", "Kangaroo", listOf("Kangaroo", "Koala", "Rabbit", "Deer"), "कंगारू अपने पेट की थैली में बच्चे को सुरक्षित रखता है।", "Kangaroo (कंगारू)", "🦘"),
        GkQuestion(50, GkCategory.ANIMALS_BIRDS, "What is the largest land animal on Earth?", "African Elephant", listOf("African Elephant", "Blue Whale", "Giraffe", "Bear"), "अफ्रीकी हाथी धरती पर रहने वाला सबसे विशाल प्राणी है।", "Elephant (हाथी)", "🐘"),

        // CATEGORY 5: COLORS AND SHAPES (51-60)
        GkQuestion(51, GkCategory.COLORS_SHAPES, "What is the color of the clear daytime sky?", "Blue", listOf("Blue", "Green", "Yellow", "Red"), "साफ आसमान का रंग प्यारा नीला (Blue) होता है।", "Blue (नीला)", "💙"),
        GkQuestion(52, GkCategory.COLORS_SHAPES, "What is the natural color of fresh grass and tree leaves?", "Green", listOf("Green", "Orange", "Purple", "Pink"), "घास और पत्तियों का प्राकृतिक रंग हरा (Green) होता है।", "Green (हरा)", "💚"),
        GkQuestion(53, GkCategory.COLORS_SHAPES, "What is the color of pure milk and snow?", "White", listOf("White", "Yellow", "Blue", "Brown"), "दूध और बर्फ का रंग चमकदार सफेद (White) होता है।", "White (सफेद)", "🤍"),
        GkQuestion(54, GkCategory.COLORS_SHAPES, "How many straight sides does a triangle have?", "Three", listOf("Three", "Four", "Five", "Two"), "त्रिभुज (ट्राइएंगल) की तीन भुजाएँ होती हैं।", "Triangle (त्रिभुज)", "🔺"),
        GkQuestion(55, GkCategory.COLORS_SHAPES, "How many equal sides does a square have?", "Four", listOf("Four", "Three", "Five", "Six"), "वर्ग (स्क्वायर) की चारों भुजाएँ बराबर होती हैं।", "Square (वर्ग)", "🟩"),
        GkQuestion(56, GkCategory.COLORS_SHAPES, "Which shape is completely round like a clock or coin?", "Circle", listOf("Circle", "Square", "Triangle", "Star"), "वृत्त (सर्कल) बिल्कुल गोल होता है और कोई कोना नहीं होता।", "Circle (वृत्त)", "⭕"),
        GkQuestion(57, GkCategory.COLORS_SHAPES, "Which 3D shape looks like a football or basketball?", "Sphere", listOf("Sphere", "Cube", "Cone", "Cylinder"), "गेंद का 3D आकार गोला (स्फीयर) कहलाता है।", "Sphere (गोला)", "⚽"),
        GkQuestion(58, GkCategory.COLORS_SHAPES, "What is the bright color of a ripe juicy tomato?", "Red", listOf("Red", "Blue", "Black", "Grey"), "पके टमाटर और गुलाब का रंग चटख लाल (Red) होता है।", "Red (लाल)", "❤️"),
        GkQuestion(59, GkCategory.COLORS_SHAPES, "What is the cheerful color of a blooming sunflower?", "Yellow", listOf("Yellow", "Purple", "Blue", "White"), "सूरजमुखी का रंग चमकदार पीला (Yellow) होता है।", "Yellow (पीला)", "💛"),
        GkQuestion(60, GkCategory.COLORS_SHAPES, "Which basic shape has zero corners?", "Circle", listOf("Circle", "Square", "Rectangle", "Triangle"), "सर्कल (गोले) में कोई कोना नहीं होता, यह लगातार घूमता है।", "Circle (शून्य कोने)", "🔴"),

        // CATEGORY 6: NATURE AND ENVIRONMENT (61-70)
        GkQuestion(61, GkCategory.NATURE, "What bright star gives us light and warmth during daytime?", "Sun", listOf("Sun", "Moon", "Cloud", "Star"), "सूरज हमारे सौर मंडल का तारा है जो रोशनी देता है।", "Sun (सूरज)", "☀️"),
        GkQuestion(62, GkCategory.NATURE, "What three things do green plants need to grow strong?", "Water, Sunlight and Air", listOf("Water, Sunlight and Air", "Only Soil", "Ice cream and Soda", "Darkness"), "पौधे पानी, धूप और हवा की मदद से अपना भोजन बनाते हैं।", "Sunlight & Water", "🌱"),
        GkQuestion(63, GkCategory.NATURE, "What liquid falls from clouds when it rains?", "Rain (Water)", listOf("Rain (Water)", "Milk", "Juice", "Oil"), "बादलों से गिरने वाला ठंडा पानी बारिश (Rain) कहलाता है।", "Rain (बारिश)", "🌧️"),
        GkQuestion(64, GkCategory.NATURE, "Where do little fish swim and live?", "Water", listOf("Water", "Sky", "Trees", "Desert"), "मछलियाँ पानी में तैरती हैं और सांस लेती हैं।", "Water (जल)", "🌊"),
        GkQuestion(65, GkCategory.NATURE, "What invisible gas do all living humans breathe in?", "Air (Oxygen)", listOf("Air (Oxygen)", "Smoke", "Dust", "Steam"), "हवा में मौजूद ऑक्सीजन से हम सांस लेते हैं और जीवित रहते हैं।", "Oxygen (ऑक्सीजन)", "🌬️"),
        GkQuestion(66, GkCategory.NATURE, "Which shiny celestial body glows in the night sky?", "Moon", listOf("Moon", "Sun", "Rainbow", "Fire"), "चांद रात में चमकता है और अपनी कलाएं बदलता है।", "Moon (चांद)", "🌙"),
        GkQuestion(67, GkCategory.NATURE, "What sweet liquid do busy honeybees collect from flowers?", "Nectar", listOf("Nectar", "Milk", "Water", "Dew"), "मधुमक्खियां फूलों से रस (नेक्टर) लाकर मीठा शहद बनाती हैं।", "Honey / Nectar (शहद)", "🍯"),
        GkQuestion(68, GkCategory.NATURE, "What is solid frozen water called?", "Ice", listOf("Ice", "Steam", "Juice", "Vapour"), "पानी जब बहुत ठंडा होकर जम जाता है तो बर्फ (Ice) बन जाता है।", "Ice (बर्फ)", "🧊"),
        GkQuestion(69, GkCategory.NATURE, "Which season of the year brings snow and cold sweaters?", "Winter", listOf("Winter", "Summer", "Monsoon", "Spring"), "सर्दियों में ठंड पड़ती है और हम गर्म कपड़े पहनते हैं।", "Winter (सर्दी)", "❄️"),
        GkQuestion(70, GkCategory.NATURE, "What life-giving gas do green trees release for us to breathe?", "Oxygen", listOf("Oxygen", "Carbon", "Nitrogen", "Smoke"), "पेड़ हमें ताजी ऑक्सीजन देते हैं, इसलिए पेड़ लगाना जरूरी है।", "Oxygen (प्राणवायु)", "🌳"),

        // CATEGORY 7: FOOD AND HEALTH (71-80)
        GkQuestion(71, GkCategory.FOOD_HEALTH, "Which protein-rich food helps build strong muscles?", "Pulses and Milk", listOf("Pulses and Milk", "Candy", "Chips", "Cold Drinks"), "दालें और दूध पीने से शरीर मजबूत और ताकतवर बनता है।", "Proteins (दाल और दूध)", "🥛"),
        GkQuestion(72, GkCategory.FOOD_HEALTH, "Why must we drink clean water every single day?", "To stay hydrated and healthy", listOf("To stay hydrated and healthy", "To change color", "Just for fun", "To get cold"), "पानी पीने से शरीर के सभी अंग ठीक से काम करते हैं।", "Hydration (जल)", "💧"),
        GkQuestion(73, GkCategory.FOOD_HEALTH, "Why do we brush our teeth with toothpaste?", "To remove germs and prevent cavities", listOf("To remove germs and prevent cavities", "To look scary", "To eat paste", "To waste time"), "ब्रश करने से दांत साफ रहते हैं और कीड़े नहीं लगते।", "Brushing (दांतों की सफाई)", "🪥"),
        GkQuestion(74, GkCategory.FOOD_HEALTH, "How many times should we brush our teeth daily?", "Twice (Morning and Night)", listOf("Twice (Morning and Night)", "Once a week", "Five times", "Never"), "सुबह उठने पर और रात को सोने से पहले ब्रश जरूर करें।", "Twice a Day", "🦷"),
        GkQuestion(75, GkCategory.FOOD_HEALTH, "Which important meal do we eat in the morning?", "Breakfast", listOf("Breakfast", "Lunch", "Dinner", "Snacks"), "नाश्ता (ब्रेकफास्ट) हमें दिन भर खेलने और पढ़ने की ऊर्जा देता है।", "Breakfast (नाश्ता)", "🥣"),
        GkQuestion(76, GkCategory.FOOD_HEALTH, "Why must we wash hands with soap before eating?", "To wash away harmful germs", listOf("To wash away harmful germs", "To make bubbles", "To make hands wet", "No reason"), "साबुन से हाथ धोने से बीमारी फैलाने वाले कीटाणु मर जाते हैं।", "Handwash (हाथ धोना)", "🧼"),
        GkQuestion(77, GkCategory.FOOD_HEALTH, "What food group includes milk, yogurt, butter and cheese?", "Dairy Products", listOf("Dairy Products", "Fast Food", "Junk Food", "Spices"), "दूध और दही से बनी चीजें डेयरी उत्पाद कहलाती हैं, यह कैल्शियम देती हैं।", "Dairy (दूध-दही)", "🧀"),
        GkQuestion(78, GkCategory.FOOD_HEALTH, "Why should growing children eat colorful fruits daily?", "They provide essential vitamins", listOf("They provide essential vitamins", "They are made of plastic", "To be noisy", "No benefit"), "फलों में विटामिन्स होते हैं जो हमें बीमारियों से बचाते हैं।", "Vitamins (विटामिन)", "🥗"),
        GkQuestion(79, GkCategory.FOOD_HEALTH, "Why is good restful sleep important for kids?", "To rest, recharge and grow", listOf("To rest, recharge and grow", "To waste daytime", "To skip eating", "To stay sad"), "अच्छी नींद से दिमाग तेज होता है और शरीर का विकास होता है।", "Restful Sleep", "😴"),
        GkQuestion(80, GkCategory.FOOD_HEALTH, "What must we do before eating fresh fruits and vegetables?", "Wash them thoroughly with clean water", listOf("Wash them thoroughly with clean water", "Paint them", "Throw them", "Put them in sand"), "फलों को धोकर खाने से धूल और कीटाणु साफ हो जाते हैं।", "Wash Fruits", "🍎"),

        // CATEGORY 8: DAILY LIFE AND SAFETY (81-90)
        GkQuestion(81, GkCategory.SAFETY, "What does the RED light mean at a traffic signal?", "STOP", listOf("STOP", "GO", "RUN", "DANCE"), "लाल बत्ती का मतलब है 'रुकिए' (STOP)। सुरक्षा पहले!", "Red = STOP (रुकिए)", "🔴"),
        GkQuestion(82, GkCategory.SAFETY, "What does the GREEN light mean at a traffic signal?", "GO", listOf("GO", "STOP", "WAIT", "SLEEP"), "हरी बत्ती होने पर वाहन आगे बढ़ते हैं (GO)।", "Green = GO (चलिए)", "🟢"),
        GkQuestion(83, GkCategory.SAFETY, "Where should pedestrians safely cross the busy road?", "Zebra Crossing", listOf("Zebra Crossing", "Middle of highway", "Anywhere", "Behind trucks"), "सड़क हमेशा जेब्रा क्रॉसिंग से और बड़ों का हाथ पकड़कर पार करें।", "Zebra Crossing", "🦓"),
        GkQuestion(84, GkCategory.SAFETY, "Whom should you immediately tell if you feel uncomfortable or unsafe?", "A trusted parent or teacher", listOf("A trusted parent or teacher", "Keep it secret", "A stranger", "Nobody"), "माता-पिता या शिक्षक को तुरंत बताएं। वे हमेशा आपकी रक्षा करेंगे।", "Trusted Adult", "👨‍👩‍👧"),
        GkQuestion(85, GkCategory.SAFETY, "What must you do before stepping onto a road?", "Look left, look right and hold an adult's hand", listOf("Look left, look right and hold an adult's hand", "Run fast with eyes closed", "Play with a ball", "Look at phone"), "सड़क पार करने से पहले दोनों तरफ देखना जरूरी है।", "Road Safety", "👀"),
        GkQuestion(86, GkCategory.SAFETY, "What protective gear should you always wear when riding a bicycle?", "Helmet", listOf("Helmet", "Crown", "Party hat", "Sunglasses"), "हेल्मेट हमारे सिर को चोट लगने से बचाता है।", "Helmet (हेलमेट)", "⛑️"),
        GkQuestion(87, GkCategory.SAFETY, "What emergency national help number is used in India?", "112", listOf("112", "000", "999", "123"), "112 डायल करने पर पुलिस, एम्बुलेंस और फायर ब्रिगेड की मदद मिलती है।", "Emergency 112", "📞"),
        GkQuestion(88, GkCategory.SAFETY, "Should children ever poke pins or touch electrical sockets?", "No, never!", listOf("No, never!", "Yes, always", "Sometimes", "Only for fun"), "बिजली के प्लग छूने से करंट लग सकता है, कभी न छुएं!", "Never touch sockets", "⚠️"),
        GkQuestion(89, GkCategory.SAFETY, "Should you go with an unknown stranger without parents' permission?", "No, never!", listOf("No, never!", "Yes, for candy", "Yes, anytime", "Sure"), "किसी भी अजनबी से बिना माता-पिता की अनुमति के बात न करें।", "Stranger Safety", "🚫"),
        GkQuestion(90, GkCategory.SAFETY, "What should you do if you get separated in a crowded public place?", "Ask a police officer or store staff for help", listOf("Ask a police officer or store staff for help", "Run into the dark", "Leave the building alone", "Hide under a car"), "पुलिस अंकल या सुरक्षा गार्ड को अपना नाम और माता-पिता का फोन बताएं।", "Stay Calm & Ask Police", "👮"),

        // CATEGORY 9: FAMILY, SCHOOL AND GENERAL AWARENESS (91-100)
        GkQuestion(91, GkCategory.GENERAL, "Who lovingly guides and teaches children at school?", "Teacher", listOf("Teacher", "Chef", "Pilot", "Mechanic"), "अध्यापक (टीचर) हमें अच्छी बातें, पढ़ना और लिखना सिखाते हैं।", "Teacher (अध्यापक)", "👩‍🏫"),
        GkQuestion(92, GkCategory.GENERAL, "What special place do students go to learn and play with friends?", "School", listOf("School", "Airport", "Market", "Cinema"), "विद्यालय (स्कूल) ज्ञान का मंदिर है जहां हम सीखते हैं।", "School (विद्यालय)", "🏫"),
        GkQuestion(93, GkCategory.GENERAL, "What tool do students use to write words in their notebook?", "Pencil or Pen", listOf("Pencil or Pen", "Fork", "Paint brush", "Stick"), "पेंसिल से हम सुंदर अक्षर और चित्र बनाते हैं।", "Pencil (पेंसिल)", "✏️"),
        GkQuestion(94, GkCategory.GENERAL, "What do we use to carry our books and notebooks safely?", "School Bag", listOf("School Bag", "Plastic bucket", "Plate", "Hat"), "स्कूल बैग में किताबें, पेंसिल बॉक्स और टिफिन सुरक्षित रहते हैं।", "School Bag (बस्ता)", "🎒"),
        GkQuestion(95, GkCategory.GENERAL, "Who treats us with medicines and injections when we are sick?", "Doctor", listOf("Doctor", "Barber", "Painter", "Postman"), "डॉक्टर बीमार लोगों का इलाज करके उन्हें स्वस्थ बनाते हैं।", "Doctor (चिकित्सक)", "🩺"),
        GkQuestion(96, GkCategory.GENERAL, "Who courageously puts out dangerous fires and rescues people?", "Firefighter", listOf("Firefighter", "Sailor", "Baker", "Singer"), "फायर फाइटर दमकल गाड़ी से आग बुझाते हैं।", "Firefighter (दमकल कर्मी)", "🚒"),
        GkQuestion(97, GkCategory.GENERAL, "Who bravely guards our borders and protects our country?", "Soldiers (Army)", listOf("Soldiers (Army)", "Actors", "Dancers", "Magicians"), "सैनिक दिन-रात सीमा पर देश की रक्षा करते हैं।", "Soldiers (सैनिक)", "🎖️"),
        GkQuestion(98, GkCategory.GENERAL, "What is the capital city of India?", "New Delhi", listOf("New Delhi", "Mumbai", "Kolkata", "Chennai"), "भारत की राजधानी नई दिल्ली है।", "New Delhi (नई दिल्ली)", "🇮🇳"),
        GkQuestion(99, GkCategory.GENERAL, "Which majestic striped animal is the National Animal of India?", "Bengal Tiger", listOf("Bengal Tiger", "Elephant", "Leopard", "Cheetah"), "रॉयल बंगाल टाइगर भारत का राष्ट्रीय पशु है।", "Tiger (बाघ)", "🐅"),
        GkQuestion(100, GkCategory.GENERAL, "Which dancing bird with blue-green feathers is India's National Bird?", "Indian Peacock", listOf("Indian Peacock", "Swan", "Parrot", "Eagle"), "भारतीय मोर भारत का राष्ट्रीय पक्षी है। गर्व से कहें: जय हिंद!", "Peacock (मोर)", "🦚")
    )
}
