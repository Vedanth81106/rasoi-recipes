package com.example.rasoi.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rasoi.data.model.Diet
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.MeasureUnit
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.SpiceLevel
import com.example.rasoi.data.repository.RecipeRepository

@Composable
fun AddRecipeRoute(
    repository: RecipeRepository,
    onBack: () -> Unit,
    onRecipeSaved: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val viewModel: AddRecipeViewModel = viewModel(
        factory = AddRecipeViewModel.factory(repository),
    )
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.savedRecipeId) {
        val id = state.savedRecipeId
        if (id != null) {
            onRecipeSaved(id)
        }
    }

    LaunchedEffect(state.validationError) {
        val message = state.validationError
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearError()
        }
    }

    AddRecipeScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onBack = onBack,
        onNameChange = viewModel::onNameChange,
        onRegionChange = viewModel::onRegionChange,
        onDescriptionChange = viewModel::onDescriptionChange,
        onMealTimeChange = viewModel::onMealTimeChange,
        onCategoryChange = viewModel::onCategoryChange,
        onDietChange = viewModel::onDietChange,
        onSpiceLevelChange = viewModel::onSpiceLevelChange,
        onPrepTimeChange = viewModel::onPrepTimeChange,
        onCookTimeChange = viewModel::onCookTimeChange,
        onServingsChange = viewModel::onServingsChange,
        onImageUrlChange = viewModel::onImageUrlChange,
        onYoutubeUrlChange = viewModel::onYoutubeUrlChange,
        onServingSuggestionChange = viewModel::onServingSuggestionChange,
        onAddIngredient = viewModel::addIngredient,
        onRemoveIngredient = viewModel::removeIngredient,
        onUpdateIngredient = viewModel::updateIngredient,
        onAddStep = viewModel::addStep,
        onRemoveStep = viewModel::removeStep,
        onUpdateStep = viewModel::updateStep,
        onSave = viewModel::saveRecipe,
        modifier = modifier,
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun AddRecipeScreen(
    state: AddRecipeUiState,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onNameChange: (String) -> Unit,
    onRegionChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onMealTimeChange: (MealTime) -> Unit,
    onCategoryChange: (RecipeCategory) -> Unit,
    onDietChange: (Diet) -> Unit,
    onSpiceLevelChange: (SpiceLevel) -> Unit,
    onPrepTimeChange: (String) -> Unit,
    onCookTimeChange: (String) -> Unit,
    onServingsChange: (String) -> Unit,
    onImageUrlChange: (String) -> Unit,
    onYoutubeUrlChange: (String) -> Unit,
    onServingSuggestionChange: (String) -> Unit,
    onAddIngredient: () -> Unit,
    onRemoveIngredient: (Int) -> Unit,
    onUpdateIngredient: (Int, String?, MeasureUnit?, String?, String?) -> Unit,
    onAddStep: () -> Unit,
    onRemoveStep: (Int) -> Unit,
    onUpdateStep: (Int, String?, String?) -> Unit,
    onSave: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .imePadding(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Add recipe") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = onSave,
                        enabled = !state.isSaving,
                    ) {
                        Text("Save", fontWeight = FontWeight.SemiBold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                ),
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item(key = "basics-header") { SectionHeader("Dish details") }

            item(key = "name") {
                OutlinedTextField(
                    value = state.name,
                    onValueChange = onNameChange,
                    label = { Text("Dish name *") },
                    placeholder = { Text("e.g. Kanda Poha") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "region") {
                OutlinedTextField(
                    value = state.region,
                    onValueChange = onRegionChange,
                    label = { Text("Region / origin *") },
                    placeholder = { Text("e.g. Indore, Madhya Pradesh") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Words,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "description") {
                OutlinedTextField(
                    value = state.description,
                    onValueChange = onDescriptionChange,
                    label = { Text("Description *") },
                    placeholder = { Text("What makes this dish special?") },
                    minLines = 3,
                    maxLines = 5,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "meal-time") {
                ChipGroupLabel("Meal time")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    MealTime.entries.forEach { meal ->
                        FilterChip(
                            selected = state.mealTime == meal,
                            onClick = { onMealTimeChange(meal) },
                            label = { Text(meal.label) },
                        )
                    }
                }
            }

            item(key = "category") {
                ChipGroupLabel("Category")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    RecipeCategory.entries.forEach { cat ->
                        FilterChip(
                            selected = state.category == cat,
                            onClick = { onCategoryChange(cat) },
                            label = { Text(cat.label) },
                        )
                    }
                }
            }

            item(key = "diet-spice") {
                ChipGroupLabel("Diet & spice")
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Diet.entries.forEach { diet ->
                        FilterChip(
                            selected = state.diet == diet,
                            onClick = { onDietChange(diet) },
                            label = { Text(diet.label) },
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    SpiceLevel.entries.forEach { spice ->
                        FilterChip(
                            selected = state.spiceLevel == spice,
                            onClick = { onSpiceLevelChange(spice) },
                            label = { Text("${spice.label} spice") },
                        )
                    }
                }
            }

            item(key = "timings") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    OutlinedTextField(
                        value = state.prepTimeMinutes,
                        onValueChange = onPrepTimeChange,
                        label = { Text("Prep (min)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedTextField(
                        value = state.cookTimeMinutes,
                        onValueChange = onCookTimeChange,
                        label = { Text("Cook (min)") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedTextField(
                        value = state.servings,
                        onValueChange = onServingsChange,
                        label = { Text("Servings") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Next,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            item(key = "media-header") { SectionHeader("Links (optional)") }

            item(key = "image-url") {
                OutlinedTextField(
                    value = state.imageUrl,
                    onValueChange = onImageUrlChange,
                    label = { Text("Dish image URL") },
                    placeholder = { Text("https://...") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Uri,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "youtube-url") {
                OutlinedTextField(
                    value = state.youtubeUrl,
                    onValueChange = onYoutubeUrlChange,
                    label = { Text("YouTube tutorial URL") },
                    placeholder = { Text("https://www.youtube.com/watch?v=...") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Uri,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "ingredients-header") {
                SectionHeader("Ingredients *")
            }

            itemsIndexed(
                items = state.ingredients,
                key = { _, item -> "ing-${item.id}" },
            ) { index, draft ->
                IngredientDraftCard(
                    index = index,
                    draft = draft,
                    canRemove = state.ingredients.size > 1,
                    onUpdate = { qty, unit, item, note ->
                        onUpdateIngredient(draft.id, qty, unit, item, note)
                    },
                    onRemove = { onRemoveIngredient(draft.id) },
                )
            }

            item(key = "add-ingredient") {
                OutlinedButton(
                    onClick = onAddIngredient,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Add ingredient")
                }
            }

            item(key = "steps-header") {
                SectionHeader("Method *")
            }

            itemsIndexed(
                items = state.steps,
                key = { _, step -> "step-${step.id}" },
            ) { index, draft ->
                StepDraftCard(
                    index = index,
                    draft = draft,
                    canRemove = state.steps.size > 1,
                    onUpdate = { instruction, tip ->
                        onUpdateStep(draft.id, instruction, tip)
                    },
                    onRemove = { onRemoveStep(draft.id) },
                )
            }

            item(key = "add-step") {
                OutlinedButton(
                    onClick = onAddStep,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Add step")
                }
            }

            item(key = "serving-suggestion") {
                OutlinedTextField(
                    value = state.servingSuggestion,
                    onValueChange = onServingSuggestionChange,
                    label = { Text("Serving suggestion (optional)") },
                    placeholder = { Text("e.g. Serve hot with sev and a wedge of lime.") },
                    minLines = 2,
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            item(key = "save-button") {
                Spacer(Modifier.height(4.dp))
                Button(
                    onClick = onSave,
                    enabled = !state.isSaving,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                ) {
                    if (state.isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = LocalContentColor.current,
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Saving recipe…")
                    } else {
                        Text("Save recipe")
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(top = 8.dp),
    )
}

@Composable
private fun ChipGroupLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(bottom = 4.dp),
    )
}

@Composable
private fun IngredientDraftCard(
    index: Int,
    draft: IngredientDraft,
    canRemove: Boolean,
    onUpdate: (quantity: String?, unit: MeasureUnit?, item: String?, note: String?) -> Unit,
    onRemove: () -> Unit,
) {
    var unitMenuExpanded by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Ingredient ${index + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.weight(1f),
                )
                if (canRemove) {
                    IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Remove ingredient ${index + 1}",
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    value = draft.quantity,
                    onValueChange = { onUpdate(it, null, null, null) },
                    label = { Text("Qty") },
                    placeholder = { Text("250") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Decimal,
                        imeAction = ImeAction.Next,
                    ),
                    modifier = Modifier.weight(1f),
                )

                Box {
                    OutlinedButton(
                        onClick = { unitMenuExpanded = true },
                        modifier = Modifier.height(56.dp),
                    ) {
                        Text(draft.unit.label())
                    }
                    DropdownMenu(
                        expanded = unitMenuExpanded,
                        onDismissRequest = { unitMenuExpanded = false },
                    ) {
                        MeasureUnit.entries.forEach { unit ->
                            DropdownMenuItem(
                                text = { Text(unit.label()) },
                                onClick = {
                                    onUpdate(null, unit, null, null)
                                    unitMenuExpanded = false
                                },
                            )
                        }
                    }
                }
            }

            OutlinedTextField(
                value = draft.item,
                onValueChange = { onUpdate(null, null, it, null) },
                label = { Text("Ingredient name *") },
                placeholder = { Text("e.g. flattened rice (poha)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Next,
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = draft.note,
                onValueChange = { onUpdate(null, null, null, it) },
                label = { Text("Note (optional)") },
                placeholder = { Text("e.g. rinsed and drained") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                    imeAction = ImeAction.Next,
                ),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun StepDraftCard(
    index: Int,
    draft: StepDraft,
    canRemove: Boolean,
    onUpdate: (instruction: String?, tip: String?) -> Unit,
    onRemove: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Step ${index + 1}",
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.weight(1f),
                )
                if (canRemove) {
                    IconButton(onClick = onRemove, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Remove step ${index + 1}",
                            modifier = Modifier.size(18.dp),
                        )
                    }
                }
            }

            OutlinedTextField(
                value = draft.instruction,
                onValueChange = { onUpdate(it, null) },
                label = { Text("Instruction *") },
                placeholder = { Text("Describe what to do in this step") },
                minLines = 2,
                maxLines = 5,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                ),
                modifier = Modifier.fillMaxWidth(),
            )

            OutlinedTextField(
                value = draft.tip,
                onValueChange = { onUpdate(null, it) },
                label = { Text("Tip (optional)") },
                placeholder = { Text("Any helpful cooking tip") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Sentences,
                ),
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

private fun MeasureUnit.label(): String = when (this) {
    MeasureUnit.PIECE -> "pc"
    else -> symbol
}
