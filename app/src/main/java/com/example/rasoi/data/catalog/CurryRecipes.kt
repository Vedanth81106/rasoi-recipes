package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.model.YoutubeLinks

internal val curryRecipes: List<Recipe> = listOf(
    Recipe(
        id = "kashmiri-rogan-josh",
        name = "Kashmiri Rogan Josh",
        category = RecipeCategory.CURRY,
        region = "Kashmir Valley, Jammu and Kashmir",
        description = "A Kashmiri Pandit classic with no onion and no tomato. The deep red " +
            "colour comes from Kashmiri chilli, the aroma from fennel and dry ginger, and the " +
            "silkiness from slow-cooked mutton and curd. Mustard oil is the traditional medium.",
        prepTimeMinutes = 20,
        cookTimeMinutes = 75,
        servings = 4,
        spiceLevel = SpiceLevel.HOT,
        diet = Diet.NON_VEGETARIAN,
        mealTime = MealTime.DINNER,
        imageUrl = bundledDrawableUri("kashmiri_rogan_josh"),
        ingredients = listOf(
            g(750.0, "mutton shoulder, bone-in, cut into 4 cm pieces"),
            g(150.0, "curd, whisked"),
            tbsp(3.0, "Kashmiri chilli powder"),
            tsp(1.0, "fennel powder"),
            tsp(1.0, "dry ginger powder"),
            tsp(0.5, "asafoetida"),
            pc(4.0, "black cardamom pods"),
            pc(2.0, "bay leaves"),
            pc(1.0, "cinnamon stick, 2.5 cm"),
            pc(4.0, "cloves"),
            tsp(1.0, "cumin seeds"),
            ml(120.0, "mustard oil"),
            tsp(1.5, "salt"),
            ml(750.0, "water"),
            tbsp(2.0, "coriander leaves, chopped"),
        ),
        steps = listOf(
            step(
                "Heat the mustard oil in a heavy pot until it just begins to smoke, then take " +
                    "it off the heat and let it cool for 2 minutes.",
                tip = "This step removes the raw bite of mustard oil; do not skip it.",
            ),
            step(
                "Add the black cardamom, bay leaves, cinnamon, cloves and cumin. Fry for 40 " +
                    "seconds until fragrant.",
            ),
            step(
                "Add the mutton and sear on high heat for 6 to 8 minutes until browned on all sides.",
            ),
            step(
                "Lower the heat and stir in the curd, one spoon at a time, followed by the " +
                    "Kashmiri chilli, fennel powder, dry ginger and asafoetida.",
            ),
            step(
                "Cook uncovered for 10 minutes, stirring, until the masala clings to the meat and " +
                    "the oil separates.",
            ),
            step(
                "Add 750 ml water and the salt. Bring to a boil, then cover and simmer for 60 " +
                    "minutes, until the mutton is fork-tender.",
                tip = "A pressure cooker cuts this to 5 whistles, but the slow simmer gives a better colour.",
            ),
            step("Uncover and reduce the gravy for 5 minutes if it looks thin. Stir in the coriander."),
            step("Serve hot with steamed rice or Kashmiri nadru yakhni."),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with plain steamed rice; the gravy is intense enough on its own.",
    ),

    Recipe(
        id = "chettinad-chicken",
        name = "Chettinad Chicken",
        category = RecipeCategory.CURRY,
        region = "Chettinad, Sivaganga district, Tamil Nadu",
        description = "A dark, peppery, freshly roasted masala from the Chettiar trading towns. " +
            "Coriander seeds, fennel, black pepper, star anise and coconut are dry-roasted and " +
            "ground just before cooking, which is why the gravy tastes so much brighter than a " +
            "packet masala version.",
        prepTimeMinutes = 20,
        cookTimeMinutes = 35,
        servings = 4,
        spiceLevel = SpiceLevel.HOT,
        diet = Diet.NON_VEGETARIAN,
        mealTime = MealTime.LUNCH,
        imageUrl = bundledDrawableUri("chettinad_chicken"),
        ingredients = listOf(
            g(750.0, "chicken, bone-in, cut into 8 pieces"),
            tbsp(3.0, "sesame oil"),
            tsp(1.0, "black mustard seeds"),
            pc(1.0, "sprig curry leaves"),
            g(200.0, "onion, finely chopped"),
            g(150.0, "tomato, chopped"),
            tbsp(2.0, "ginger-garlic paste"),
            tsp(0.5, "ground turmeric"),
            tsp(1.5, "salt"),
            ml(400.0, "water"),
            tbsp(2.0, "coriander leaves, chopped"),
            tbsp(1.0, "coriander seeds"),
            tbsp(1.0, "fennel seeds"),
            tsp(1.0, "black peppercorns"),
            pc(3.0, "dried red chillies"),
            tbsp(3.0, "grated coconut"),
            pc(2.0, "star anise"),
            tsp(1.0, "cumin seeds"),
            pc(2.0, "cloves"),
            pc(1.0, "cinnamon stick, 2.5 cm"),
        ),
        steps = listOf(
            step(
                "Dry-roast the coriander seeds, fennel, peppercorns, red chillies, coconut, star " +
                    "anise, cumin, cloves and cinnamon on medium heat for 3 minutes, until the " +
                    "coconut turns golden. Cool completely and grind to a fine masala.",
            ),
            step(
                "Heat the sesame oil and splutter the mustard seeds. Add the curry leaves and onion " +
                    "and cook until deep golden.",
            ),
            step(
                "Add the ginger-garlic paste and cook for 1 minute, then add the tomato and cook " +
                    "until it breaks down.",
            ),
            step(
                "Add the chicken, turmeric and salt. Sear for 5 minutes, turning to coat in the " +
                    "masala.",
            ),
            step(
                "Stir in the freshly ground Chettinad masala and cook for 2 minutes, until it " +
                    "smells roasted.",
            ),
            step(
                "Add 400 ml water, cover and simmer for 20 minutes, until the chicken is cooked " +
                    "through and the gravy has thickened.",
            ),
            step(
                "Finish with coriander and serve with idiyappam, parotta or steamed rice.",
                tip = "Grind the masala while the onions cook so the volatile oils stay in the dish.",
            ),
        ),
        youtubeUrl = YoutubeLinks.CHETTINAD_CHICKEN,
        servingSuggestion = "Serve with idiyappam, flaky parotta or plain rice.",
    ),

    Recipe(
        id = "goan-xacuti",
        name = "Goan Chicken Xacuti",
        category = RecipeCategory.CURRY,
        region = "Goa",
        description = "Xacuti (pronounced sha-coo-tee) is Goa's coconut-thickened curry, built on " +
            "a long list of toasted spices and dried Kashmiri chillies. It is milder than " +
            "vindaloo but far more complex, with nutmeg and star anise lending a warm, almost " +
            "sweet perfume.",
        prepTimeMinutes = 25,
        cookTimeMinutes = 40,
        servings = 4,
        spiceLevel = SpiceLevel.MEDIUM,
        diet = Diet.NON_VEGETARIAN,
        alsoKnownAs = listOf("Xacuti de galinha"),
        mealTime = MealTime.LUNCH,
        imageUrl = bundledDrawableUri("goan_xacuti"),
        ingredients = listOf(
            g(500.0, "chicken, bone-in, or large prawns"),
            g(200.0, "fresh coconut, grated"),
            pc(8.0, "dried Kashmiri chillies"),
            tbsp(1.0, "coriander seeds"),
            tsp(1.0, "fennel seeds"),
            tsp(1.0, "cumin seeds"),
            pc(4.0, "cloves"),
            pc(1.0, "cinnamon stick, 2.5 cm"),
            tsp(0.5, "grated nutmeg"),
            tbsp(2.0, "tamarind pulp"),
            g(200.0, "onion, finely chopped"),
            tbsp(2.0, "ginger-garlic paste"),
            tsp(1.0, "ground turmeric"),
            tbsp(2.0, "coconut oil"),
            tsp(1.5, "salt"),
            ml(250.0, "coconut milk"),
        ),
        steps = listOf(
            step(
                "Toast the grated coconut, Kashmiri chillies, coriander seeds, fennel, cumin, " +
                    "cloves, cinnamon and nutmeg in a dry pan for 5 minutes, until the coconut is " +
                    "deep golden. Cool and grind with the tamarind and 100 ml water to a thick paste.",
            ),
            step("Heat the coconut oil and cook the onion until soft and golden."),
            step("Add the ginger-garlic paste and turmeric and cook for 1 minute."),
            step("Add the chicken and sear for 5 minutes, until the pieces lose their raw colour."),
            step(
                "Stir in the ground xacuti paste and cook for 3 minutes, until it darkens and " +
                    "smells toasted.",
            ),
            step(
                "Add 200 ml water and the salt. Cover and simmer for 20 minutes, until the chicken " +
                    "is tender.",
            ),
            step(
                "Pour in the coconut milk and simmer uncovered for 5 minutes. Do not let it boil " +
                    "hard or the coconut may split.",
            ),
            step("Serve with Goan red rice or crusty pao."),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with Goan red rice, or mop it up with soft pao.",
    ),
)
