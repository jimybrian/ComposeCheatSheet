package com.composecheatsheet.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.composecheatsheet.model.FontPreset
import com.composecheatsheet.model.SeedPalette
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "cheat_sheet_prefs")

class PreferencesRepository(private val context: Context) {

  private object Keys {
    val THEME_MODE = stringPreferencesKey("theme_mode")
    val SEED_PALETTE = stringPreferencesKey("seed_palette")
    val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
    val FONT_PRESET = stringPreferencesKey("font_preset")
    val BOOKMARKS = stringSetPreferencesKey("bookmarks")
  }

  val themeConfigFlow: Flow<ThemeConfig> = context.dataStore.data.map { prefs ->
    ThemeConfig(
      mode = prefs[Keys.THEME_MODE]?.let { runCatching { ThemeMode.valueOf(it) }.getOrNull() }
        ?: ThemeMode.SYSTEM,
      seedPalette = prefs[Keys.SEED_PALETTE]?.let { runCatching { SeedPalette.valueOf(it) }.getOrNull() }
        ?: SeedPalette.INDIGO,
      useDynamicColor = prefs[Keys.DYNAMIC_COLOR] ?: false,
      fontPreset = prefs[Keys.FONT_PRESET]?.let { runCatching { FontPreset.valueOf(it) }.getOrNull() }
        ?: FontPreset.PLUS_JAKARTA,
    )
  }

  val bookmarksFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
    prefs[Keys.BOOKMARKS] ?: emptySet()
  }

  suspend fun updateThemeMode(mode: ThemeMode) {
    context.dataStore.edit { it[Keys.THEME_MODE] = mode.name }
  }

  suspend fun updateSeedPalette(palette: SeedPalette) {
    context.dataStore.edit { it[Keys.SEED_PALETTE] = palette.name }
  }

  suspend fun updateDynamicColor(enabled: Boolean) {
    context.dataStore.edit { it[Keys.DYNAMIC_COLOR] = enabled }
  }

  suspend fun updateFontPreset(preset: FontPreset) {
    context.dataStore.edit { it[Keys.FONT_PRESET] = preset.name }
  }

  suspend fun toggleBookmark(componentId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.BOOKMARKS] ?: emptySet()
      prefs[Keys.BOOKMARKS] = if (componentId in current) current - componentId else current + componentId
    }
  }
}
