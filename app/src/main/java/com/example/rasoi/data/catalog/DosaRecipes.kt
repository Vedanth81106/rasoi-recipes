package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.model.YoutubeLinks

/**
 * Five distinct dosa traditions, each with its own batter ratio, technique and
 * home region. This is deliberately not a generic "masala dosa" list.
 */
internal val dosaRecipes: List<Recipe> = listOf(
    Recipe(
        id = "mysore-masala-dosa",
        name = "Mysore Masala Dosa",
        category = RecipeCategory.DOSA,
        region = "Mysuru, Karnataka",
        description = "The signature dosa of the old Mysore region: a lace-thin, ghee-crisped " +
            "crepe smeared with a fiery garlic and Byadgi chilli chutney, wrapped around soft " +
            "potato palya. The red chutney inside the dosa is what separates it from a plain " +
            "masala dosa.",
        prepTimeMinutes = 30,
        cookTimeMinutes = 40,
        servings = 4,
        yieldDescription = "8 dosas",
        spiceLevel = SpiceLevel.HOT,
        diet = Diet.VEGETARIAN,
        alsoKnownAs = listOf("Mysuru masala dose"),
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("mysore_masala_dosa"),
        ingredients = listOf(
            g(300.0, "idli rice or sona masoori rice"),
            g(75.0, "urad dal, split and skinned"),
            tsp(0.5, "fenugreek seeds"),
            tsp(1.5, "salt"),
            ml(750.0, "water, for soaking"),
            pc(6.0, "dried Byadgi chillies, stems removed"),
            tbsp(2.0, "chana dal"),
            tbsp(1.0, "urad dal, for the chutney"),
            pc(4.0, "garlic cloves"),
            tsp(1.0, "tamarind paste"),
            tbsp(1.0, "ghee, for roasting the chutney"),
            ml(150.0, "water, for grinding the chutney"),
            g(500.0, "potatoes, boiled and roughly mashed"),
            tbsp(2.0, "coconut oil or sunflower oil"),
            tsp(1.0, "black mustard seeds"),
            tsp(1.0, "urad dal, for the tempering"),
            pc(1.0, "sprig curry leaves"),
            pc(2.0, "green chillies, slit"),
            g(150.0, "onion, thinly sliced"),
            tsp(0.5, "ground turmeric"),
            tsp(4.0, "ghee, for cooking the dosas"),
            tbsp(2.0, "fresh coriander, chopped"),
        ),
        steps = listOf(
            step(
                "Rinse the rice and urad dal separately until the water runs clear. Soak the " +
                    "rice, urad dal and fenugreek in 750 ml water for 4 hours.",
            ),
            step(
                "Grind to a smooth, pourable batter using about 200 ml ice-cold water. Stir in " +
                    "the salt with your hand, then ferment for 8 to 10 hours until risen and " +
                    "faintly sour.",
                tip = "Ice-cold water while grinding keeps the batter white and the dosas crisp.",
            ),
            step(
                "For the red chutney, heat 1 tbsp ghee and roast the Byadgi chillies, chana dal, " +
                    "urad dal and garlic until fragrant. Cool, then grind with tamarind, salt and " +
                    "150 ml water to a thick, spreadable paste.",
            ),
            step(
                "For the palya, heat the oil and splutter the mustard seeds. Add the urad dal, " +
                    "curry leaves, green chillies and onion and cook until translucent.",
            ),
            step(
                "Add the turmeric, salt, 150 ml water and potatoes. Simmer for 5 minutes, mash " +
                    "lightly and finish with coriander.",
            ),
            step(
                "Heat a cast-iron tawa on medium-high until a drop of water sizzles and " +
                    "evaporates. Wipe it with a halved onion or a little oil.",
            ),
            step(
                "Pour a ladle of batter in the centre and spread outward in a spiral to a 25 cm " +
                    "circle. Drizzle ½ tsp ghee around the edge and cook for 2 to 3 minutes until " +
                    "the base is golden and crisp.",
            ),
            step(
                "Spread 1½ tsp red chutney over the dosa, place 3 tbsp palya on one side, fold " +
                    "over and cook for another 30 seconds.",
            ),
            step(
                "Repeat with the remaining batter and serve immediately with coconut chutney " +
                    "and sambar.",
                tip = "The tawa must be hot and the batter thin; a cold tawa gives pale, limp dosas.",
            ),
        ),
        youtubeUrl = YoutubeLinks.MYSORE_MASALA_DOSA,
        servingSuggestion = "Serve with fresh coconut chutney and a bowl of udupi-style sambar.",
    ),

    Recipe(
        id = "mulbagal-dosa",
        name = "Mulbagal Dosa",
        category = RecipeCategory.DOSA,
        region = "Mulbagal, Kolar district, Karnataka",
        description = "The roadside legend of the Bengaluru-Chennai highway. Mulbagal dosas are " +
            "spread a little thicker than Mysore dosas, cooked in butter until the edges are " +
            "deeply crisp, and served with a sharply spiced coconut chutney. A spoonful of chana " +
            "dal in the batter gives them their distinctive bite.",
        prepTimeMinutes = 20,
        cookTimeMinutes = 30,
        servings = 4,
        yieldDescription = "8 dosas",
        spiceLevel = SpiceLevel.MEDIUM,
        diet = Diet.VEGETARIAN,
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("mulbagal_dosa"),
        ingredients = listOf(
            g(250.0, "sona masoori rice"),
            g(75.0, "urad dal, split and skinned"),
            g(25.0, "chana dal"),
            tsp(0.5, "fenugreek seeds"),
            tsp(1.25, "salt"),
            tsp(1.0, "sugar"),
            g(100.0, "butter, for cooking"),
            g(100.0, "fresh coconut, grated"),
            pc(3.0, "green chillies"),
            tbsp(1.0, "roasted chana dal"),
            tsp(1.0, "tamarind paste"),
            tsp(1.0, "coconut oil"),
            tsp(0.5, "black mustard seeds"),
            pc(1.0, "sprig curry leaves"),
        ),
        steps = listOf(
            step(
                "Soak the rice, urad dal, chana dal and fenugreek in plenty of water for 4 hours.",
            ),
            step(
                "Grind to a smooth batter with about 200 ml water. Add the salt and sugar, cover " +
                    "and ferment for 8 hours or overnight.",
            ),
            step(
                "For the chutney, grind the coconut, green chillies, roasted chana dal, tamarind " +
                    "and salt with 100 ml water until slightly coarse.",
            ),
            step(
                "Heat the coconut oil, splutter the mustard seeds and curry leaves, and pour the " +
                    "tempering over the chutney.",
            ),
            step(
                "Heat a tawa on medium-high. Pour a ladle of batter and spread to a 20 cm circle, " +
                    "slightly thicker than a Mysore dosa.",
            ),
            step(
                "Dot the surface with ½ tsp butter and cook for 2 minutes. Flip and cook the " +
                    "second side for 1 minute until the edges are deep golden and crisp.",
            ),
            step(
                "Serve hot with the coconut chutney and an extra knob of butter on top.",
                tip = "Do not spread too thin: Mulbagal dosas should stay soft in the centre with crisp edges.",
            ),
        ),
        youtubeUrl = null,
        servingSuggestion = "Classic highway pairing: coconut chutney and strong filter coffee.",
    ),

    Recipe(
        id = "davanagere-benne-dosa",
        name = "Davanagere Benne Dosa",
        category = RecipeCategory.DOSA,
        region = "Davanagere, Karnataka",
        description = "Benne means butter, and this dosa does not hold back. The batter is " +
            "fermented until lightly sweet, poured thick onto a hot griddle, and cooked in " +
            "generous white butter so the centre stays pillowy while the edges shatter. It is " +
            "traditionally served with potato palya and a dab of butter on top.",
        prepTimeMinutes = 25,
        cookTimeMinutes = 30,
        servings = 4,
        yieldDescription = "8 dosas",
        spiceLevel = SpiceLevel.MILD,
        diet = Diet.VEGETARIAN,
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("davanagere_benne_dosa"),
        ingredients = listOf(
            g(300.0, "sona masoori rice"),
            g(100.0, "urad dal, split and skinned"),
            tsp(0.5, "fenugreek seeds"),
            tsp(1.25, "salt"),
            tsp(1.0, "sugar"),
            g(150.0, "white butter, plus extra to serve"),
            g(400.0, "potatoes, boiled"),
            g(100.0, "onion, sliced"),
            tbsp(2.0, "sunflower oil"),
            tsp(1.0, "black mustard seeds"),
            pc(1.0, "sprig curry leaves"),
            pc(2.0, "green chillies, slit"),
            tsp(0.5, "ground turmeric"),
            tbsp(2.0, "fresh coriander, chopped"),
        ),
        steps = listOf(
            step("Soak the rice, urad dal and fenugreek for 4 hours."),
            step(
                "Grind to a thick, smooth batter with about 180 ml water. Stir in the salt and " +
                    "sugar and ferment for 8 hours, until the batter has risen and smells mildly sour.",
            ),
            step(
                "For the palya, heat the oil, splutter the mustard, then add the curry leaves, " +
                    "green chillies and onion. Cook until the onion is soft.",
            ),
            step(
                "Add the turmeric, salt, potatoes and 100 ml water. Simmer for 5 minutes, mash " +
                    "lightly and stir in the coriander.",
            ),
            step(
                "Heat a tawa on medium heat. Pour a ladle of batter and spread to a 18 cm circle, " +
                    "leaving it noticeably thick.",
            ),
            step(
                "Add 1 tsp white butter in the centre and ½ tsp around the edge. Cover with a " +
                    "lid for 1 minute so the top sets.",
            ),
            step(
                "Uncover, raise the heat and cook for 2 minutes until the base is golden. Flip " +
                    "briefly, then fold.",
                tip = "Covering the dosa is the Davanagere trick: it cooks the top without drying the centre.",
            ),
            step("Serve with palya, coconut chutney and an extra sliver of butter."),
        ),
        youtubeUrl = YoutubeLinks.DAVANAGERE_BENNE_DOSA,
        servingSuggestion = "Serve with potato palya and coconut chutney, plus filter coffee.",
    ),

    Recipe(
        id = "neer-dosa",
        name = "Neer Dosa",
        category = RecipeCategory.DOSA,
        region = "Mangaluru and Udupi, coastal Karnataka",
        description = "Neer means water, and that is the whole idea: a rice batter thin enough to " +
            "swirl across the tawa, cooked uncovered for barely a minute. The result is a soft, " +
            "snow-white, almost translucent dosa with no fermentation, traditionally eaten with " +
            "chicken curry or coconut chutney.",
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        yieldDescription = "12 dosas",
        spiceLevel = SpiceLevel.MILD,
        diet = Diet.VEGETARIAN,
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("neer_dosa"),
        ingredients = listOf(
            g(250.0, "raw rice, such as sona masoori"),
            ml(750.0, "water, plus extra to adjust"),
            tsp(1.0, "salt"),
            tsp(2.0, "coconut oil, for the tawa"),
        ),
        steps = listOf(
            step("Rinse the rice and soak it in 500 ml water for 4 hours."),
            step(
                "Drain and grind with 500 ml fresh water to a very fine, thin batter. It should " +
                    "coat the jar but pour like cream.",
            ),
            step(
                "Stir in the salt and the remaining water to reach a dripping consistency. Do not " +
                    "ferment.",
                tip = "Neer dosa batter is used immediately; fermentation makes it thick and bready.",
            ),
            step("Heat a tawa on medium-high and rub it lightly with coconut oil."),
            step(
                "Pour a ladle of batter in the centre and immediately swirl the tawa so the batter " +
                    "runs to the edges. Cover and cook for 1 minute.",
            ),
            step(
                "Lift the dosa off without flipping. It should be soft and white with faint golden " +
                    "spots, not crisp.",
                tip = "Do not flip a neer dosa; it is cooked on one side only.",
            ),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with coastal chicken curry, or with coconut chutney for a vegetarian meal.",
    ),

    Recipe(
        id = "pesarattu",
        name = "Pesarattu",
        category = RecipeCategory.DOSA,
        region = "Andhra Pradesh and Telangana, especially Hyderabad",
        description = "A green-gram dosa with no fermentation and a savoury, earthy edge. The " +
            "batter is ground coarse with ginger, green chilli and cumin, then spread thin and " +
            "studded with raw onion and coriander. Hyderabad's MLA pesarattu adds a spoon of upma " +
            "inside before folding.",
        prepTimeMinutes = 15,
        cookTimeMinutes = 25,
        servings = 4,
        yieldDescription = "8 pesarattus",
        spiceLevel = SpiceLevel.MEDIUM,
        diet = Diet.VEGETARIAN,
        alsoKnownAs = listOf("Pesarattu", "MLA pesarattu with upma"),
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("pesarattu"),
        ingredients = listOf(
            g(250.0, "whole green gram, skin on"),
            g(50.0, "rice"),
            pc(1.0, "thumb-sized piece of ginger"),
            pc(3.0, "green chillies"),
            tsp(1.0, "cumin seeds"),
            tsp(1.25, "salt"),
            g(100.0, "onion, finely chopped"),
            tbsp(2.0, "fresh coriander, chopped"),
            tbsp(3.0, "sunflower oil, for the tawa"),
            ml(150.0, "water, for grinding"),
        ),
        steps = listOf(
            step("Rinse the green gram and rice and soak in water for 6 hours."),
            step(
                "Drain and grind with the ginger, green chillies, cumin, salt and 150 ml water " +
                    "to a slightly coarse batter. It should be thicker than neer dosa batter.",
            ),
            step("Rest the batter for 15 minutes. No fermentation is needed."),
            step("Heat a tawa on medium-high and grease it lightly with oil."),
            step(
                "Spread a ladle of batter to a thin 22 cm circle. Scatter 2 tbsp onion and a " +
                    "pinch of coriander over the surface.",
            ),
            step(
                "Drizzle ½ tsp oil around the edge and cook for 2 to 3 minutes until the base is " +
                    "crisp and the onion has softened.",
            ),
            step(
                "Fold and serve hot with allam pachadi (ginger chutney).",
                tip = "For MLA pesarattu, spoon 2 tbsp upma over the dosa before folding.",
            ),
        ),
        youtubeUrl = YoutubeLinks.PESARATTU,
        servingSuggestion = "Serve with allam pachadi (ginger chutney) and a bowl of upma on the side.",
    ),
)
