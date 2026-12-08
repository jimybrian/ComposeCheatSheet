package com.composecheatsheet.model

enum class ThemeMode(val label: String) {
  SYSTEM("System"),
  LIGHT("Light"),
  DARK("Dark"),
}

enum class SeedPalette(val label: String, val previewHex: Long) {
  INDIGO("Indigo", 0xFF4F46E5),
  EMERALD("Emerald", 0xFF059669),
  ROSE("Rose", 0xFFBE123C),
  AMBER("Amber", 0xFFB45309),
}

enum class FontPreset(val label: String) {
  PLUS_JAKARTA("Plus Jakarta Sans"),
  SYSTEM_DEFAULT("Roboto / System"),
  JETBRAINS_MONO("JetBrains Mono"),
}

data class ThemeConfig(
  val mode: ThemeMode = ThemeMode.SYSTEM,
  val seedPalette: SeedPalette = SeedPalette.INDIGO,
  val useDynamicColor: Boolean = false,
  val fontPreset: FontPreset = FontPreset.PLUS_JAKARTA,
)
