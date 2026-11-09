# Rasoi — Regional Indian Recipes

An offline-first Android recipe app built with Jetpack Compose, Room and
Material 3. The catalogue goes past generic categories and stores genuinely
local dishes — five distinct dosa traditions, three biryani styles, regional
curries and flatbreads — with complete ingredient lists and step-by-step
methods.

## Read this first: Kotlin, not Java

Jetpack Compose cannot be written in Java. The Compose compiler only processes
Kotlin, and the coroutine/Flow APIs used by the Room and ViewModel layers are
Kotlin-first as well. Everything in this project is therefore Kotlin.

If you are integrating into a legacy Java codebase, Kotlin and Java can coexist
in the same module. Only the Room `@Entity`/`@Dao` classes could be rewritten in
Java (with `LiveData` instead of `Flow`), but the composable screens and the
ViewModel wiring must stay Kotlin. That rewrite is not included here because it
would make the code slower and harder to maintain without any benefit.

## What is implemented

| Requirement | Where |
|---|---|
| Deep regional data model + 5 dosa varieties | `data/model/Recipe.kt`, `data/catalog/DosaRecipes.kt` |
| Full recipe details (region, description, times, metric ingredients, steps) | `ui/recipe/RecipeDetailScreen.kt` |
| Like/save to Room, fully offline snapshot | `data/local/*`, `data/repository/*` |
| Dedicated Saved Recipes screen | `ui/saved/*` |
| Optional YouTube tutorial + exact-text fallback | `ui/recipe/RecipeDetailScreen.kt` |
| Shareable, testable data layer | `app/src/test/.../SampleDataTest.kt` |

## Catalogue

14 recipes, all bundled in the APK:

- **Dosas (5):** Mysore Masala Dosa (Mysuru), Mulbagal Dosa (Kolar),
  Davanagere Benne Dosa (Davanagere), Neer Dosa (Mangaluru/Udupi), Pesarattu
  (Andhra Pradesh/Telangana).
- **Biryanis (3):** Hyderabadi Dum Biryani, Ambur Biryani (Tamil Nadu),
  Thalassery Biryani (Kerala).
- **Curries (3):** Kashmiri Rogan Josh, Chettinad Chicken (Tamil Nadu),
  Goan Chicken Xacuti.
- **Flatbreads (3):** Makki di Roti (Punjab), Kerala Parotta, Luchi (West Bengal).

Metric measurements are stored structurally (`quantity`, `unit`, item, note) and
formatted for display. Small aromatics use kitchen spoons because that is how
they are actually measured: 1 tsp = 5 ml, 1 tbsp = 15 ml, 1 cup = 240 ml.

## Project structure

```
app/src/main/java/com/example/rasoi/
├── MainActivity.kt / RasoiApplication.kt
├── di/AppContainer.kt                 manual DI (swap for Hilt later)
├── data/
│   ├── model/Recipe.kt                Recipe, Ingredient, enums, formatters
│   ├── model/YoutubeLinks.kt          sample tutorial links
│   ├── catalog/                       the 14 bundled recipes, by family
│   ├── local/SavedRecipeEntities.kt   3 Room tables + @Relation DTO
│   ├── local/SavedRecipeDao.kt        Flow queries + transactional save
│   ├── local/RasoiDatabase.kt         database singleton
│   └── repository/                    catalog, mappers, offline-first repo
├── ui/
│   ├── home/HomeScreen.kt             grouped by category
│   ├── recipe/RecipeDetailScreen.kt   the main screen
│   ├── recipe/RecipeDetailViewModel.kt
│   ├── saved/                         offline saved list
│   └── theme/Theme.kt                 saffron/turmeric palette
└── util/YoutubeUrls.kt                video-id + thumbnail helpers
```

## Offline save design

Saving writes a **complete snapshot**, not a foreign key into the bundled
catalogue. That matters: if the catalogue is later updated or a recipe is
removed, the user's saved copy still renders in full.

Three normalized tables:

- `saved_recipes` — parent row, ordered by `savedAtEpochMillis`.
- `saved_ingredients` — child rows, `(recipeId, position)` unique.
- `saved_steps` — child rows, `(recipeId, position)` unique.

Both child tables use `ON DELETE CASCADE`, and `SavedRecipeDao.saveRecipe()` is
a single `@Transaction` that replaces an existing snapshot instead of
duplicating it. `SavedRecipeWithDetails` is filled with `@Relation` and sorted
by `position` in the mapper.

The repository is offline-first:

```kotlin
fun observeRecipe(id) = dao.observeSavedRecipe(id)
    .map { it?.toRecipe() ?: catalog.find(id) }
```

A save/remove is serialised with a `Mutex`, so a fast double tap cannot write
two snapshots or read a half-written recipe. The detail screen observes the
saved state and the recipe separately, so the heart and the content update
reactively.

## YouTube handling

`Recipe.youtubeUrl` is nullable. In `RecipeDetailScreen.kt`:

- `null` or blank → `NO_TUTORIAL_TEXT`, exactly:
  **"No tutorial currently available."**
- A watch / `youtu.be` / shorts / live URL → the video id is extracted and the
  real YouTube thumbnail is shown via Coil, with a play overlay. Tapping opens
  the URL in the YouTube app or a browser.
- Any other non-blank URL (for example a search link) → a branded gradient card
  with the same working "Watch tutorial on YouTube" action. The layout never
  shifts or breaks.

The sample data intentionally uses YouTube **search** URLs so no shipped sample
link is a dead video. Replace them with curated `watch?v=...` links in
`data/model/YoutubeLinks.kt`; real thumbnails appear automatically.

> Thumbnails need `INTERNET` permission, which is declared. The saved recipe
> text itself never touches the network. When offline, the gradient placeholder
> stays visible and the action button still works if connectivity returns.

## Build and run

Requirements: Android Studio (Ladybug or newer), JDK 17, Android SDK 35.

1. Open the `rasoi-recipes` folder in Android Studio.
2. Let Gradle sync. The project uses AGP 8.7.3, Kotlin 2.0.21, KSP, Compose BOM
   2024.12.01, Room 2.6.1.
3. Run the `app` configuration on an API 24+ device or emulator.

A Gradle wrapper is not committed. Android Studio generates one on sync, or run:

```bash
gradle wrapper --gradle-version 8.9
./gradlew assembleDebug
```

Unit tests (pure JVM, no device needed):

```bash
./gradlew test
```

They assert that the catalogue has at least five dosas with distinct regions,
that every recipe has ingredients/steps/region/description, that metric
formatting is correct, and that YouTube URL parsing/fallback behaves.

## Extension points

- **Move the catalogue to a CMS/asset:** implement `RecipeCatalog` with a
  kotlinx.serialization JSON parser; nothing in the UI or Room layer changes.
- **Curated tutorials:** edit `YoutubeLinks.kt`.
- **Search/filter:** `RecipeRepository.allRecipes()` is a plain list; add query
  flows or Paging 3 at the catalog boundary.
- **DI:** replace `AppContainer` with Hilt modules; the repository constructor
  is already injection-friendly.
- **Migrations:** `exportSchema = true`, so Room writes versioned schemas to
  `app/schemas/`. Add a `Migration` rather than destructive fallback before
  shipping a version 2.

## Deliberate limitations

- The bundled catalogue is code, not a remote API. That is what makes the demo
  fully offline and deterministic.
- No image assets for dishes; the tutorial thumbnail and typography carry the
  visual hierarchy.
- The app is English-only; dish names are kept in their common Indian-English
  spellings.
