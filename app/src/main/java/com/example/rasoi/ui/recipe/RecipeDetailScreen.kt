package com.example.rasoi.ui.recipe

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.VideocamOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.rasoi.data.model.Recipe
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.model.formatDuration
import com.example.rasoi.data.repository.RecipeRepository
import com.example.rasoi.util.YoutubeUrls

/** Exact copy required by the brief when a recipe has no tutorial link. */
const val NO_TUTORIAL_TEXT = "No tutorial currently available."

@Composable
fun RecipeDetailRoute(
    repository: RecipeRepository,
    recipeId: String,
    onBack: () -> Unit,
    onWatchTutorial: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val viewModel: RecipeDetailViewModel = viewModel(
        key = "recipe-detail-$recipeId",
        factory = RecipeDetailViewModel.factory(repository, recipeId),
    )
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.isDeleted) {
        if (state.isDeleted) {
            onBack()
        }
    }

    LaunchedEffect(state.errorMessage) {
        val message = state.errorMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.onErrorConsumed()
        }
    }

    RecipeDetailScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onBack = onBack,
        onToggleSave = viewModel::toggleSave,
        onDeleteCustomRecipe = viewModel::deleteCustomRecipe,
        onWatchTutorial = onWatchTutorial,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    state: RecipeDetailUiState,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onToggleSave: () -> Unit,
    onDeleteCustomRecipe: () -> Unit,
    onWatchTutorial: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete custom recipe?") },
            text = {
                Text("This will permanently remove \"${state.recipe?.name}\" from this device.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDeleteCustomRecipe()
                    },
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            },
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(state.recipe?.category?.label ?: "Recipe") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                },
                actions = {
                    if (state.isCustom && state.recipe != null) {
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(
                                imageVector = Icons.Outlined.Delete,
                                contentDescription = "Delete custom recipe",
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                ),
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        when {
            state.isLoading -> LoadingState(Modifier.padding(innerPadding))

            state.recipe == null -> MissingRecipeState(
                modifier = Modifier.padding(innerPadding),
                onBack = onBack,
            )

            else -> RecipeContent(
                recipe = state.recipe,
                isSaved = state.isSaved,
                isCustom = state.isCustom,
                isUpdatingSave = state.isUpdatingSave,
                onToggleSave = onToggleSave,
                onRequestDelete = { showDeleteDialog = true },
                onWatchTutorial = onWatchTutorial,
                modifier = Modifier.padding(innerPadding),
            )
        }
    }
}

@Composable
private fun RecipeContent(
    recipe: Recipe,
    isSaved: Boolean,
    isCustom: Boolean,
    isUpdatingSave: Boolean,
    onToggleSave: () -> Unit,
    onRequestDelete: () -> Unit,
    onWatchTutorial: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Ticks reset whenever a different recipe is opened.
    val checkedIngredients = remember(recipe.id) { mutableStateMapOf<Int, Boolean>() }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 32.dp),
    ) {
        item(key = "header") {
            RecipeHeader(
                recipe = recipe,
                isSaved = isSaved,
                isCustom = isCustom,
                isUpdatingSave = isUpdatingSave,
                onToggleSave = onToggleSave,
                onRequestDelete = onRequestDelete,
            )
        }
        item(key = "timing") { TimingCard(recipe) }
        item(key = "tutorial") { TutorialSection(recipe.youtubeUrl, onWatchTutorial) }
        item(key = "ingredients-title") {
            SectionTitle(
                title = "Ingredients",
                subtitle = "Serves ${recipe.servings} • metric measures, 1 cup = 240 ml",
            )
        }
        itemsIndexed(recipe.ingredients) { index, ingredient ->
            IngredientRow(
                ingredient = ingredient,
                checked = checkedIngredients[index] == true,
                onCheckedChange = { checked -> checkedIngredients[index] = checked },
            )
        }
        item(key = "method-title") { SectionTitle("Method") }
        itemsIndexed(recipe.steps) { index, step -> StepRow(index, step) }
        recipe.servingSuggestion?.let { suggestion ->
            item(key = "serving") { ServingSuggestionCard(suggestion) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RecipeHeader(
    recipe: Recipe,
    isSaved: Boolean,
    isCustom: Boolean,
    isUpdatingSave: Boolean,
    onToggleSave: () -> Unit,
    onRequestDelete: () -> Unit,
) {
    val spiceContainer = if (recipe.spiceLevel == SpiceLevel.HOT) {
        MaterialTheme.colorScheme.errorContainer
    } else {
        MaterialTheme.colorScheme.tertiaryContainer
    }
    val spiceContent = if (recipe.spiceLevel == SpiceLevel.HOT) {
        MaterialTheme.colorScheme.onErrorContainer
    } else {
        MaterialTheme.colorScheme.onTertiaryContainer
    }

    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 4.dp),
    ) {
        if (!recipe.imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = recipe.imageUrl,
                contentDescription = recipe.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 10f)
                    .clip(RoundedCornerShape(18.dp)),
            )
            Spacer(Modifier.height(14.dp))
        }
        Text(
            text = recipe.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.Place,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = recipe.region,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
            )
        }
        if (recipe.alsoKnownAs.isNotEmpty()) {
            Spacer(Modifier.height(3.dp))
            Text(
                text = "Also known as ${recipe.alsoKnownAs.joinToString()}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Spacer(Modifier.height(12.dp))
        Text(
            text = recipe.description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 24.sp,
        )
        Spacer(Modifier.height(14.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            InfoPill(
                text = recipe.mealTime.label,
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            InfoPill(text = recipe.category.label)
            InfoPill(text = recipe.diet.label)
            InfoPill(
                text = "${recipe.spiceLevel.label} spice",
                containerColor = spiceContainer,
                contentColor = spiceContent,
            )
        }
        Spacer(Modifier.height(16.dp))
        if (isCustom) {
            OutlinedButton(
                onClick = onRequestDelete,
                enabled = !isUpdatingSave,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.error,
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text = "Delete your custom recipe",
                    color = MaterialTheme.colorScheme.error,
                )
            }
        } else {
            SaveButton(
                isSaved = isSaved,
                isUpdatingSave = isUpdatingSave,
                onToggleSave = onToggleSave,
            )
        }
    }
}

@Composable
private fun SaveButton(
    isSaved: Boolean,
    isUpdatingSave: Boolean,
    onToggleSave: () -> Unit,
) {
    FilledTonalButton(
        onClick = onToggleSave,
        enabled = !isUpdatingSave,
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp),
    ) {
        if (isUpdatingSave) {
            CircularProgressIndicator(
                modifier = Modifier.size(18.dp),
                strokeWidth = 2.dp,
                color = LocalContentColor.current,
            )
            Spacer(Modifier.width(10.dp))
            Text("Updating…")
        } else {
            Icon(
                imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(10.dp))
            Text(if (isSaved) "Saved offline" else "Save recipe offline")
        }
    }
}

