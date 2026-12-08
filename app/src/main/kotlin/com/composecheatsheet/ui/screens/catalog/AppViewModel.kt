package com.composecheatsheet.ui.screens.catalog

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.composecheatsheet.data.PreferencesRepository
import com.composecheatsheet.data.registry.ComponentCatalogRegistry
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.FontPreset
import com.composecheatsheet.model.SeedPalette
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

  private val preferencesRepository = PreferencesRepository(application.applicationContext)

  val themeConfig: StateFlow<ThemeConfig> = preferencesRepository.themeConfigFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ThemeConfig())

  val bookmarks: StateFlow<Set<String>> = preferencesRepository.bookmarksFlow
    .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

  private val _searchQuery = MutableStateFlow("")
  val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

  private val _selectedCategory = MutableStateFlow<ComponentCategory?>(null)
  val selectedCategory: StateFlow<ComponentCategory?> = _selectedCategory.asStateFlow()

  val filteredCatalogItems: StateFlow<List<CheatSheetItem>> =
    combine(_searchQuery, _selectedCategory) { query, category ->
      ComponentCatalogRegistry.filterItems(query = query, category = category)
    }.stateIn(
      viewModelScope,
      SharingStarted.WhileSubscribed(5_000),
      ComponentCatalogRegistry.allItems,
    )

  val bookmarkedItems: StateFlow<List<CheatSheetItem>> =
    bookmarks.combine(_searchQuery) { savedIds, _ ->
      ComponentCatalogRegistry.allItems.filter { it.id in savedIds }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

  fun onSearchQueryChange(query: String) {
    _searchQuery.value = query
  }

  fun onSelectCategory(category: ComponentCategory?) {
    _selectedCategory.value = category
  }

  fun toggleBookmark(componentId: String) {
    viewModelScope.launch {
      preferencesRepository.toggleBookmark(componentId)
    }
  }

  fun updateThemeMode(mode: ThemeMode) {
    viewModelScope.launch {
      preferencesRepository.updateThemeMode(mode)
    }
  }

  fun updateSeedPalette(palette: SeedPalette) {
    viewModelScope.launch {
      preferencesRepository.updateSeedPalette(palette)
    }
  }

  fun updateDynamicColor(enabled: Boolean) {
    viewModelScope.launch {
      preferencesRepository.updateDynamicColor(enabled)
    }
  }

  fun updateFontPreset(preset: FontPreset) {
    viewModelScope.launch {
      preferencesRepository.updateFontPreset(preset)
    }
  }
}
