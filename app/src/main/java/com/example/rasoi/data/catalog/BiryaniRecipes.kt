package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.model.YoutubeLinks

internal val biryaniRecipes: List<Recipe> = listOf(
    Recipe(
        id = "hyderabadi-dum-biryani",
        name = "Hyderabadi Dum Biryani",
        category = RecipeCategory.BIRYANI,
        region = "Hyderabad, Telangana",
        description = "The kachchi gosht style: raw marinated mutton and parboiled basmati are " +
            "layered in a heavy handi, sealed, and cooked on dum so the meat steams under the " +
            "rice. The result is long, separate grains scented with saffron, mint and fried onion.",
        prepTimeMinutes = 40,
        cookTimeMinutes = 45,
        servings = 6,
        yieldDescription = "6 generous plates",
        spiceLevel = SpiceLevel.HOT,
        diet = Diet.NON_VEGETARIAN,
        mealTime = MealTime.DINNER,
        imageUrl = bundledDrawableUri("hyderabadi_dum_biryani"),
        ingredients = listOf(
            g(750.0, "mutton, bone-in, cut into 4 cm pieces"),
            g(500.0, "aged basmati rice"),
            g(400.0, "thick curd, whisked"),
            tbsp(3.0, "ginger-garlic paste"),
            tsp(2.0, "Kashmiri chilli powder"),
            tsp(0.5, "ground turmeric"),
            tsp(1.0, "garam masala"),
            g(100.0, "fried onions (birista)"),
            g(100.0, "ghee"),
            g(1.0, "saffron", "about 20 strands"),
            ml(60.0, "warm milk"),
            tbsp(2.0, "mint leaves"),
            tbsp(2.0, "coriander leaves"),
            tbsp(1.0, "lemon juice"),
            tsp(1.5, "salt, for the marinade"),
            tsp(2.0, "salt, for the rice water"),
            pc(2.0, "bay leaves"),
            pc(4.0, "green cardamom pods"),
            pc(1.0, "cinnamon stick, 2.5 cm"),
            pc(4.0, "cloves"),
            pc(2.0, "green chillies, slit"),
            ml(2500.0, "water, for parboiling the rice"),
        ),
        steps = listOf(
            step(
                "Mix the mutton with the curd, ginger-garlic paste, chilli powder, turmeric, " +
                    "garam masala, 1½ tsp salt, lemon juice, green chillies and half the mint, " +
                    "coriander and birista. Marinate for at least 4 hours, ideally overnight.",
            ),
            step("Rinse the rice and soak it in water for 30 minutes. Drain well."),
            step(
                "Bring 2.5 litres of water to a boil with the bay leaves, cardamom, cinnamon, " +
                    "cloves and 2 tsp salt. Add the rice and parboil for 8 to 10 minutes, until " +
                    "70 per cent cooked. Drain in a colander.",
                tip = "A grain should snap when pressed, not squash. Overcooked rice turns to mush on dum.",
            ),
            step(
                "Heat 60 g ghee in a heavy-bottomed pot and spread the marinated mutton in a " +
                    "single layer over the base.",
            ),
            step(
                "Spread the parboiled rice over the mutton. Scatter the remaining birista, mint " +
                    "and coriander on top.",
            ),
            step(
                "Dissolve the saffron in the warm milk and pour it over the rice. Dot with the " +
                    "remaining ghee.",
            ),
            step(
                "Seal the pot with foil or a ring of dough and a tight lid. Cook on high heat for " +
                    "5 minutes, then on the lowest flame for 25 to 30 minutes.",
                tip = "Place a tawa under the pot if your flame runs hot; the meat should steam, never scorch.",
            ),
            step("Rest the biryani, still sealed, for 10 minutes."),
            step(
                "Open at the table, fluff gently from the sides and serve with mirchi ka salan " +
                    "and burani raita.",
                tip = "Never stir a dum biryani; lift and fold so the grains stay whole.",
            ),
        ),
        youtubeUrl = YoutubeLinks.HYDERABADI_DUM_BIRYANI,
        servingSuggestion = "Serve with mirchi ka salan, burani raita and a wedge of lime.",
    ),

    Recipe(
        id = "ambur-biryani",
        name = "Ambur Biryani",
        category = RecipeCategory.BIRYANI,
        region = "Ambur, Tirupattur district, Tamil Nadu",
        description = "The Tamil Muslim biryani that made Ambur famous. Seeraga samba, a tiny " +
            "aromatic rice, replaces basmati, and the masala leans on shallots, curd and fennel " +
            "rather than saffron. Softer, tangier and more peppery than its Hyderabadi cousin.",
        prepTimeMinutes = 30,
        cookTimeMinutes = 35,
        servings = 5,
        spiceLevel = SpiceLevel.MEDIUM,
        diet = Diet.NON_VEGETARIAN,
        alsoKnownAs = listOf("Ambur star biryani"),
        mealTime = MealTime.LUNCH,
        imageUrl = bundledDrawableUri("ambur_biryani"),
        ingredients = listOf(
            g(500.0, "seeraga samba rice"),
            g(750.0, "chicken, bone-in, cut into 6 pieces"),
            g(250.0, "small onions (shallots), sliced"),
            g(150.0, "tomato, chopped"),
            g(150.0, "curd, whisked"),
            tbsp(2.0, "ginger-garlic paste"),
            tsp(2.0, "red chilli powder"),
            tsp(2.0, "coriander powder"),
            tsp(0.5, "ground turmeric"),
            tbsp(4.0, "ghee"),
            tbsp(2.0, "sesame oil"),
            tsp(1.0, "fennel seeds"),
            pc(2.0, "bay leaves"),
            pc(3.0, "cloves"),
            pc(1.0, "cinnamon stick, 2.5 cm"),
            tbsp(2.0, "mint leaves"),
            tbsp(2.0, "coriander leaves"),
            tsp(1.5, "salt"),
            tbsp(1.0, "lemon juice"),
            ml(875.0, "water"),
        ),
        steps = listOf(
            step(
                "Marinate the chicken with the curd, chilli powder, coriander powder, turmeric, " +
                    "ginger-garlic paste, salt and lemon juice for 30 minutes.",
            ),
            step("Rinse the seeraga samba rice and soak it for 20 minutes. Drain."),
            step(
                "Heat the ghee and sesame oil in a heavy pot. Fry the fennel seeds, bay leaves, " +
                    "cloves and cinnamon for 30 seconds.",
            ),
            step(
                "Add the shallots and cook on medium heat until deep golden, about 8 minutes. " +
                    "Add the tomato and cook until it collapses.",
            ),
            step(
                "Add the chicken with its marinade and cook for 8 minutes, turning once, until " +
                    "the outside is opaque.",
            ),
            step(
                "Fold in the rice, then pour in 875 ml water. Taste the water and adjust the salt. " +
                    "Bring to a rolling boil.",
            ),
            step(
                "Cover tightly and cook on the lowest flame for 20 minutes. Do not open the lid " +
                    "during this time.",
                tip = "Seeraga samba absorbs more water than basmati; keep the 1 : 1.75 rice-to-water ratio.",
            ),
            step(
                "Rest for 10 minutes, then finish with mint and coriander. Serve with onion raita " +
                    "and a boiled egg on the side.",
            ),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with onion raita, a boiled egg and Ambur-style brinjal curry.",
    ),

    Recipe(
        id = "thalassery-biryani",
        name = "Thalassery Biryani",
        category = RecipeCategory.BIRYANI,
        region = "Thalassery, Kannur district, Kerala",
        description = "Malabar's own biryani, built on jeerakasala rice and a delicate, " +
            "fruit-and-nut rich masala. Unlike the heavier northern versions, it is layered with " +
            "fried cashews, raisins and a whisper of saffron, and served with date pickle.",
        prepTimeMinutes = 30,
        cookTimeMinutes = 40,
        servings = 6,
        spiceLevel = SpiceLevel.MEDIUM,
        diet = Diet.NON_VEGETARIAN,
        alsoKnownAs = listOf("Thalassery biriyani", "Malabar biryani"),
        mealTime = MealTime.LUNCH,
        imageUrl = bundledDrawableUri("thalassery_biryani"),
        ingredients = listOf(
            g(500.0, "jeerakasala or khaima rice"),
            g(1000.0, "chicken, bone-in, cut into 8 pieces"),
            g(250.0, "onion, thinly sliced"),
            g(100.0, "tomato, chopped"),
            g(150.0, "curd, whisked"),
            tbsp(3.0, "ginger-garlic paste"),
            tbsp(2.0, "biryani masala"),
            tsp(0.5, "ground turmeric"),
            tsp(1.0, "red chilli powder"),
            g(100.0, "ghee"),
            g(50.0, "cashew nuts"),
            g(30.0, "raisins"),
            tbsp(2.0, "mint leaves"),
            tbsp(2.0, "coriander leaves"),
            tbsp(2.0, "lemon juice"),
            tsp(1.0, "fennel seeds"),
            pc(4.0, "green cardamom pods"),
            pc(2.0, "bay leaves"),
            tsp(1.5, "salt"),
            g(0.5, "saffron"),
            ml(60.0, "warm milk"),
            ml(700.0, "water"),
        ),
        steps = listOf(
            step("Rinse the rice and soak it for 20 minutes. Drain."),
            step(
                "Heat half the ghee and fry the cashews and raisins until the raisins plump. " +
                    "Remove and set aside.",
            ),
            step(
                "In the same ghee, fry the onions until deep golden. Set aside half for the layers.",
            ),
            step(
                "Add the ginger-garlic paste, tomato, biryani masala, turmeric, chilli powder and " +
                    "fennel to the pot. Cook for 3 minutes, then add the chicken, curd, salt and " +
                    "lemon juice. Cover and cook for 15 minutes.",
            ),
            step(
                "Meanwhile, parboil the rice in 700 ml salted water with the cardamom and bay " +
                    "leaves for 8 minutes, until 70 per cent cooked. Drain.",
            ),
            step(
                "Layer the chicken and rice in a heavy pot. Top with the fried onions, cashews, " +
                    "raisins, mint and coriander. Pour over the saffron milk and dot with the " +
                    "remaining ghee.",
            ),
            step(
                "Seal and cook on low heat for 20 minutes, then rest for 10 minutes before opening.",
                tip = "A tight seal is essential; the rice should finish cooking in the chicken's steam.",
            ),
            step("Serve with date chammanthi and a simple onion raita."),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with date chammanthi (sweet date pickle) and onion raita.",
    ),
)