@Composable
private fun TimingCard(recipe: Recipe) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth()) {
                TimingStat("Prep", recipe.prepTimeMinutes, Modifier.weight(1f))
                VerticalDivider(Modifier.height(36.dp))
                TimingStat("Cook", recipe.cookTimeMinutes, Modifier.weight(1f))
                VerticalDivider(Modifier.height(36.dp))
                TimingStat("Total", recipe.totalTimeMinutes, Modifier.weight(1f))
            }
            HorizontalDivider(Modifier.padding(vertical = 12.dp))
            Text(
                text = buildString {
                    append("Serves ${recipe.servings}")
                    recipe.yieldDescription?.let { append(" • $it") }
                },
                style = MaterialTheme.typography.titleSmall,
            )
        }
    }
}

@Composable
private fun TimingStat(label: String, minutes: Int, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = minutes.formatDuration(),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun TutorialSection(youtubeUrl: String?, onWatchTutorial: (String) -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
    ) {
        Text(
            text = "Video tutorial",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(8.dp))
        if (youtubeUrl.isNullOrBlank()) {
            NoTutorialCard()
        } else {
            TutorialCard(youtubeUrl = youtubeUrl, onWatchTutorial = onWatchTutorial)
        }
    }
}

@Composable
private fun NoTutorialCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.Outlined.VideocamOff,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = NO_TUTORIAL_TEXT,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun TutorialCard(youtubeUrl: String, onWatchTutorial: (String) -> Unit) {
    val videoId = remember(youtubeUrl) { YoutubeUrls.videoId(youtubeUrl) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onWatchTutorial(youtubeUrl) },
        shape = RoundedCornerShape(16.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f),
        ) {
            // Gradient placeholder sits behind the thumbnail so the layout still
            // looks intentional while the image loads or when offline.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF7F2B05), Color(0xFFD97706)),
                        ),
                    ),
            )
            if (videoId != null) {
                AsyncImage(
                    model = YoutubeUrls.thumbnailUrl(videoId),
                    contentDescription = "Thumbnail for the video tutorial",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            }
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.28f)),
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(56.dp),
                shape = CircleShape,
                color = Color.Black.copy(alpha = 0.55f),
                contentColor = Color.White,
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                    )
                }
            }
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(10.dp),
                shape = RoundedCornerShape(6.dp),
                color = Color.Black.copy(alpha = 0.65f),
                contentColor = Color.White,
            ) {
                Text(
                    text = "YouTube",
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    style = MaterialTheme.typography.labelSmall,
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Watch tutorial on YouTube",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleSmall,
            )
            Text(
                text = "Open",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun LoadingState(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun MissingRecipeState(modifier: Modifier = Modifier, onBack: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = "Recipe not found",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "This recipe may have been removed from the catalogue.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Go back") }
    }
}
