package com.example.rasoi.data

import com.example.rasoi.data.catalog.SampleRecipes
import com.example.rasoi.data.model.Ingredient
import com.example.rasoi.data.model.MealTime
import com.example.rasoi.data.model.MeasureUnit
import com.example.rasoi.data.model.RecipeCategory
import com.example.rasoi.data.model.formatDuration
import com.example.rasoi.data.repository.slugifyRecipeId
import com.example.rasoi.util.YoutubeUrls
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class SampleDataTest {

    @Test
    fun `catalogue has at least five distinct dosa varieties`() {
        val dosas = SampleRecipes.all.filter { it.category == RecipeCategory.DOSA }

        assertTrue("expected at least 5 dosas, found ${dosas.size}", dosas.size >= 5)
        assertEquals(dosas.size, dosas.map { it.id }.toSet().size)
        assertEquals(dosas.size, dosas.map { it.region }.toSet().size)
    }

    @Test
    fun `every recipe is complete enough to render offline`() {
        SampleRecipes.all.forEach { recipe ->
            assertTrue("${recipe.id} has no ingredients", recipe.ingredients.isNotEmpty())
            assertTrue("${recipe.id} has no steps", recipe.steps.isNotEmpty())
            assertTrue("${recipe.id} has no region", recipe.region.isNotBlank())
            assertTrue("${recipe.id} has no description", recipe.description.isNotBlank())
        }
    }

    @Test
    fun `catalogue covers breakfast, lunch and dinner`() {
        val mealTimes = SampleRecipes.all.map { it.mealTime }.toSet()
        assertEquals(MealTime.entries.toSet(), mealTimes)
    }

    @Test
    fun `measurements format as Indian kitchen quantities`() {
        assertEquals("300 g idli rice", Ingredient(300.0, MeasureUnit.GRAM, "idli rice").display())
        assertEquals("1½ tsp salt", Ingredient(1.5, MeasureUnit.TEASPOON, "salt").display())
        assertEquals("¼ tsp turmeric", Ingredient(0.25, MeasureUnit.TEASPOON, "turmeric").display())
        assertEquals("2 tbsp ghee", Ingredient(2.0, MeasureUnit.TABLESPOON, "ghee").display())
    }

    @Test
    fun `duration formatting`() {
        assertEquals("40 min", 40.formatDuration())
        assertEquals("1 h", 60.formatDuration())
        assertEquals("1 h 35 min", 95.formatDuration())
    }

    @Test
    fun `youtube id extraction and thumbnail`() {
        assertEquals(
            "dQw4w9WgXcQ",
            YoutubeUrls.videoId("https://www.youtube.com/watch?v=dQw4w9WgXcQ"),
        )
        assertEquals(
            "dQw4w9WgXcQ",
            YoutubeUrls.videoId("https://youtu.be/dQw4w9WgXcQ?t=10"),
        )
        assertNull(YoutubeUrls.videoId("https://www.youtube.com/results?search_query=dosa"))
        assertNull(YoutubeUrls.videoId(null))
        assertNotNull(YoutubeUrls.thumbnailUrl("dQw4w9WgXcQ"))
    }

    @Test
    fun `custom recipe names slugify into stable ids`() {
        assertEquals("kanda-poha", slugifyRecipeId("Kanda Poha"))
        assertEquals("grandma-s-dal-tadka", slugifyRecipeId("  Grandma's Dal Tadka!! "))
        assertEquals("custom-recipe", slugifyRecipeId("   "))
    }
}
