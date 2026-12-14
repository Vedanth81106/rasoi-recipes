package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Ingredient
import com.example.rasoi.data.model.MeasureUnit
import com.example.rasoi.data.model.RecipeStep

// Tiny builders keep the sample data readable and, more importantly, make the
// metric units explicit at every call site.

internal fun g(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.GRAM, item, note)

internal fun ml(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.MILLILITRE, item, note)

internal fun tsp(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.TEASPOON, item, note)

internal fun tbsp(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.TABLESPOON, item, note)

internal fun cup(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.CUP, item, note)

internal fun pc(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.PIECE, item, note)

internal fun bunch(quantity: Double, item: String, note: String? = null) =
    Ingredient(quantity, MeasureUnit.BUNCH, item, note)

internal fun step(instruction: String, tip: String? = null) = RecipeStep(instruction, tip)

internal fun bundledDrawableUri(name: String): String =
    "android.resource://com.example.rasoi/drawable/$name"
