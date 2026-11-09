package com.example.rasoi.data.repository

import com.example.rasoi.data.catalog.SampleRecipes
import com.example.rasoi.data.model.Recipe

/**
 * Source of truth for the full catalogue. The saved-recipe snapshots live in
 * Room; this is the read-only bundled/scraped content.
 */
interface RecipeCatalog {
    fun all(): List<Recipe>
    fun find(id: String): Recipe?
}

class BundledRecipeCatalog : RecipeCatalog {
    override fun all(): List<Recipe> = SampleRecipes.all
    override fun find(id: String): Recipe? = SampleRecipes.find(id)
}
