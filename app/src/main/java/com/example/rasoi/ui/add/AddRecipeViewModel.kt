package com.example.rasoi.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.Ingredient
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.MeasureUnit
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.RecipeStep
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class IngredientDraft(
    val id: Int,
    val quantity: String = "",
    val unit: MeasureUnit = MeasureUnit.GRAM,
    val item: String = "",
    val note: String = "",
)

data class StepDraft(
    val id: Int,
    val instruction: String = "",
    val tip: String = "",
)

data class AddRecipeUiState(
    val name: String = "",
    val region: String = "",
    val description: String = "",
    val mealTime: MealTime = MealTime.BREAKFAST,
    val category: RecipeCategory = RecipeCategory.CURRY,
    val diet: Diet = Diet.VEGETARIAN,
    val spiceLevel: SpiceLevel = SpiceLevel.MEDIUM,
    val prepTimeMinutes: String = "15",
    val cookTimeMinutes: String = "25",
    val servings: String = "4",
    val imageUrl: String = "",
    val youtubeUrl: String = "",
    val servingSuggestion: String = "",
    val ingredients: List<IngredientDraft> = listOf(IngredientDraft(id = 0)),
    val steps: List<StepDraft> = listOf(StepDraft(id = 0)),
    val isSaving: Boolean = false,
    val validationError: String? = null,
    val savedRecipeId: String? = null,
)

