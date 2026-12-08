package com.composecheatsheet.data.registry

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc

@OptIn(ExperimentalMaterial3Api::class)
fun buildContainmentDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "cards",
    name = "Card, ElevatedCard & OutlinedCard",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.material3.ElevatedCard",
    shortSummary = "Filled, elevated tonal, and outlined containers for related content.",
    explanation = "Cards group related text, media, and actions into a single scannable unit. Pass an onClick lambda directly to Card/ElevatedCard/OutlinedCard for built-in ripple and semantics.",
    whenToUse = listOf(
      "Use ElevatedCard to separate items over a flat background, Filled Card for subtle grouping, and OutlinedCard for crisp borders.",
    ),
    parameters = listOf(
      ParameterDoc("onClick: () -> Unit", "Optional overload making the entire card interactive."),
      ParameterDoc("colors: CardColors", "Configured via CardDefaults.cardColors / elevatedCardColors."),
      ParameterDoc("elevation: CardElevation", "Controls tonal surface tint + shadow height."),
    ),
    defaultSnippet = """
@Composable
fun ProjectCardDemo() {
  ElevatedCard(
    onClick = { /* Open card */ },
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(Modifier.padding(16.dp)) {
      Text("Compose Material 3", style = MaterialTheme.typography.titleMedium)
      Text("Tonal surface elevation adapts automatically in dark mode.")
    }
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var variant by remember { mutableStateOf("ElevatedCard") }
      LaunchedEffect(variant) {
        onSnippet(
          "@Composable\nfun ProjectCardDemo() {\n  $variant(\n    onClick = { /* Open details */ },\n    modifier = Modifier.fillMaxWidth(),\n  ) {\n    Column(Modifier.padding(16.dp)) {\n      Text(\"Compose Material 3\", style = MaterialTheme.typography.titleMedium)\n      Text(\"Selected variant: $variant\")\n    }\n  }\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        val inner: @Composable () -> Unit = {
          Column(Modifier.padding(14.dp)) {
            Text("$variant Surface", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(4.dp))
            Text(
              "Tap this card to test built-in Material 3 ripple feedback.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
        when (variant) {
          "ElevatedCard" -> ElevatedCard(onClick = {}, modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.elevatedCardElevation(3.dp)) { inner() }
          "Card" -> Card(onClick = {}, modifier = Modifier.fillMaxWidth()) { inner() }
          else -> OutlinedCard(onClick = {}, modifier = Modifier.fillMaxWidth()) { inner() }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          listOf("ElevatedCard", "Card", "OutlinedCard").forEach { v ->
            FilterChip(selected = variant == v, onClick = { variant = v }, label = { Text(v.removeSuffix("Card").ifEmpty { "Filled" }) })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "modal_bottom_sheet",
    name = "ModalBottomSheet",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.material3.ModalBottomSheet",
    shortSummary = "Slide-up modal sheet with drag handle, scrim, and swipe-to-dismiss.",
    explanation = "ModalBottomSheet renders in a separate window above the UI with a dimmed scrim and gesture drag handle. Simply toggle a boolean state to add or remove it from composition.",
    whenToUse = listOf(
      "Use for contextual share menus, quick filters, or secondary detail panels on mobile.",
      "To animate dismissal programmatically, call sheetState.hide() inside a coroutine before setting showSheet = false.",
    ),
    parameters = listOf(
      ParameterDoc("onDismissRequest: () -> Unit", "Invoked when user swipes down, presses Back, or taps scrim."),
      ParameterDoc("sheetState: SheetState", "Created with rememberModalBottomSheetState()."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShareBottomSheetDemo() {
  var showSheet by remember { mutableStateOf(false) }
  val sheetState = rememberModalBottomSheetState()
  Button(onClick = { showSheet = true }) { Text("Open BottomSheet") }

  if (showSheet) {
    ModalBottomSheet(
      onDismissRequest = { showSheet = false },
      sheetState = sheetState,
    ) {
      Column(Modifier.padding(24.dp)) {
        Text("Quick Actions", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Text("Swipe down or tap the background scrim to close.")
      }
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var showSheet by remember { mutableStateOf(false) }
      val sheetState = rememberModalBottomSheetState()

      Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        FilledTonalButton(onClick = { showSheet = true }) {
          Icon(Icons.Rounded.Layers, null, Modifier.size(18.dp))
          Spacer(Modifier.width(8.dp))
          Text("Open Live ModalBottomSheet")
        }
      }

      if (showSheet) {
        ModalBottomSheet(
          onDismissRequest = { showSheet = false },
          sheetState = sheetState,
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Text("Material 3 ModalBottomSheet", style = MaterialTheme.typography.titleLarge)
            Text(
              "Includes BottomSheetDefaults.DragHandle() automatically and supports predictive back gestures.",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Button(
              onClick = { showSheet = false },
              modifier = Modifier.fillMaxWidth(),
            ) {
              Text("Done")
            }
            Spacer(Modifier.height(16.dp))
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "alert_dialog",
    name = "AlertDialog",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.material3.AlertDialog",
    shortSummary = "Interruptive confirmation dialog with optional icon, title, and buttons.",
    explanation = "AlertDialog interrupts user flow for high-consequence confirmations (deleting data, discarding drafts, or requesting critical permissions).",
    whenToUse = listOf(
      "Use clear action verbs ('Delete Draft' / 'Keep Editing') instead of vague 'Yes' / 'No' buttons.",
    ),
    parameters = listOf(
      ParameterDoc("onDismissRequest: () -> Unit", "Called when user taps outside or presses hardware Back."),
      ParameterDoc("confirmButton / dismissButton", "Composable slots typically holding TextButton actions."),
      ParameterDoc("icon / title / text", "Optional slots following Material 3 centered dialog layout."),
    ),
    defaultSnippet = """
