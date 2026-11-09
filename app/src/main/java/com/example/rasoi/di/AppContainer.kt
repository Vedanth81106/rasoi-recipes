package com.example.rasoi.di

import android.content.Context
import com.example.rasoi.data.local.RasoiDatabase
import com.example.rasoi.data.repository.BundledRecipeCatalog
import com.example.rasoi.data.repository.OfflineFirstRecipeRepository
import com.example.rasoi.data.repository.RecipeRepository

/**
 * Minimal manual DI. Swap for Hilt (or Koin) when the app grows; the only
 * public dependency the UI needs is [recipeRepository].
 */
class AppContainer(context: Context) {

    private val database by lazy { RasoiDatabase.getInstance(context) }

    val recipeRepository: RecipeRepository by lazy {
        OfflineFirstRecipeRepository(
            dao = database.savedRecipeDao(),
            catalog = BundledRecipeCatalog(),
        )
    }
}
