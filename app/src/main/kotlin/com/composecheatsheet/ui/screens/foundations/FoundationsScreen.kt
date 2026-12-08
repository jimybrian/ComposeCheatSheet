package com.composecheatsheet.ui.screens.foundations

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.FontDownload
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.FontPreset
import com.composecheatsheet.model.SeedPalette
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode
import com.composecheatsheet.ui.components.CodeSnippetCard
import com.composecheatsheet.ui.theme.JetBrainsMonoFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FoundationsScreen(
  themeConfig: ThemeConfig,
  onUpdateThemeMode: (ThemeMode) -> Unit,
  onUpdateSeedPalette: (SeedPalette) -> Unit,
  onUpdateDynamicColor: (Boolean) -> Unit,
  onUpdateFontPreset: (FontPreset) -> Unit,
  onTryNavigationDemo: (String) -> Unit,
  onShowMessage: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  var selectedTab by rememberSaveable { mutableIntStateOf(0) }
  val tabs = listOf(
    "Theme" to Icons.Rounded.Palette,
    "Fonts" to Icons.Rounded.FontDownload,
    "Navigation" to Icons.Rounded.Route,
  )

  Column(modifier = modifier.fillMaxSize()) {
    TopAppBar(
      title = {
        Column {
          Text("M3 Setup & Foundations", style = MaterialTheme.typography.titleLarge)
          Text(
            "Live theme, typography & type-safe navigation blueprints",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      },
      actions = {
        val isDark = themeConfig.mode == ThemeMode.DARK
        IconButton(
          onClick = {
            onUpdateThemeMode(if (isDark) ThemeMode.LIGHT else ThemeMode.DARK)
          }
        ) {
          Icon(
            imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
            contentDescription = "Toggle Dark Theme",
          )
        }
      },
    )

    Column(
      modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp, vertical = 8.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        tabs.forEachIndexed { index, (title, icon) ->
          SegmentedButton(
            selected = selectedTab == index,
            onClick = { selectedTab = index },
            shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
            icon = {
              SegmentedButtonDefaults.Icon(active = selectedTab == index) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
              }
            },
            label = { Text(title) },
          )
        }
      }

      when (selectedTab) {
        0 -> ThemeSetupTab(
          themeConfig = themeConfig,
          onUpdateThemeMode = onUpdateThemeMode,
          onUpdateSeedPalette = onUpdateSeedPalette,
          onUpdateDynamicColor = onUpdateDynamicColor,
          onCopied = { onShowMessage("Copied $it to clipboard") },
        )
        1 -> FontsSetupTab(
          themeConfig = themeConfig,
          onUpdateFontPreset = onUpdateFontPreset,
          onCopied = { onShowMessage("Copied $it to clipboard") },
        )
        2 -> NavigationSetupTab(
          onTryNavigationDemo = onTryNavigationDemo,
          onCopied = { onShowMessage("Copied $it to clipboard") },
        )
      }

      Spacer(Modifier.height(16.dp))
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThemeSetupTab(
  themeConfig: ThemeConfig,
  onUpdateThemeMode: (ThemeMode) -> Unit,
  onUpdateSeedPalette: (SeedPalette) -> Unit,
  onUpdateDynamicColor: (Boolean) -> Unit,
  onCopied: (String) -> Unit,
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    shape = MaterialTheme.shapes.medium,
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
      Text("Interactive Material 3 Theme Playground", style = MaterialTheme.typography.titleMedium)
      Text(
        "Material 3 derives cohesive surface and accent roles from a ColorScheme. Toggle settings below to see this entire app re-theme in real time.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      // Theme Mode Chips
      Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("1. Appearance Mode", style = MaterialTheme.typography.labelLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          ThemeMode.entries.forEach { mode ->
            FilterChip(
              selected = themeConfig.mode == mode,
              onClick = { onUpdateThemeMode(mode) },
              label = { Text(mode.label) },
            )
          }
        }
      }

      // Dynamic Color Switch
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text("2. Dynamic Color (Android 12+)", style = MaterialTheme.typography.labelLarge)
          Text(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
              "Extracts tonal palette from the user's wallpaper"
            } else {
              "Requires Android 12+ (API 31); falls back to brand seed below"
            },
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Switch(
          checked = themeConfig.useDynamicColor,
          onCheckedChange = onUpdateDynamicColor,
        )
      }

      // Brand Seed Swatches
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("3. Fallback / Brand Seed Palette", style = MaterialTheme.typography.labelLarge)
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          SeedPalette.entries.forEach { seed ->
            val selected = themeConfig.seedPalette == seed && !themeConfig.useDynamicColor
            Surface(
              shape = CircleShape,
              color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
              modifier = Modifier
                .clip(CircleShape)
                .border(
                  width = if (selected) 2.dp else 1.dp,
                  color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                  shape = CircleShape,
                )
                .clickable {
                  if (themeConfig.useDynamicColor) onUpdateDynamicColor(false)
                  onUpdateSeedPalette(seed)
                },
            ) {
              Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Box(
                  modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(Color(seed.previewHex))
                )
                Spacer(Modifier.width(6.dp))
                Text(seed.label, style = MaterialTheme.typography.labelMedium)
                if (selected) {
                  Spacer(Modifier.width(4.dp))
                  Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(14.dp))
                }
              }
            }
          }
        }
      }

      HorizontalDivider()

      // Active Color Roles Preview
      Text("Active MaterialTheme.colorScheme Tokens", style = MaterialTheme.typography.labelLarge)
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        ColorRoleSwatch(
          label = "primary",
          container = MaterialTheme.colorScheme.primary,
          content = MaterialTheme.colorScheme.onPrimary,
          modifier = Modifier.weight(1f),
        )
        ColorRoleSwatch(
          label = "primaryContainer",
          container = MaterialTheme.colorScheme.primaryContainer,
          content = MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier.weight(1f),
        )
        ColorRoleSwatch(
          label = "secondaryCont.",
          container = MaterialTheme.colorScheme.secondaryContainer,
          content = MaterialTheme.colorScheme.onSecondaryContainer,
          modifier = Modifier.weight(1f),
        )
      }
    }
  }

  val themeSnippet = """
// ui/theme/Theme.kt
@Composable
fun AppTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = ${themeConfig.useDynamicColor},
  content: @Composable () -> Unit,
) {
  val context = LocalContext.current
  val colorScheme = when {
    dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
      if (darkTheme) dynamicDarkColorScheme(context)
      else dynamicLightColorScheme(context)
    }
    darkTheme -> Dark${themeConfig.seedPalette.label}Scheme
    else -> Light${themeConfig.seedPalette.label}Scheme
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    shapes = AppShapes,
    content = content,
  )
}
  """.trimIndent()

  val mainActivitySnippet = """
// MainActivity.kt — Edge-to-Edge + MaterialTheme setup
class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge() // Draws behind status & navigation bars
    setContent {
      AppTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
          AppNavHost()
        }
      }
    }
  }
}
  """.trimIndent()

  CodeSnippetCard(title = "Theme.kt", code = themeSnippet, onCopied = onCopied)
  CodeSnippetCard(title = "MainActivity.kt (Edge-to-Edge)", code = mainActivitySnippet, onCopied = onCopied)
}

