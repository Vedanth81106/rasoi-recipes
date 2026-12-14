package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.SpiceLevel

internal val flatbreadRecipes: List<Recipe> = listOf(
    Recipe(
        id = "makki-di-roti",
        name = "Makki di Roti",
        category = RecipeCategory.FLATBREAD,
        region = "Punjab",
        description = "A coarse maize-flour roti, patted by hand rather than rolled, and cooked " +
            "until charred at the edges. It is the winter partner to sarson ka saag, and a knob " +
            "of white butter on top is not optional in a Punjabi home.",
        prepTimeMinutes = 10,
        cookTimeMinutes = 20,
        servings = 4,
        yieldDescription = "8 rotis",
        spiceLevel = SpiceLevel.MILD,
        diet = Diet.VEGETARIAN,
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("makki_di_roti"),
        ingredients = listOf(
            g(250.0, "maize flour (makki atta)"),
            tbsp(2.0, "whole wheat flour, for binding"),
            tsp(0.5, "salt"),
            ml(150.0, "hot water"),
            tsp(4.0, "ghee, for cooking"),
        ),
        steps = listOf(
            step(
                "Mix the maize flour, wheat flour and salt. Pour in the hot water a little at a " +
                    "time and stir with a spoon until the flour clumps together.",
            ),
            step(
                "Knead into a firm, smooth dough while it is still warm. Cover and rest for 10 minutes.",
                tip = "Maize flour has no gluten; hot water and the small amount of wheat flour hold it together.",
            ),
            step("Divide into 8 equal balls."),
            step(
                "Flatten each ball between two sheets of wet muslin or a cut-open plastic bag, " +
                    "patting it into a 15 cm disc about 4 mm thick.",
            ),
            step(
                "Heat a tawa on medium-high. Cook the roti for 2 minutes, until the edges dry and " +
                    "the base is speckled, then flip.",
            ),
            step(
                "Cook the second side for 1 to 2 minutes, brush with ghee and press the edges so " +
                    "they crisp. Serve immediately with sarson ka saag and white butter.",
            ),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with sarson ka saag, white butter and a glass of lassi.",
    ),

    Recipe(
        id = "kerala-parotta",
        name = "Kerala Parotta",
        category = RecipeCategory.FLATBREAD,
        region = "Kerala",
        description = "A layered, flaky flatbread made by stretching dough until it is almost " +
            "transparent, then pleating and coiling it before frying. The crushing between the " +
            "palms at the end is what separates the layers into ribbons.",
        prepTimeMinutes = 20,
        cookTimeMinutes = 25,
        servings = 4,
        yieldDescription = "8 parottas",
        spiceLevel = SpiceLevel.MILD,
        diet = Diet.VEGETARIAN,
        alsoKnownAs = listOf("Kerala paratha", "Bevu parotta"),
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("kerala_parotta"),
        ingredients = listOf(
            g(300.0, "maida (refined flour)"),
            tsp(1.0, "salt"),
            tsp(1.0, "sugar"),
            tbsp(2.0, "sunflower oil, for the dough"),
            ml(170.0, "water"),
            ml(100.0, "sunflower oil, for smearing and cooking"),
        ),
        steps = listOf(
            step(
                "Mix the maida, salt and sugar. Add 2 tbsp oil and the water and knead for 10 " +
                    "minutes, until the dough is soft, elastic and slightly sticky.",
            ),
            step(
                "Coat the dough with oil, cover and rest for 2 hours at room temperature.",
                tip = "The rest is not optional: fully relaxed gluten is what lets you stretch the dough paper-thin.",
            ),
            step("Divide into 8 balls and keep them covered with oiled cling film."),
            step(
                "Roll each ball into a very thin, almost transparent circle, brushing generously " +
                    "with oil as you go.",
            ),
            step(
                "Pleat the circle like a fan, stretch it gently, then coil it into a spiral. " +
                    "Rest the coils for 15 minutes.",
            ),
            step(
                "Flatten each coil gently with your palm into a 15 cm disc. Do not press too hard " +
                    "or the layers will seal together.",
            ),
            step(
                "Cook on a hot tawa for 2 minutes on each side, drizzling oil around the edges, " +
                    "until golden and crisp. Crush each parotta between your palms and serve.",
            ),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with chicken curry, beef fry or a simple kadala curry.",
    ),

    Recipe(
        id = "luchi",
        name = "Luchi",
        category = RecipeCategory.FLATBREAD,
        region = "West Bengal",
        description = "A small, feather-light deep-fried maida bread that puffs into a ball. " +
            "Luchi is the Bengali Sunday-morning ritual, almost always paired with aloo dum or " +
            "cholar dal, and it is at its best eaten within minutes of leaving the kadai.",
        prepTimeMinutes = 15,
        cookTimeMinutes = 20,
        servings = 4,
        yieldDescription = "10 luchis",
        spiceLevel = SpiceLevel.MILD,
        diet = Diet.VEGETARIAN,
        mealTime = MealTime.BREAKFAST,
        imageUrl = bundledDrawableUri("luchi"),
        ingredients = listOf(
            g(250.0, "maida (refined flour)"),
            tsp(0.5, "salt"),
            g(30.0, "ghee"),
            ml(120.0, "water"),
            ml(500.0, "sunflower oil, for deep frying"),
        ),
        steps = listOf(
            step("Mix the maida and salt, then rub in the ghee until the flour looks sandy."),
            step(
                "Add the water a little at a time and knead into a firm, smooth dough. Cover and " +
                    "rest for 30 minutes.",
            ),
            step(
                "Divide into 10 balls and roll each into an 8 cm disc, about 3 mm thick. Keep the " +
                    "rolled luchis covered so they do not dry out.",
            ),
            step(
                "Heat the oil to 180 degrees Celsius. A small piece of dough should rise to the " +
                    "surface immediately.",
                tip = "If the oil is too hot the luchi browns before it puffs; if too cool it turns flat and greasy.",
            ),
            step(
                "Slide in one luchi and press it gently with a slotted spoon so it puffs. Flip " +
                    "after 20 seconds and fry for another 20 seconds, until pale golden.",
            ),
            step("Drain on paper and serve hot with aloo dum or cholar dal."),
        ),
        youtubeUrl = null,
        servingSuggestion = "Serve with spicy aloo dum or cholar dal, and a sweet mishti doi to finish.",
    ),
)
