package com.example.rasoi.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
abstract class SavedRecipeDao {

    @Transaction
    @Query("SELECT * FROM saved_recipes ORDER BY savedAtEpochMillis DESC")
    abstract fun observeSavedRecipes(): Flow<List<SavedRecipeWithDetails>>

    /** Emits null when the recipe has not been saved, then the full offline snapshot. */
    @Transaction
    @Query("SELECT * FROM saved_recipes WHERE id = :recipeId")
    abstract fun observeSavedRecipe(recipeId: String): Flow<SavedRecipeWithDetails?>

    @Transaction
    @Query("SELECT * FROM saved_recipes WHERE id = :recipeId")
    abstract suspend fun getSavedRecipe(recipeId: String): SavedRecipeWithDetails?

    @Query("SELECT EXISTS(SELECT 1 FROM saved_recipes WHERE id = :recipeId)")
    abstract fun observeIsSaved(recipeId: String): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun upsertRecipe(recipe: SavedRecipeEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insertIngredients(ingredients: List<SavedIngredientEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    abstract suspend fun insertSteps(steps: List<SavedStepEntity>)

    @Query("DELETE FROM saved_ingredients WHERE recipeId = :recipeId")
    abstract suspend fun deleteIngredientsFor(recipeId: String)

    @Query("DELETE FROM saved_steps WHERE recipeId = :recipeId")
    abstract suspend fun deleteStepsFor(recipeId: String)

    @Query("DELETE FROM saved_recipes WHERE id = :recipeId")
    abstract suspend fun deleteRecipe(recipeId: String)

    /**
     * Writes the parent and both child tables in a single transaction. Re-saving
     * an edited recipe replaces its previous snapshot instead of duplicating rows.
     */
    @Transaction
    open suspend fun saveRecipe(details: SavedRecipeWithDetails) {
        val recipeId = details.recipe.id
        deleteIngredientsFor(recipeId)
        deleteStepsFor(recipeId)
        upsertRecipe(details.recipe)
        insertIngredients(details.ingredients)
        insertSteps(details.steps)
    }
}
