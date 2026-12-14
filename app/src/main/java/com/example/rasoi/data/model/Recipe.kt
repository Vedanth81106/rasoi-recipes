package com.example.rasoi.data.model

import java.util.Locale
import kotlin.math.abs

/**
 * Broad family a dish belongs to. The real regional detail lives on [Recipe.region]
 * and in the recipe list itself (e.g. five distinct dosa traditions).
 */
enum class RecipeCategory(val label: String) {
    DOSA("Dosas"),
    BIRYANI("Biryanis"),
    CURRY("Curries"),
    FLATBREAD("Flatbreads"),
}

/** When during the day this dish is traditionally eaten. */
enum class MealTime(val label: String) {
    BREAKFAST("Breakfast"),
    LUNCH("Lunch"),
    DINNER("Dinner"),
}

enum class SpiceLevel(val label: String) {
    MILD("Mild"),
    MEDIUM("Medium"),
    HOT("Hot"),
}

enum class Diet(val label: String) {
    VEGETARIAN("Vegetarian"),
    NON_VEGETARIAN("Non-vegetarian"),
    EGGETARIAN("Eggitarian"),
}

/**
 * Units are metric-first. Small aromatics use kitchen spoons because that is how
 * Indian home cooks actually measure them; 1 tsp = 5 ml, 1 tbsp = 15 ml,
 * 1 cup = 240 ml.
 */
enum class MeasureUnit(val symbol: String) {
    GRAM("g"),
    MILLILITRE("ml"),
    TEASPOON("tsp"),
    TABLESPOON("tbsp"),
    CUP("cup"),
    PIECE(""),
    BUNCH("bunch"),
    PINCH("pinch"),
}

data class Ingredient(
    val quantity: Double? = null,
    val unit: MeasureUnit = MeasureUnit.PIECE,
    val item: String,
    val note: String? = null,
) {
    /** "300 g idli rice", "1½ tsp salt", "2 medium onions (300 g)", "salt, to taste". */
    fun display(): String = buildString {
        if (quantity != null) {
            append(quantity.asKitchenQuantity())
            if (unit.symbol.isNotEmpty()) {
                append(' ')
                append(unit.symbol)
            }
            append(' ')
        }
        append(item)
        if (!note.isNullOrBlank()) append(" ($note)")
    }
}

data class RecipeStep(
    val instruction: String,
    val tip: String? = null,
)

data class Recipe(
    val id: String,
    val name: String,
    val category: RecipeCategory,
    /** Hyper-local origin, e.g. "Davanagere, Karnataka" or "Ambur, Tamil Nadu". */
    val region: String,
    val description: String,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val yieldDescription: String? = null,
    val spiceLevel: SpiceLevel = SpiceLevel.MEDIUM,
    val diet: Diet = Diet.VEGETARIAN,
    val ingredients: List<Ingredient>,
    val steps: List<RecipeStep>,
    /** Optional: a specific video URL. Blank or null means "not available". */
    val youtubeUrl: String? = null,
    val alsoKnownAs: List<String> = emptyList(),
    val servingSuggestion: String? = null,
    /** When this dish is traditionally eaten. */
    val mealTime: MealTime = MealTime.BREAKFAST,
    /**
     * A publicly accessible image URL for this dish (Wikimedia Commons or similar).
     * Null means no image is available; the UI should show a placeholder.
     */
    val imageUrl: String? = null,
) {
    val totalTimeMinutes: Int get() = prepTimeMinutes + cookTimeMinutes
    val hasTutorial: Boolean get() = !youtubeUrl.isNullOrBlank()
}

/** 95 -> "1 h 35 min", 40 -> "40 min", 120 -> "2 h". */
fun Int.formatDuration(): String = when {
    this < 60 -> "$this min"
    this % 60 == 0 -> "${this / 60} h"
    else -> "${this / 60} h ${this % 60} min"
}

/** 1.5 -> "1½", 0.25 -> "¼", 2.0 -> "2", 0.1 -> "0.1". */
fun Double.asKitchenQuantity(): String {
    val whole = toInt()
    val fraction = this - whole
    val glyph = when {
        fraction < 0.01 -> ""
        abs(fraction - 0.25) < 0.02 -> "¼"
        abs(fraction - 0.50) < 0.02 -> "½"
        abs(fraction - 0.75) < 0.02 -> "¾"
        abs(fraction - 1.0 / 3.0) < 0.02 -> "⅓"
        abs(fraction - 2.0 / 3.0) < 0.02 -> "⅔"
        else -> String.format(Locale.US, "%.1f", fraction).removePrefix("0")
    }
    return when {
        whole == 0 && glyph.isEmpty() -> "0"
        whole == 0 && glyph.startsWith(".") -> "0$glyph"
        whole == 0 -> glyph
        else -> "$whole$glyph"
    }
}
