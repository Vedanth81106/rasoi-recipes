package com.example.rasoi.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rasoi.data.repository.RecipeRepository
import com.example.rasoi.ui.add.AddRecipeRoute
import com.example.rasoi.ui.home.HomeRoute
import com.example.rasoi.ui.recipe.RecipeDetailRoute
import com.example.rasoi.ui.saved.SavedRecipesRoute

object Routes {
    const val HOME = "home"
    const val SAVED = "saved"
    const val ADD_RECIPE = "add-recipe"
    const val RECIPE = "recipe/{recipeId}"

    fun recipe(recipeId: String): String = "recipe/${Uri.encode(recipeId)}"
}

@Composable
fun RasoiApp(repository: RecipeRepository, modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier,
    ) {
        composable(Routes.HOME) {
            HomeRoute(
                repository = repository,
                onRecipeClick = { recipe -> navController.navigate(Routes.recipe(recipe.id)) },
                onSavedClick = { navController.navigate(Routes.SAVED) },
                onAddRecipeClick = { navController.navigate(Routes.ADD_RECIPE) },
            )
        }

        composable(Routes.ADD_RECIPE) {
            AddRecipeRoute(
                repository = repository,
                onBack = { navController.popBackStack() },
                onRecipeSaved = { recipeId ->
                    navController.navigate(Routes.recipe(recipeId)) {
                        popUpTo(Routes.ADD_RECIPE) { inclusive = true }
                    }
                },
            )
        }

        composable(Routes.SAVED) {
            SavedRecipesRoute(
                repository = repository,
                onBack = { navController.popBackStack() },
                onRecipeClick = { recipeId ->
                    navController.navigate(Routes.recipe(recipeId))
                },
            )
        }

        composable(
            route = Routes.RECIPE,
            arguments = listOf(navArgument("recipeId") { type = NavType.StringType }),
        ) { entry ->
            val recipeId = entry.arguments?.getString("recipeId")
            if (recipeId != null) {
                RecipeDetailRoute(
                    repository = repository,
                    recipeId = recipeId,
                    onBack = { navController.popBackStack() },
                    onWatchTutorial = { url -> openExternalUrl(context, url) },
                )
            }
        }
    }
}

private fun openExternalUrl(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    runCatching { context.startActivity(intent) }
}
