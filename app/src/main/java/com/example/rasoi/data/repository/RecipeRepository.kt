package com.example.rasoi.data.repository

import com.example.rasoi.data.local.SavedRecipeDao
import com.example.rasoi.data.model.Recipe
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.Locale

interface RecipeRepository {
    fun allRecipes(): List<Recipe>

    /** Bundled catalogue plus any user-created recipes stored in Room. */
    fun observeAllRecipes(): Flow<List<Recipe>>

    fun isBundled(recipeId: String): Boolean

    /** Saved snapshot first, bundled catalogue as the fallback. */
    fun observeRecipe(recipeId: String): Flow<Recipe?>

    fun observeSavedRecipes(): Flow<List<Recipe>>

    fun observeIsSaved(recipeId: String): Flow<Boolean>

    suspend fun getRecipe(recipeId: String): Recipe?

    suspend fun setSaved(recipeId: String, saved: Boolean)

    /** Returns the new saved state: true when saved, false when removed. */
    suspend fun toggleSave(recipeId: String): Boolean

    /** Persists a user-created recipe in Room and returns the saved copy with its assigned ID. */
    suspend fun addCustomRecipe(recipe: Recipe): Recipe

    suspend fun removeRecipe(recipeId: String)
}

class OfflineFirstRecipeRepository(
    private val dao: SavedRecipeDao,
    private val catalog: RecipeCatalog,
    private val now: () -> Long = System::currentTimeMillis,
) : RecipeRepository {

    /**
     * Saves and removals are serialised so a fast double tap cannot write two
     * snapshots, or read a half-written recipe while a save is in flight.
     */
    private val writeMutex = Mutex()

    override fun allRecipes(): List<Recipe> = catalog.all()

    override fun observeAllRecipes(): Flow<List<Recipe>> =
        dao.observeSavedRecipes().map { records ->
            val customRecipes = records
                .map { it.toRecipe() }
                .filter { catalog.find(it.id) == null }
            customRecipes + catalog.all()
        }

    override fun isBundled(recipeId: String): Boolean = catalog.find(recipeId) != null

    override fun observeRecipe(recipeId: String): Flow<Recipe?> =
        dao.observeSavedRecipe(recipeId).map { saved ->
            saved?.toRecipe() ?: catalog.find(recipeId)
        }

    override fun observeSavedRecipes(): Flow<List<Recipe>> =
        dao.observeSavedRecipes().map { records -> records.map { it.toRecipe() } }

    override fun observeIsSaved(recipeId: String): Flow<Boolean> =
        dao.observeIsSaved(recipeId)

    override suspend fun getRecipe(recipeId: String): Recipe? =
        dao.getSavedRecipe(recipeId)?.toRecipe() ?: catalog.find(recipeId)

    override suspend fun setSaved(recipeId: String, saved: Boolean) {
        writeMutex.withLock {
            val currentlySaved = dao.getSavedRecipe(recipeId) != null
            when {
                saved && !currentlySaved -> {
                    val recipe = catalog.find(recipeId)
                        ?: dao.getSavedRecipe(recipeId)?.toRecipe()
                        ?: error("Cannot save unknown recipe: $recipeId")
                    dao.saveRecipe(recipe.toSavedRecord(now()))
                }
                !saved && currentlySaved -> dao.deleteRecipe(recipeId)
            }
        }
    }

    override suspend fun toggleSave(recipeId: String): Boolean = writeMutex.withLock {
        val saved = dao.getSavedRecipe(recipeId)
        if (saved != null) {
            dao.deleteRecipe(recipeId)
            false
        } else {
            val recipe = catalog.find(recipeId)
                ?: error("Cannot save unknown recipe: $recipeId")
            dao.saveRecipe(recipe.toSavedRecord(now()))
            true
        }
    }

    override suspend fun addCustomRecipe(recipe: Recipe): Recipe = writeMutex.withLock {
        val baseId = recipe.id.ifBlank { slugifyRecipeId(recipe.name) }
        val uniqueId = generateUniqueId(baseId)
        val normalized = recipe.copy(id = uniqueId)
        dao.saveRecipe(normalized.toSavedRecord(now()))
        normalized
    }

    override suspend fun removeRecipe(recipeId: String) {
        writeMutex.withLock { dao.deleteRecipe(recipeId) }
    }

    private suspend fun generateUniqueId(baseId: String): String {
        val root = baseId.ifBlank { "custom-recipe" }
        var candidate = root
        var suffix = 2
        while (catalog.find(candidate) != null || dao.getSavedRecipe(candidate) != null) {
            candidate = "$root-$suffix"
            suffix++
        }
        return candidate
    }
}

internal fun slugifyRecipeId(name: String): String =
    name.lowercase(Locale.ROOT)
        .replace(Regex("[^a-z0-9]+"), "-")
        .trim('-')
        .ifBlank { "custom-recipe" }