class AddRecipeViewModel(
    private val repository: RecipeRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddRecipeUiState())
    val uiState: StateFlow<AddRecipeUiState> = _uiState.asStateFlow()

    private var nextIngredientId = 1
    private var nextStepId = 1

    fun onNameChange(value: String) = updateState { copy(name = value) }
    fun onRegionChange(value: String) = updateState { copy(region = value) }
    fun onDescriptionChange(value: String) = updateState { copy(description = value) }
    fun onMealTimeChange(value: MealTime) = updateState { copy(mealTime = value) }
    fun onCategoryChange(value: RecipeCategory) = updateState { copy(category = value) }
    fun onDietChange(value: Diet) = updateState { copy(diet = value) }
    fun onSpiceLevelChange(value: SpiceLevel) = updateState { copy(spiceLevel = value) }
    fun onPrepTimeChange(value: String) = updateState {
        copy(prepTimeMinutes = value.filter { it.isDigit() })
    }

    fun onCookTimeChange(value: String) = updateState {
        copy(cookTimeMinutes = value.filter { it.isDigit() })
    }

    fun onServingsChange(value: String) = updateState {
        copy(servings = value.filter { it.isDigit() })
    }

    fun onImageUrlChange(value: String) = updateState { copy(imageUrl = value) }
    fun onYoutubeUrlChange(value: String) = updateState { copy(youtubeUrl = value) }
    fun onServingSuggestionChange(value: String) = updateState { copy(servingSuggestion = value) }

    fun addIngredient() {
        val draft = IngredientDraft(id = nextIngredientId++)
        updateState { copy(ingredients = ingredients + draft) }
    }

    fun removeIngredient(id: Int) {
        updateState {
            if (ingredients.size <= 1) this
            else copy(ingredients = ingredients.filterNot { it.id == id })
        }
    }

    fun updateIngredient(
        id: Int,
        quantity: String? = null,
        unit: MeasureUnit? = null,
        item: String? = null,
        note: String? = null,
    ) {
        updateState {
            copy(
                ingredients = ingredients.map { draft ->
                    if (draft.id != id) draft
                    else draft.copy(
                        quantity = quantity ?: draft.quantity,
                        unit = unit ?: draft.unit,
                        item = item ?: draft.item,
                        note = note ?: draft.note,
                    )
                },
            )
        }
    }

    fun addStep() {
        val draft = StepDraft(id = nextStepId++)
        updateState { copy(steps = steps + draft) }
    }

    fun removeStep(id: Int) {
        updateState {
            if (steps.size <= 1) this
            else copy(steps = steps.filterNot { it.id == id })
        }
    }

    fun updateStep(
        id: Int,
        instruction: String? = null,
        tip: String? = null,
    ) {
        updateState {
            copy(
                steps = steps.map { draft ->
                    if (draft.id != id) draft
                    else draft.copy(
                        instruction = instruction ?: draft.instruction,
                        tip = tip ?: draft.tip,
                    )
                },
            )
        }
    }

    fun saveRecipe() {
        val state = _uiState.value
        if (state.isSaving) return

        val name = state.name.trim()
        val region = state.region.trim()
        val description = state.description.trim()
        val prepMinutes = state.prepTimeMinutes.toIntOrNull()
        val cookMinutes = state.cookTimeMinutes.toIntOrNull()
        val servings = state.servings.toIntOrNull()

        val parsedIngredients = state.ingredients.mapNotNull { draft ->
            val itemName = draft.item.trim()
            if (itemName.isBlank()) return@mapNotNull null
            val qty = draft.quantity.trim().takeIf { it.isNotEmpty() }?.toDoubleOrNull()
            if (draft.quantity.isNotBlank() && qty == null) {
                _uiState.update {
                    it.copy(validationError = "Enter a valid number for \"${itemName}\" quantity.")
                }
                return
            }
            Ingredient(
                quantity = qty,
                unit = draft.unit,
                item = itemName,
                note = draft.note.trim().takeIf { it.isNotEmpty() },
            )
        }

        val parsedSteps = state.steps.mapNotNull { draft ->
            val instruction = draft.instruction.trim()
            if (instruction.isBlank()) return@mapNotNull null
            RecipeStep(
                instruction = instruction,
                tip = draft.tip.trim().takeIf { it.isNotEmpty() },
            )
        }

        val error = when {
            name.isEmpty() -> "Enter a dish name."
            region.isEmpty() -> "Enter the dish's region or origin."
            description.isEmpty() -> "Enter a short description of the dish."
            prepMinutes == null || prepMinutes < 0 -> "Enter a valid prep time in minutes."
            cookMinutes == null || cookMinutes <= 0 -> "Enter a cook time greater than 0 minutes."
            servings == null || servings <= 0 -> "Enter servings greater than 0."
            parsedIngredients.isEmpty() -> "Add at least one ingredient."
            parsedSteps.isEmpty() -> "Add at least one preparation step."
            else -> null
        }

        if (error != null) {
            _uiState.update { it.copy(validationError = error) }
            return
        }

        val recipe = Recipe(
            id = "",
            name = name,
            category = state.category,
            region = region,
            description = description,
            prepTimeMinutes = prepMinutes!!,
            cookTimeMinutes = cookMinutes!!,
            servings = servings!!,
            spiceLevel = state.spiceLevel,
            diet = state.diet,
            ingredients = parsedIngredients,
            steps = parsedSteps,
            youtubeUrl = state.youtubeUrl.trim().takeIf { it.isNotEmpty() },
            servingSuggestion = state.servingSuggestion.trim().takeIf { it.isNotEmpty() },
            mealTime = state.mealTime,
            imageUrl = state.imageUrl.trim().takeIf { it.isNotEmpty() },
        )

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, validationError = null) }
            val result = runCatching { repository.addCustomRecipe(recipe) }
            _uiState.update { current ->
                result.fold(
                    onSuccess = { saved ->
                        current.copy(isSaving = false, savedRecipeId = saved.id)
                    },
                    onFailure = {
                        current.copy(
                            isSaving = false,
                            validationError = "Couldn't save your recipe. Please try again.",
                        )
                    },
                )
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(validationError = null) }
    }

    private inline fun updateState(transform: AddRecipeUiState.() -> AddRecipeUiState) {
        _uiState.update { it.transform().copy(validationError = null) }
    }

    companion object {
        fun factory(repository: RecipeRepository): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { AddRecipeViewModel(repository) }
            }
    }
}
