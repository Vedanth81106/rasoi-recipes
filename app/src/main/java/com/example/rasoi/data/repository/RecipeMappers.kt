package com.example.rasoi.data.repository

import com.example.rasoi.data.local.SavedIngredientEntity
import com.example.rasoi.data.local.SavedRecipeEntity
import com.example.rasoi.data.local.SavedRecipeWithDetails
import com.example.rasoi.data.local.SavedStepEntity
import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.Ingredient
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.MeasureUnit
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.RecipeStep
import com.example.rasoi.data.model.SpiceLevel

/** Enum-safe separator for the small string lists stored on the parent row. */
const val SAVED_LIST_SEPARATOR = "\u001F"

fun Recipe.toSavedRecord(savedAtEpochMillis: Long): SavedRecipeWithDetails =
    SavedRecipeWithDetails(
        recipe = SavedRecipeEntity(
            id = id,
            name = name,
            category = category.name,
            region = region,
            description = description,
            prepTimeMinutes = prepTimeMinutes,
            cookTimeMinutes = cookTimeMinutes,
            servings = servings,
            yieldDescription = yieldDescription,
            spiceLevel = spiceLevel.name,
            diet = diet.name,
            alsoKnownAs = alsoKnownAs.joinToString(SAVED_LIST_SEPARATOR),
            servingSuggestion = servingSuggestion,
            youtubeUrl = youtubeUrl,
            savedAtEpochMillis = savedAtEpochMillis,
            mealTime = mealTime.name,
            imageUrl = imageUrl,
        ),
        ingredients = ingredients.mapIndexed { index, ingredient ->
            SavedIngredientEntity(
                recipeId = id,
                position = index,
                quantity = ingredient.quantity,
                unit = ingredient.unit.name,
                item = ingredient.item,
                note = ingredient.note,
            )
        },
        steps = steps.mapIndexed { index, step ->
            SavedStepEntity(
                recipeId = id,
                position = index,
                instruction = step.instruction,
                tip = step.tip,
            )
        },
    )

fun SavedRecipeWithDetails.toRecipe(): Recipe = Recipe(
    id = recipe.id,
    name = recipe.name,
    category = recipe.category.toEnumOrDefault(RecipeCategory.DOSA),
    region = recipe.region,
    description = recipe.description,
    prepTimeMinutes = recipe.prepTimeMinutes,
    cookTimeMinutes = recipe.cookTimeMinutes,
    servings = recipe.servings,
    yieldDescription = recipe.yieldDescription,
    spiceLevel = recipe.spiceLevel.toEnumOrDefault(SpiceLevel.MEDIUM),
    diet = recipe.diet.toEnumOrDefault(Diet.VEGETARIAN),
    ingredients = ingredients
        .sortedBy { it.position }
        .map { Ingredient(it.quantity, it.unit.toMeasureUnit(), it.item, it.note) },
    steps = steps
        .sortedBy { it.position }
        .map { RecipeStep(it.instruction, it.tip) },
    youtubeUrl = recipe.youtubeUrl,
    alsoKnownAs = recipe.alsoKnownAs.decodeList(),
    servingSuggestion = recipe.servingSuggestion,
    mealTime = recipe.mealTime.toEnumOrDefault(MealTime.BREAKFAST),
    imageUrl = recipe.imageUrl,
)

private inline fun <reified T : Enum<T>> String.toEnumOrDefault(default: T): T =
    runCatching { enumValueOf<T>(this) }.getOrDefault(default)

private fun String.toMeasureUnit(): MeasureUnit =
    MeasureUnit.entries.firstOrNull { it.name == this } ?: MeasureUnit.PIECE

private fun String.decodeList(): List<String> =
    if (isBlank()) emptyList()
    else split(SAVED_LIST_SEPARATOR).filter { it.isNotBlank() }
