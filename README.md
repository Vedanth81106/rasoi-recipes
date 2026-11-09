# Rasoi

Rasoi is an offline-first Android application for browsing regional Indian
recipes. It is written in Kotlin with Jetpack Compose, Room and Material 3. The
catalogue is bundled in the application and focuses on dishes associated with
specific regions rather than broad categories, including five distinct dosa
traditions, three biryani styles, regional curries and flatbreads. Every entry
contains a complete ingredient list and a step-by-step method.

## Features

- Fourteen bundled recipes grouped into dosas, biryanis, curries and flatbreads.
- Recipe details covering region, description, preparation and cooking times,
  servings, spice level, diet, ingredients, method and an optional serving
  suggestion.
- Offline saving. A saved recipe is stored as a complete local snapshot, so it
  remains readable even if the bundled catalogue changes or a recipe is removed.
- A dedicated Saved Recipes screen, ordered by most recently saved.
- An optional YouTube tutorial with a thumbnail when a video identifier can be
  extracted, and a defined fallback when no tutorial is available.
- JVM unit tests for catalogue completeness, quantity formatting, duration
  formatting and tutorial URL parsing.

## Technology stack

| Component | Version / choice |
|---|---|
| Language | Kotlin 2.0.21 |
| UI | Jetpack Compose, Material 3 |
| Persistence | Room 2.6.1 with KSP |
| Navigation | Navigation Compose 2.8.5 |
| Image loading | Coil 2.7.0 |
| Build | Gradle 8.9, Android Gradle Plugin 8.7.3 |
| Java | JDK 17 |
| SDK | compile/target 35, minimum 24 |

The project is implemented entirely in Kotlin. Jetpack Compose requires Kotlin,
and the coroutine, Flow and ViewModel APIs used by the Room layer are
Kotlin-first. Kotlin and Java can coexist in the same module, but the Compose
screens and ViewModel wiring cannot be written in Java.

## Requirements

- Android Studio Ladybug or newer
- JDK 17
- Android SDK 35
- An API 24 or newer device or emulator

## Build and run

The Gradle wrapper is not committed. Android Studio generates one during the
first Gradle sync, or it can be created from the command line:

```bash
gradle wrapper --gradle-version 8.9
```

Build and install the debug variant:

```bash
./gradlew assembleDebug
./gradlew installDebug
```

Alternatively, open the project root in Android Studio, allow Gradle to sync,
and run the `app` configuration.

## Catalogue

The application ships with fourteen recipes, all included in the APK:

| Family | Recipes |
|---|---|
| Dosas (5) | Mysore Masala Dosa (Mysuru), Mulbagal Dosa (Kolar), Davanagere Benne Dosa (Davanagere), Neer Dosa (Mangaluru/Udupi), Pesarattu (Andhra Pradesh/Telangana) |
| Biryanis (3) | Hyderabadi Dum Biryani, Ambur Biryani (Tamil Nadu), Thalassery Biryani (Kerala) |
| Curries (3) | Kashmiri Rogan Josh, Chettinad Chicken (Tamil Nadu), Goan Chicken Xacuti |
| Flatbreads (3) | Makki di Roti (Punjab), Kerala Parotta, Luchi (West Bengal) |

Measurements are stored structurally as a quantity, unit, item and optional
note, and formatted for display. Metric units are used for bulk ingredients;
small aromatics use kitchen spoons because that is the customary domestic
measure. The conversion basis is 1 tsp = 5 ml, 1 tbsp = 15 ml and 1 cup = 240 ml.

## Project structure

```
app/src/main/java/com/example/rasoi/
├── MainActivity.kt / RasoiApplication.kt
├── di/AppContainer.kt                 Manual dependency injection
├── data/
│   ├── model/Recipe.kt                Recipe, Ingredient, enums, formatters
│   ├── model/YoutubeLinks.kt          Sample tutorial links
│   ├── catalog/                       The bundled recipes, grouped by family
│   ├── local/SavedRecipeEntities.kt   Three Room tables and the @Relation DTO
│   ├── local/SavedRecipeDao.kt        Flow queries and the transactional save
│   ├── local/RasoiDatabase.kt         Database singleton
│   └── repository/                    Catalogue, mappers and the offline-first repository
├── ui/
│   ├── RasoiApp.kt                    Navigation graph
│   ├── home/HomeScreen.kt             Recipe list grouped by category
│   ├── recipe/                        Detail screen, sections and ViewModel
│   ├── saved/                         Saved recipes screen and ViewModel
│   └── theme/Theme.kt                 Saffron and turmeric colour scheme
└── util/YoutubeUrls.kt                Video identifier and thumbnail helpers
```

