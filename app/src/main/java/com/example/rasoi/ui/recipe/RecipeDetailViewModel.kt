package com.example.rasoi.ui.recipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RecipeDetailUiState(
    val isLoading: Boolean = true,
    val recipe: Recipe? = null,
    val isSaved: Boolean = false,
    val isCustom: Boolean = false,
    val isUpdatingSave: Boolean = false,
    val isDeleted: Boolean = false,
    val errorMessage: String? = null,
)

class RecipeDetailViewModel(
    private val repository: RecipeRepository,
    private val recipeId: String,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        RecipeDetailUiState(isCustom = !repository.isBundled(recipeId)),
    )
    val uiState: StateFlow<RecipeDetailUiState> = _uiState.asStateFlow()

    init {
        observeRecipe()
        observeSavedState()
    }

    /**
     * Observes Room first (a saved offline snapshot) and falls back to the
     * bundled catalogue. Because Room re-emits after a save, the screen keeps
     * working even if the recipe is removed from the catalogue later.
     */
    private fun observeRecipe() {
        viewModelScope.launch {
            repository.observeRecipe(recipeId)
                .catch {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = "Could not load this recipe. Please try again.",
                        )
                    }
                }
                .collect { recipe ->
                    _uiState.update { it.copy(isLoading = false, recipe = recipe) }
                }
        }
    }

    private fun observeSavedState() {
        viewModelScope.launch {
            repository.observeIsSaved(recipeId).collect { saved ->
                _uiState.update { it.copy(isSaved = saved) }
            }
        }
    }

    fun toggleSave() {
        val recipe = _uiState.value.recipe ?: return
        if (_uiState.value.isCustom || _uiState.value.isUpdatingSave) return

        viewModelScope.launch {
            _uiState.update { it.copy(isUpdatingSave = true) }
            val result = runCatching { repository.toggleSave(recipe.id) }
            _uiState.update {
                it.copy(
                    isUpdatingSave = false,
                    errorMessage = result.exceptionOrNull()?.let {
                        "Couldn't update your saved recipes. Please try again."
                    },
                )
            }
        }
    }

    fun deleteCustomRecipe() {
        val recipe = _uiState.value.recipe ?: return
        if (!_uiState.value.isCustom || _uiState.value.isUpdatingSave) return

        viewModelScope.launch {
            _uiState.update { it.copy(isUpdatingSave = true) }
            val result = runCatching { repository.removeRecipe(recipe.id) }
            _uiState.update {
                it.copy(
                    isUpdatingSave = false,
                    isDeleted = result.isSuccess,
                    errorMessage = result.exceptionOrNull()?.let {
                        "Couldn't delete this recipe. Please try again."
                    },
                )
            }
        }
    }

    fun onErrorConsumed() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    companion object {
        fun factory(repository: RecipeRepository, recipeId: String): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { RecipeDetailViewModel(repository, recipeId) }
            }
    }
}
