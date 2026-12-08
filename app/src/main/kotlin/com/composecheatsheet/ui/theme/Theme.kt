package com.composecheatsheet.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode

@Composable
fun ComposeCheatSheetTheme(
  themeConfig: ThemeConfig = ThemeConfig(),
  content: @Composable () -> Unit,
) {
  val systemDark = isSystemInDarkTheme()
  val darkTheme = when (themeConfig.mode) {
    ThemeMode.SYSTEM -> systemDark
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
  }

  val context = LocalContext.current
  val colorScheme = when {
    themeConfig.useDynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
    }
    else -> themeConfig.seedPalette.toColorScheme(darkTheme)
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = createAppTypography(themeConfig.fontPreset),
    shapes = AppShapes,
    content = content,
  )
}
