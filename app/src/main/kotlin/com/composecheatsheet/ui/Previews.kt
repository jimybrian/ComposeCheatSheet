package com.composecheatsheet.ui

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.composecheatsheet.data.registry.ComponentCatalogRegistry
import com.composecheatsheet.model.SeedPalette
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode
import com.composecheatsheet.ui.screens.catalog.CatalogScreen
import com.composecheatsheet.ui.screens.detail.ComponentDetailScreen
import com.composecheatsheet.ui.screens.foundations.FoundationsScreen
import com.composecheatsheet.ui.theme.ComposeCheatSheetTheme

@Preview(name = "Catalog - Light", showBackground = true)
@Preview(name = "Catalog - Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
private fun CatalogScreenPreview() {
  val config = ThemeConfig()
  ComposeCheatSheetTheme(themeConfig = config) {
    CatalogScreen(
      items = ComponentCatalogRegistry.allItems.take(6),
      totalCount = ComponentCatalogRegistry.allItems.size,
      searchQuery = "",
      selectedCategory = null,
      bookmarks = setOf("button"),
      themeConfig = config,
      onSearchQueryChange = {},
      onSelectCategory = {},
      onOpenComponent = {},
      onToggleBookmark = {},
      onToggleDarkMode = {},
    )
  }
}

@Preview(name = "Detail - Dark", showBackground = true)
@Composable
private fun ComponentDetailPreview() {
  val config = ThemeConfig(mode = ThemeMode.DARK, seedPalette = SeedPalette.INDIGO)
  ComposeCheatSheetTheme(themeConfig = config) {
    ComponentDetailScreen(
      componentId = "button",
      isBookmarked = true,
      onToggleBookmark = {},
      onBack = {},
      onShowMessage = {},
    )
  }
}

@Preview(name = "Foundations - Emerald", showBackground = true)
@Composable
private fun FoundationsPreview() {
  val config = ThemeConfig(mode = ThemeMode.LIGHT, seedPalette = SeedPalette.EMERALD)
  ComposeCheatSheetTheme(themeConfig = config) {
    FoundationsScreen(
      themeConfig = config,
      onUpdateThemeMode = {},
      onUpdateSeedPalette = {},
      onUpdateDynamicColor = {},
      onUpdateFontPreset = {},
      onTryNavigationDemo = {},
      onShowMessage = {},
    )
  }
}
