package com.composecheatsheet

import com.composecheatsheet.data.registry.ComponentCatalogRegistry
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.SeedPalette
import com.composecheatsheet.ui.components.KotlinSyntaxHighlighter
import com.composecheatsheet.ui.theme.toColorScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CatalogAndHighlighterTest {

  @Test
  fun registry_contains36UniqueComponentsAcrossAll7Categories() {
    val items = ComponentCatalogRegistry.allItems
    assertEquals(36, items.size)
    assertEquals(36, items.map { it.id }.toSet().size)

    ComponentCategory.entries.forEach { category ->
      val categoryItems = items.filter { it.category == category }
      assertTrue("Expected items in $category", categoryItems.isNotEmpty())
    }

    items.forEach { item ->
      assertTrue(item.name.isNotBlank())
      assertTrue(item.shortSummary.isNotBlank())
      assertTrue(item.explanation.isNotBlank())
      assertTrue(item.defaultSnippet.contains("@Composable"))
    }
  }

  @Test
  fun registry_filtersByQueryCategoryAndBookmarkSet() {
    val actionsOnly = ComponentCatalogRegistry.filterItems(
      query = "",
      category = ComponentCategory.ACTIONS,
    )
    assertEquals(6, actionsOnly.size)

    val searchMatches = ComponentCatalogRegistry.filterItems(
      query = "BottomSheet",
      category = null,
    )
    assertTrue(searchMatches.any { it.id == "modal_bottom_sheet" })

    val bookmarkedSubset = ComponentCatalogRegistry.filterItems(
      query = "",
      category = null,
      onlyIds = setOf("button", "lazy_column"),
    )
    assertEquals(2, bookmarkedSubset.size)
    assertNotNull(ComponentCatalogRegistry.findById("button"))
  }

  @Test
  fun syntaxHighlighter_preservesSourceAndAppliesStyles() {
    val snippet = """
      @Composable
      fun Demo() {
        val label = "Hello M3"
      }
    """.trimIndent()
    val highlighted = KotlinSyntaxHighlighter.highlight(snippet)
    assertEquals(snippet, highlighted.text)
    assertTrue(highlighted.spanStyles.isNotEmpty())
  }

  @Test
  fun seedPalettes_produceDistinctLightAndDarkColorSchemes() {
    SeedPalette.entries.forEach { palette ->
      val light = palette.toColorScheme(darkTheme = false)
      val dark = palette.toColorScheme(darkTheme = true)
      assertNotEquals(light.background, dark.background)
      assertNotEquals(light.primary, dark.primary)
    }
  }
}