@Composable
fun DeleteConfirmDialogDemo() {
  var open by remember { mutableStateOf(false) }
  Button(onClick = { open = true }) { Text("Delete Item") }
  if (open) {
    AlertDialog(
      onDismissRequest = { open = false },
      icon = { Icon(Icons.Rounded.DeleteOutline, contentDescription = null) },
      title = { Text("Delete snippet?") },
      text = { Text("This action permanently removes the local draft.") },
      confirmButton = { TextButton(onClick = { open = false }) { Text("Delete") } },
      dismissButton = { TextButton(onClick = { open = false }) { Text("Cancel") } },
    )
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var open by remember { mutableStateOf(false) }
      Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
        Button(onClick = { open = true }) { Text("Launch AlertDialog") }
      }
      if (open) {
        AlertDialog(
          onDismissRequest = { open = false },
          icon = { Icon(Icons.Rounded.DeleteOutline, contentDescription = null) },
          title = { Text("Discard unsaved changes?") },
          text = { Text("Notice how Material 3 centers the icon above the title automatically.") },
          confirmButton = {
            TextButton(onClick = { open = false }) { Text("Discard") }
          },
          dismissButton = {
            TextButton(onClick = { open = false }) { Text("Keep Editing") }
          },
        )
      }
    },
  ),
  CheatSheetItem(
    id = "list_item",
    name = "ListItem",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.material3.ListItem",
    shortSummary = "Canonical 1-line, 2-line, and 3-line Material 3 row layout.",
    explanation = "ListItem handles official Material 3 paddings, avatar alignment, overline text, supporting text, and trailing controls without manual Row/Column nesting.",
    whenToUse = listOf(
      "Use inside LazyColumn for settings rows, inbox messages, or contact directories.",
    ),
    parameters = listOf(
      ParameterDoc("headlineContent: @Composable () -> Unit", "Required primary row title."),
      ParameterDoc("supportingContent / overlineContent", "Optional secondary text and eyebrow label."),
      ParameterDoc("leadingContent / trailingContent", "Optional avatar/icon on start and Switch/meta on end."),
    ),
    defaultSnippet = """
@Composable
fun SettingsRowDemo() {
  ListItem(
    headlineContent = { Text("Kotlin Code Formatting") },
    overlineContent = { Text("EDITOR") },
    supportingContent = { Text("2-space indentation with trailing commas") },
    leadingContent = { Icon(Icons.Rounded.Code, contentDescription = null) },
    trailingContent = { Text("v2.1") },
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var showSupporting by remember { mutableStateOf(true) }
      var showOverline by remember { mutableStateOf(true) }
      LaunchedEffect(showSupporting, showOverline) {
        val over = if (showOverline) "\n    overlineContent = { Text(\"EDITOR\") }," else ""
        val supp = if (showSupporting) "\n    supportingContent = { Text(\"2-space indentation enabled\") }," else ""
        onSnippet(
          "@Composable\nfun SettingsRowDemo() {\n  ListItem(\n    headlineContent = { Text(\"Kotlin Code Formatting\") },$over$supp\n    leadingContent = { Icon(Icons.Rounded.Code, null) },\n    trailingContent = { Icon(Icons.Rounded.Star, null) },\n  )\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ListItem(
          headlineContent = { Text("Kotlin Code Formatting") },
          overlineContent = if (showOverline) ({ Text("EDITOR") }) else null,
          supportingContent = if (showSupporting) ({ Text("2-space indentation enabled") }) else null,
          leadingContent = { Icon(Icons.Rounded.Code, contentDescription = null) },
          trailingContent = { Icon(Icons.Rounded.Star, contentDescription = null) },
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilterChip(selected = showOverline, onClick = { showOverline = !showOverline }, label = { Text("Overline") })
          FilterChip(selected = showSupporting, onClick = { showSupporting = !showSupporting }, label = { Text("Supporting") })
        }
      }
    },
  ),
  CheatSheetItem(
    id = "dividers",
    name = "Horizontal & VerticalDivider",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.material3.HorizontalDivider",
    shortSummary = "Subtle 1.dp outlineVariant separators replacing deprecated Divider.",
    explanation = "Material 3 replaces the legacy Divider with explicit HorizontalDivider and VerticalDivider composables styled with outlineVariant tokens.",
    whenToUse = listOf(
      "Prefer whitespace or tonal surface containers first; add dividers only when items lack clear boundaries.",
    ),
    parameters = listOf(
      ParameterDoc("thickness: Dp = DividerDefaults.Thickness", "Line stroke width (defaults to 1.dp)."),
      ParameterDoc("color: Color = DividerDefaults.color", "Defaults to MaterialTheme.colorScheme.outlineVariant."),
    ),
    defaultSnippet = """
@Composable
fun DividersDemo() {
  Column {
    Text("Section A")
    HorizontalDivider(Modifier.padding(vertical = 8.dp))
    Row(Modifier.height(24.dp), verticalAlignment = Alignment.CenterVertically) {
      Text("Left")
      VerticalDivider(Modifier.padding(horizontal = 12.dp))
      Text("Right")
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var thick by remember { mutableStateOf(false) }
      val stroke = if (thick) 3.dp else 1.dp
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Above HorizontalDivider", style = MaterialTheme.typography.bodySmall)
        HorizontalDivider(thickness = stroke)
        Row(
          modifier = Modifier.height(26.dp),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text("Stats: 36 Demos", style = MaterialTheme.typography.bodySmall)
          VerticalDivider(thickness = stroke, modifier = Modifier.padding(horizontal = 12.dp))
          Text("7 Categories", style = MaterialTheme.typography.bodySmall)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text("3.dp Thick Accent", style = MaterialTheme.typography.labelMedium)
          Spacer(Modifier.width(8.dp))
          Switch(checked = thick, onCheckedChange = { thick = it })
        }
      }
    },
  ),
  CheatSheetItem(
    id = "horizontal_pager",
    name = "HorizontalPager",
    category = ComponentCategory.CONTAINMENT,
    importPath = "androidx.compose.foundation.pager.HorizontalPager",
    shortSummary = "Built-in swipeable carousel/onboarding pager with snapping physics.",
    explanation = "HorizontalPager (now built directly into compose-foundation, replacing Accompanist Pager) lazily composes swipeable pages controlled via rememberPagerState { pageCount }.",
    whenToUse = listOf(
      "Use for onboarding walkthroughs, media carousels, or swipeable TabRow bodies.",
    ),
    parameters = listOf(
      ParameterDoc("state: PagerState", "Created with rememberPagerState(pageCount = { 3 })."),
      ParameterDoc("pageSpacing: Dp", "Gap between adjacent pages during swipe gestures."),
    ),
    defaultSnippet = """
@Composable
fun OnboardingPagerDemo() {
  val pagerState = rememberPagerState(pageCount = { 3 })
  HorizontalPager(state = pagerState, pageSpacing = 12.dp) { page ->
    Card(Modifier.fillMaxWidth().height(90.dp)) {
      Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Swipeable Page #${'$'}{page + 1}")
      }
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val titles = listOf("1. Swipe Left →", "2. Compose Foundation Pager", "3. Zero Extra Libraries!")
      val pagerState = rememberPagerState(pageCount = { titles.size })
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        HorizontalPager(state = pagerState, pageSpacing = 12.dp) { page ->
          Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
              .fillMaxWidth()
              .height(74.dp),
          ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(12.dp)) {
              Text(titles[page], style = MaterialTheme.typography.titleSmall)
            }
          }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          repeat(titles.size) { index ->
            Box(
              modifier = Modifier
                .size(if (pagerState.currentPage == index) 10.dp else 7.dp)
                .clip(CircleShape)
                .background(
                  if (pagerState.currentPage == index) MaterialTheme.colorScheme.primary
                  else MaterialTheme.colorScheme.outlineVariant
                )
            )
          }
        }
      }
    },
  ),
)
