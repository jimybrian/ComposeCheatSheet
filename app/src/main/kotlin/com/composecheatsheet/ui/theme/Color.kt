package com.composecheatsheet.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import com.composecheatsheet.model.SeedPalette

private val IndigoLight = lightColorScheme(
  primary = Color(0xFF4F46E5),
  onPrimary = Color(0xFFFFFFFF),
  primaryContainer = Color(0xFFE0E0FF),
  onPrimaryContainer = Color(0xFF130067),
  secondary = Color(0xFF5C5D72),
  onSecondary = Color(0xFFFFFFFF),
  secondaryContainer = Color(0xFFE1E0F9),
  onSecondaryContainer = Color(0xFF191A2C),
  tertiary = Color(0xFF78536B),
  tertiaryContainer = Color(0xFFFFD8EE),
  background = Color(0xFFFAF8FF),
  surface = Color(0xFFFAF8FF),
  surfaceVariant = Color(0xFFE4E1EC),
  onSurfaceVariant = Color(0xFF46464F),
)

private val IndigoDark = darkColorScheme(
  primary = Color(0xFFC0C1FF),
  onPrimary = Color(0xFF1D1878),
  primaryContainer = Color(0xFF3730A3),
  onPrimaryContainer = Color(0xFFE0E0FF),
  secondary = Color(0xFFC5C4DD),
  onSecondary = Color(0xFF2E2F42),
  secondaryContainer = Color(0xFF444559),
  onSecondaryContainer = Color(0xFFE1E0F9),
  tertiary = Color(0xFFE7B9D5),
  tertiaryContainer = Color(0xFF5E3C53),
  background = Color(0xFF131318),
  surface = Color(0xFF131318),
  surfaceVariant = Color(0xFF46464F),
  onSurfaceVariant = Color(0xFFC7C5D0),
)

private val EmeraldLight = lightColorScheme(
  primary = Color(0xFF059669),
  onPrimary = Color(0xFFFFFFFF),
  primaryContainer = Color(0xFFA7F3D0),
  onPrimaryContainer = Color(0xFF002114),
  secondary = Color(0xFF4D6357),
  onSecondary = Color(0xFFFFFFFF),
  secondaryContainer = Color(0xFFCFE9D9),
  onSecondaryContainer = Color(0xFF0A1F16),
  tertiary = Color(0xFF3D6373),
  tertiaryContainer = Color(0xFFC1E8FB),
  background = Color(0xFFF5FBF7),
  surface = Color(0xFFF5FBF7),
  surfaceVariant = Color(0xFFDBE5DE),
  onSurfaceVariant = Color(0xFF404943),
)

private val EmeraldDark = darkColorScheme(
  primary = Color(0xFF6EE7B7),
  onPrimary = Color(0xFF003824),
  primaryContainer = Color(0xFF047857),
  onPrimaryContainer = Color(0xFFA7F3D0),
  secondary = Color(0xFFB3CCBE),
  onSecondary = Color(0xFF1F352A),
  secondaryContainer = Color(0xFF354B40),
  onSecondaryContainer = Color(0xFFCFE9D9),
  tertiary = Color(0xFFA5CCDF),
  tertiaryContainer = Color(0xFF244C5B),
  background = Color(0xFF0F1512),
  surface = Color(0xFF0F1512),
  surfaceVariant = Color(0xFF404943),
  onSurfaceVariant = Color(0xFFBFC9C2),
)

private val RoseLight = lightColorScheme(
  primary = Color(0xFFBE123C),
  onPrimary = Color(0xFFFFFFFF),
  primaryContainer = Color(0xFFFFD9DF),
  onPrimaryContainer = Color(0xFF3F0012),
  secondary = Color(0xFF75565B),
  onSecondary = Color(0xFFFFFFFF),
  secondaryContainer = Color(0xFFFFD9DF),
  onSecondaryContainer = Color(0xFF2C1519),
  tertiary = Color(0xFF795831),
  tertiaryContainer = Color(0xFFFFDDB9),
  background = Color(0xFFFFF8F8),
  surface = Color(0xFFFFF8F8),
  surfaceVariant = Color(0xFFF3DDE0),
  onSurfaceVariant = Color(0xFF524345),
)

private val RoseDark = darkColorScheme(
  primary = Color(0xFFFB7185),
  onPrimary = Color(0xFF67001F),
  primaryContainer = Color(0xFF9F1239),
  onPrimaryContainer = Color(0xFFFFD9DF),
  secondary = Color(0xFFE4BDC2),
  onSecondary = Color(0xFF43292E),
  secondaryContainer = Color(0xFF5B3F44),
  onSecondaryContainer = Color(0xFFFFD9DF),
  tertiary = Color(0xFFEBBF90),
  tertiaryContainer = Color(0xFF5E411C),
  background = Color(0xFF181113),
  surface = Color(0xFF181113),
  surfaceVariant = Color(0xFF524345),
  onSurfaceVariant = Color(0xFFD6C2C4),
)

private val AmberLight = lightColorScheme(
  primary = Color(0xFFB45309),
  onPrimary = Color(0xFFFFFFFF),
  primaryContainer = Color(0xFFFDE68A),
  onPrimaryContainer = Color(0xFF2B1700),
  secondary = Color(0xFF715A41),
  onSecondary = Color(0xFFFFFFFF),
  secondaryContainer = Color(0xFFFDDDBD),
  onSecondaryContainer = Color(0xFF281805),
  tertiary = Color(0xFF54643D),
  tertiaryContainer = Color(0xFFD7E9B8),
  background = Color(0xFFFFFBF7),
  surface = Color(0xFFFFFBF7),
  surfaceVariant = Color(0xFFF0E0D0),
  onSurfaceVariant = Color(0xFF504539),
)

private val AmberDark = darkColorScheme(
  primary = Color(0xFFFBBF24),
  onPrimary = Color(0xFF462A00),
  primaryContainer = Color(0xFF92400E),
  onPrimaryContainer = Color(0xFFFDE68A),
  secondary = Color(0xFFDFC1A2),
  onSecondary = Color(0xFF3F2D17),
  secondaryContainer = Color(0xFF57432B),
  onSecondaryContainer = Color(0xFFFDDDBD),
  tertiary = Color(0xFFBBCD9E),
  tertiaryContainer = Color(0xFF3D4C28),
  background = Color(0xFF17130E),
  surface = Color(0xFF17130E),
  surfaceVariant = Color(0xFF504539),
  onSurfaceVariant = Color(0xFFD4C4B5),
)

fun SeedPalette.toColorScheme(darkTheme: Boolean): ColorScheme = when (this) {
  SeedPalette.INDIGO -> if (darkTheme) IndigoDark else IndigoLight
  SeedPalette.EMERALD -> if (darkTheme) EmeraldDark else EmeraldLight
  SeedPalette.ROSE -> if (darkTheme) RoseDark else RoseLight
  SeedPalette.AMBER -> if (darkTheme) AmberDark else AmberLight
}
