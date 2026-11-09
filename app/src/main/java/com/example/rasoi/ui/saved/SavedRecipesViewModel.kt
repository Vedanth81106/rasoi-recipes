package com.example.rasoi.ui.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.repository.RecipeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SavedRecipesUiState(
    val isLoading: Boolean = true,
    val recipes: List<Recipe> = emptyList(),
)

class SavedRecipesViewModel(
    private val repository: RecipeRepository,
) : ViewModel() {

    val uiState: StateFlow<SavedRecipesUiState> = repository.observeSavedRecipes()
        .map { recipes -> SavedRecipesUiState(isLoading = false, recipes = recipes) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SavedRecipesUiState(),
        )

    fun remove(recipeId: String) {
        viewModelScope.launch {
            runCatching { repository.removeRecipe(recipeId) }
        }
    }

    companion object {
        fun factory(repository: RecipeRepository): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { SavedRecipesViewModel(repository) }
            }
    }
}
