package com.example.rasoi.data.local

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation

/**
 * The parent row of a saved recipe. Everything needed to render the recipe
 * offline is stored here or in the two child tables below, so the saved screen
 * never depends on the bundled catalogue or on the network.
 */
@Entity(tableName = "saved_recipes")
data class SavedRecipeEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val region: String,
    val description: String,
    val prepTimeMinutes: Int,
    val cookTimeMinutes: Int,
    val servings: Int,
    val yieldDescription: String?,
    val spiceLevel: String,
    val diet: String,
    /** Enum-safe list encoding, joined with SAVED_LIST_SEPARATOR in RecipeMappers.kt. */
    val alsoKnownAs: String,
    val servingSuggestion: String?,
    val youtubeUrl: String?,
    /** Sort key for the Saved screen, newest first. */
    val savedAtEpochMillis: Long,
    val mealTime: String,
    val imageUrl: String?,
)

@Entity(
    tableName = "saved_ingredients",
    foreignKeys = [
        ForeignKey(
            entity = SavedRecipeEntity::class,
            parentColumns = ["id"],
            childColumns = ["recipeId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index("recipeId"),
        Index(value = ["recipeId", "position"], unique = true),
    ],
)
data class SavedIngredientEntity(
    @PrimaryKey(autoGenerate = true) val rowId: Long = 0,
    val recipeId: String,
    val position: Int,
    val quantity: Double?,
    val unit: String,
    val item: String,
    val note: String?,
)

@Entity(
    tableName = "saved_steps",
    foreignKeys = [
        ForeignKey(
            entity = SavedRecipeEntity::class,
            parentColumns = ["id"],
            childColumns = ["recipeId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index("recipeId"),
        Index(value = ["recipeId", "position"], unique = true),
    ],
)
data class SavedStepEntity(
    @PrimaryKey(autoGenerate = true) val rowId: Long = 0,
    val recipeId: String,
    val position: Int,
    val instruction: String,
    val tip: String?,
)

/** Room fills [ingredients] and [steps] via the foreign keys; order is restored in the mapper. */
data class SavedRecipeWithDetails(
    @Embedded val recipe: SavedRecipeEntity,
    @Relation(parentColumn = "id", entityColumn = "recipeId")
    val ingredients: List<SavedIngredientEntity>,
    @Relation(parentColumn = "id", entityColumn = "recipeId")
    val steps: List<SavedStepEntity>,
)
