package com.example.rasoi.data.catalog

import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory

/**
 * The bundled, fully offline recipe catalogue.
 *
 * Replace this object with a JSON asset parser (kotlinx.serialization) when the
 * catalogue moves to a CMS; the rest of the app only depends on [Recipe].
 */
object SampleRecipes {

    val all: List<Recipe> = dosaRecipes + biryaniRecipes + curryRecipes + flatbreadRecipes

    private val byId: Map<String, Recipe> = all.associateBy { it.id }

    fun find(id: String): Recipe? = byId[id]

    fun byCategory(): Map<RecipeCategory, List<Recipe>> =
        all.groupBy { it.category }

    val dosaCount: Int get() = all.count { it.category == RecipeCategory.DOSA }
}
