# AGENTS.md

Guidance for contributors and coding agents working in this repository.

## Project overview

Rasoi is a single-module Android application written in Kotlin. It presents a
bundled catalogue of regional Indian recipes and allows users to save complete
recipe snapshots to a local Room database for offline viewing.

- Language: Kotlin 2.0.21
- UI: Jetpack Compose with Material 3
- Persistence: Room 2.6.1 (KSP)
- Build: Gradle 8.9, Android Gradle Plugin 8.7.3, JDK 17
- SDK: compile/target 35, minimum 24
- Package: `com.example.rasoi`

Read `README.md` for the user-facing description and build instructions.

## Commands

The Gradle wrapper is not committed. If `gradlew` is absent, either open the
project in Android Studio (which generates one during sync) or run:

```bash
gradle wrapper --gradle-version 8.9
```

Common commands:

```bash
./gradlew test           # JVM unit tests
./gradlew assembleDebug  # build the debug APK
./gradlew lint           # Android lint
./gradlew installDebug   # install on a connected device/emulator
```

Run `./gradlew test` before completing any change. Unit tests are pure JVM and
do not require a device.

## Repository layout

```
app/src/main/java/com/example/rasoi/
├── MainActivity.kt             Activity entry point; obtains the repository from the Application
├── RasoiApplication.kt         Holds the AppContainer singleton
├── di/AppContainer.kt          Manual dependency injection
├── data/
│   ├── model/                  Recipe, Ingredient, RecipeStep, enums, formatters
│   ├── catalog/                Bundled recipes grouped by family
│   ├── local/                  Room entities, DAO, database
│   └── repository/             Catalog abstraction, mappers, offline-first repository
├── ui/
│   ├── RasoiApp.kt             Navigation graph and routes
│   ├── home/                   Categorised recipe list
│   ├── recipe/                 Detail screen, sections, ViewModel
│   ├── saved/                  Saved recipes screen and ViewModel
│   └── theme/                  Colour scheme and typography
└── util/YoutubeUrls.kt         Video ID extraction and thumbnail URLs

app/src/test/java/com/example/rasoi/data/SampleDataTest.kt
```

## Architecture

The dependency direction is `ui -> repository -> {catalog, local}`.

- `RecipeRepository` is the only data API used by the UI. `AppContainer`
  constructs `OfflineFirstRecipeRepository` with `SavedRecipeDao` and
  `BundledRecipeCatalog`.
- ViewModels expose `StateFlow` UI state and call the repository from
  `viewModelScope`.
- Compose screens are stateless where practical; route composables obtain a
  ViewModel through the `factory` companion functions.
- Navigation routes are declared in `ui/RasoiApp.kt`. Recipe IDs are URI-encoded
  when building a route.

## Data and persistence rules

- Saving writes a **full snapshot** of the recipe into three tables
  (`saved_recipes`, `saved_ingredients`, `saved_steps`). Never replace this with
  a foreign key into the bundled catalogue: saved recipes must keep rendering if
  the catalogue changes.
- All writes go through `RecipeRepository`, which serialises saves and removals
  with a `Mutex`. Do not call `SavedRecipeDao` mutating methods from UI code.
- `SavedRecipeDao.saveRecipe()` is a single `@Transaction` and replaces an
  existing snapshot rather than duplicating it.
- Child tables use `ON DELETE CASCADE` and a unique `(recipeId, position)`
  index. Ingredient and step order is restored in `RecipeMappers.kt`.
- `exportSchema = true`; Room writes versioned schemas to `app/schemas/`. When
  changing entities, increment the database version and add a `Migration`.
  Do not enable destructive fallback.
- Enum values are stored by `name`. Unknown values fall back to a default in the
  mapper; preserve that behaviour.

## Recipe catalogue rules

- Recipes are Kotlin source in `data/catalog/`, split by family and combined in
  `SampleRecipes.all`.
- Recipe IDs are stable, lowercase, hyphenated strings; they are persisted in
  Room and used in navigation routes.
- Add new recipes by extending the appropriate family file. Keep IDs and
  regional descriptions distinct.
- Use the ingredient builders in `SampleDataHelpers.kt` (`g`, `ml`, `tsp`,
  `tbsp`, `cup`, `pc`, `bunch`) and `step(...)` so units stay explicit.
- Measurements are metric-first (`quantity`, `unit`, item, note). Kitchen
  spoons are used for small aromatics: 1 tsp = 5 ml, 1 tbsp = 15 ml,
  1 cup = 240 ml.
- Every recipe must have a region, description, at least one ingredient and at
  least one step. The test suite enforces this.
- The catalogue must contain at least five dosa recipes with distinct regions.
  The test suite enforces this.

## Tutorial links

- `Recipe.youtubeUrl` is nullable. `YoutubeUrls.videoId()` recognises watch,
  `youtu.be`, embed, shorts and live URLs.
- A null or blank URL must render the exact constant
  `NO_TUTORIAL_TEXT = "No tutorial currently available."`.
- A recognised video ID shows the YouTube thumbnail through Coil. Any other
  non-blank URL shows the gradient fallback card with a working link.
- Sample data uses search URLs so no shipped link is a dead video. Curated
  links live in `data/model/YoutubeLinks.kt`.

## Style conventions

- Follow the official Kotlin style (`kotlin.code.style=official`): 4-space
  indentation, trailing commas in multi-line declarations, expression bodies
  where they read clearly.
- Keep UI text in English and inline in Compose, matching the existing code.
- Use Material 3 components and the colours from `ui/theme/Theme.kt`; do not
  introduce dynamic colour or a second palette.
- Prefer small private composables (`@Composable private fun ...`) inside the
  screen file, as the current screens do.
- Write KDoc for non-obvious data-layer behaviour and invariants, not for
  self-evident code.
- Do not add dependencies without checking the version catalog pattern is not
  in use; versions are declared directly in `app/build.gradle.kts`.

## Environment and constraints

- `INTERNET` permission exists solely for YouTube thumbnails. Recipe content
  must never require the network.
- Do not commit `.gradle/`, `build/`, `local.properties`, `.idea/` or generated
  APKs.
- Android Studio Ladybug or newer and Android SDK 35 are expected.
- There are no image assets for dishes; the tutorial thumbnail and typography
  carry the visual hierarchy.

## Change checklist

1. Keep the UI, repository and Room layers separated as described above.
2. Add or update tests in `SampleDataTest.kt` for catalogue or formatting
   changes.
3. Run `./gradlew test` and, for UI or build changes, `./gradlew assembleDebug`.
4. Update `README.md` when user-facing behaviour, commands or the catalogue
   changes.