## Architecture

The dependency direction is `ui -> repository -> {catalog, local}`. The UI
depends on the `RecipeRepository` interface; `AppContainer` supplies an
`OfflineFirstRecipeRepository` backed by `SavedRecipeDao` and
`BundledRecipeCatalog`. ViewModels expose `StateFlow` UI state and invoke the
repository from `viewModelScope`.

### Offline save model

Saving writes a complete snapshot rather than a foreign key into the bundled
catalogue. If the catalogue is later updated, or a recipe is removed, the saved
copy continues to render in full.

The database contains three normalized tables:

- `saved_recipes`: the parent row, ordered by `savedAtEpochMillis`.
- `saved_ingredients`: child rows with a unique `(recipeId, position)` index.
- `saved_steps`: child rows with a unique `(recipeId, position)` index.

Both child tables cascade on delete. `SavedRecipeDao.saveRecipe()` is a single
`@Transaction` that replaces an existing snapshot instead of duplicating it.
`SavedRecipeWithDetails` is populated through Room `@Relation` fields, and the
mapper restores ingredient and step order by `position`.

The repository resolves a recipe from the saved snapshot first and falls back
to the bundled catalogue:

```kotlin
fun observeRecipe(id) = dao.observeSavedRecipe(id)
    .map { it?.toRecipe() ?: catalog.find(id) }
```

Saves and removals are serialized with a `Mutex`, so rapid repeated taps cannot
write duplicate snapshots or read a partially written recipe. The detail screen
observes the saved state and the recipe separately, allowing the save control
and the content to update reactively.

### Tutorial handling

`Recipe.youtubeUrl` is nullable. The detail screen behaves as follows:

- A null or blank value renders `NO_TUTORIAL_TEXT`, exactly
  "No tutorial currently available."
- A watch, `youtu.be`, shorts or live URL yields the eleven-character video
  identifier. The corresponding YouTube thumbnail is loaded through Coil with a
  play overlay, and tapping it opens the URL in the YouTube application or a
  browser.
- Any other non-blank URL, such as a search link, renders a branded gradient
  card with the same working "Watch tutorial on YouTube" action, so the layout
  does not shift.

The sample data intentionally uses YouTube search URLs, so no shipped sample
link points to a removed video. Curated links can be placed in
`data/model/YoutubeLinks.kt`; real thumbnails appear automatically once a video
identifier is present.

Thumbnail loading requires the `INTERNET` permission, which is declared in the
manifest. Saved recipe text never uses the network. When the device is offline,
the gradient placeholder remains visible and the link button still works if
connectivity returns.

## Testing

Unit tests run on the JVM and do not require a device:

```bash
./gradlew test
```

`SampleDataTest.kt` verifies that:

- the catalogue contains at least five dosas with distinct identifiers and
  regions;
- every recipe has ingredients, steps, a region and a description;
- quantity and duration formatting produce the expected display strings;
- YouTube identifier extraction and the search-URL fallback behave correctly.

## Data conventions

- Recipe identifiers are stable, lowercase and hyphenated. They are persisted
  in Room and used in navigation routes.
- Ingredient ordering and step ordering are positional and must be preserved
  when mapping to and from Room.
- Enumerations are stored by name. Unknown persisted values fall back to a
  defined default in `RecipeMappers.kt`.
- `exportSchema = true` is enabled, so Room writes versioned schemas to
  `app/schemas/`. Schema changes require a version increment and an explicit
  `Migration`; destructive fallback is not used.

## Extension points

- **External catalogue:** implement `RecipeCatalog` with a
  kotlinx.serialization JSON parser. The UI and Room layers do not need to
  change.
- **Curated tutorials:** edit `data/model/YoutubeLinks.kt`.
- **Search and filtering:** `RecipeRepository.allRecipes()` returns a plain
  list. Query flows or Paging 3 can be added at the catalogue boundary.
- **Dependency injection:** replace `AppContainer` with Hilt or Koin modules.
  The repository constructor is already injection-friendly.
- **Database migrations:** add a `Migration` and increment the database version
  before shipping a schema change.

## Limitations

- The catalogue is Kotlin source rather than a remote API. This keeps the
  application fully offline and deterministic.
- No dish photography is bundled. The tutorial thumbnail and typography carry
  the visual hierarchy.
- The interface is English-only. Dish names use their common Indian-English
  spellings.