@Composable
private fun ColorRoleSwatch(
  label: String,
  container: Color,
  content: Color,
  modifier: Modifier = Modifier,
) {
  Surface(
    color = container,
    contentColor = content,
    shape = MaterialTheme.shapes.small,
    modifier = modifier,
  ) {
    Box(
      modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
      contentAlignment = Alignment.Center,
    ) {
      Text(label, style = MaterialTheme.typography.labelSmall, maxLines = 1)
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FontsSetupTab(
  themeConfig: ThemeConfig,
  onUpdateFontPreset: (FontPreset) -> Unit,
  onCopied: (String) -> Unit,
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    shape = MaterialTheme.shapes.medium,
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text("Custom FontFamily & Typography Scale", style = MaterialTheme.typography.titleMedium)
      Text(
        "Jetpack Compose supports bundled TTF/OTF variable or static fonts in res/font/ as well as Google Play Downloadable Fonts. Switch the active app font below:",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FontPreset.entries.forEach { preset ->
          FilterChip(
            selected = themeConfig.fontPreset == preset,
            onClick = { onUpdateFontPreset(preset) },
            label = { Text(preset.label) },
          )
        }
      }

      HorizontalDivider()

      Text("Live Material 3 Typography Tokens", style = MaterialTheme.typography.labelLarge)
      Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text("headlineMedium (28sp Bold)", style = MaterialTheme.typography.headlineMedium)
          Text("titleLarge (20sp Bold)", style = MaterialTheme.typography.titleLarge)
          Text("titleMedium (16sp SemiBold)", style = MaterialTheme.typography.titleMedium)
          Text(
            "bodyMedium (14sp Normal) — Ideal for explanations and dense Material 3 cards.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          Text(
            "JetBrains Mono (12.5sp) — val greeting = \"Hello Compose\"",
            fontFamily = JetBrainsMonoFamily,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }

  val bundledFontSnippet = """
// 1. Place plus_jakarta_sans.ttf & jetbrains_mono.ttf in app/src/main/res/font/
// 2. Define FontFamily & Typography in ui/theme/Type.kt
val DisplayFontFamily = FontFamily(
  Font(R.font.plus_jakarta_sans, FontWeight.Normal),
  Font(R.font.plus_jakarta_sans, FontWeight.Medium),
  Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
  Font(R.font.plus_jakarta_sans, FontWeight.Bold),
)

val AppTypography = Typography(
  headlineMedium = TextStyle(
    fontFamily = DisplayFontFamily,
    fontWeight = FontWeight.Bold,
    fontSize = 28.sp,
    lineHeight = 36.sp,
  ),
  bodyLarge = TextStyle(
    fontFamily = DisplayFontFamily,
    fontWeight = FontWeight.Normal,
    fontSize = 16.sp,
    lineHeight = 24.sp,
  ),
)
  """.trimIndent()

  val downloadableFontSnippet = """
// Alternative: Downloadable Google Fonts (androidx.compose.ui:ui-text-google-fonts)
val provider = GoogleFont.Provider(
  providerAuthority = "com.google.android.gms.fonts",
  providerPackage = "com.google.android.gms",
  certificates = R.array.com_google_android_gms_fonts_certs,
)

val InterFont = GoogleFont("Inter")
val DownloadableFamily = FontFamily(
  Font(googleFont = InterFont, fontProvider = provider, weight = FontWeight.Normal),
  Font(googleFont = InterFont, fontProvider = provider, weight = FontWeight.Bold),
)
  """.trimIndent()

  CodeSnippetCard(title = "Type.kt (Bundled res/font Setup)", code = bundledFontSnippet, onCopied = onCopied)
  CodeSnippetCard(title = "GoogleFonts.kt (Downloadable Setup)", code = downloadableFontSnippet, onCopied = onCopied)
}

@Composable
private fun NavigationSetupTab(
  onTryNavigationDemo: (String) -> Unit,
  onCopied: (String) -> Unit,
) {
  Card(
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
    shape = MaterialTheme.shapes.medium,
  ) {
    Column(
      modifier = Modifier.padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Text("Type-Safe Navigation Compose (2.8+)", style = MaterialTheme.typography.titleMedium)
      Text(
        "Modern Navigation Compose uses @Serializable objects and data classes instead of manually building route strings like \"detail/{id}\". Compile-time safety prevents missing or malformed arguments.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.small,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text("App Navigation Graph", style = MaterialTheme.typography.labelLarge)
          Text(
            "• @Serializable object CatalogRoute (Start Destination)\n" +
              "• @Serializable object FoundationsRoute (Bottom Nav)\n" +
              "• @Serializable object BookmarksRoute (Bottom Nav)\n" +
              "• @Serializable data class ComponentDetailRoute(val componentId: String)",
            style = MaterialTheme.typography.bodySmall,
            fontFamily = JetBrainsMonoFamily,
          )
        }
      }

      FilledTonalButton(
        onClick = { onTryNavigationDemo("button") },
        modifier = Modifier.fillMaxWidth(),
      ) {
        Text("Test Live Route:ComponentDetailRoute(\"button\")")
        Spacer(Modifier.width(6.dp))
        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
      }
    }
  }

  val gradleNavSnippet = """
// gradle/libs.versions.toml & app/build.gradle.kts
// plugins { alias(libs.plugins.kotlin.serialization) }
// implementation("androidx.navigation:navigation-compose:2.8.8")
// implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.8.0")
  """.trimIndent()

  val navHostSnippet = """
// navigation/AppNavHost.kt
@Serializable object CatalogRoute
@Serializable object FoundationsRoute
@Serializable data class ComponentDetailRoute(val componentId: String)

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
  NavHost(
    navController = navController,
    startDestination = CatalogRoute,
  ) {
    composable<CatalogRoute> {
      CatalogScreen(
        onOpenDetail = { id -> navController.navigate(ComponentDetailRoute(id)) }
      )
    }
    composable<ComponentDetailRoute> { backStackEntry ->
      val args = backStackEntry.toRoute<ComponentDetailRoute>()
      ComponentDetailScreen(
        componentId = args.componentId,
        onBack = { navController.navigateUp() },
      )
    }
    composable<FoundationsRoute> { FoundationsScreen() }
  }
}
  """.trimIndent()

  val bottomBarNavSnippet = """
// Connecting Material 3 NavigationBar to Type-Safe Routes
val navBackStackEntry by navController.currentBackStackEntryAsState()
val currentDestination = navBackStackEntry?.destination

NavigationBar {
  TopLevelDestinations.forEach { dest ->
    val selected = currentDestination?.hasRoute(dest.route::class) == true
    NavigationBarItem(
      selected = selected,
      onClick = {
        navController.navigate(dest.route) {
          popUpTo(navController.graph.findStartDestination().id) { saveState = true }
          launchSingleTop = true
          restoreState = true
        }
      },
      icon = { Icon(dest.selectedIcon, contentDescription = dest.label) },
      label = { Text(dest.label) },
    )
  }
}
  """.trimIndent()

  CodeSnippetCard(title = "Gradle Setup", code = gradleNavSnippet, onCopied = onCopied)
  CodeSnippetCard(title = "AppNavHost.kt (Type-Safe Routes)", code = navHostSnippet, onCopied = onCopied)
  CodeSnippetCard(title = "BottomNavigationBar.kt", code = bottomBarNavSnippet, onCopied = onCopied)
}
