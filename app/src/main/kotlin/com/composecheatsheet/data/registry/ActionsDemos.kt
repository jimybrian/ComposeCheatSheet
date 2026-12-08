package com.composecheatsheet.data.registry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CalendarViewDay
import androidx.compose.material.icons.rounded.CalendarViewWeek
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MultiChoiceSegmentedButtonRow
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
fun buildActionsDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "button",
    name = "Button",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.Button",
    shortSummary = "Filled, Tonal, Outlined, Elevated, and Text buttons for actions.",
    explanation = "Material 3 defines five button emphasis levels so users can immediately distinguish the primary call-to-action from secondary or dismissive choices.",
    whenToUse = listOf(
      "Use Filled Button at most once per section for the highest-priority action.",
      "Pair FilledTonalButton or OutlinedButton alongside a primary button for secondary actions.",
      "Use TextButton inside dialogs, cards, or toolbars for low-emphasis actions.",
    ),
    parameters = listOf(
      ParameterDoc("onClick: () -> Unit", "Invoked when the user taps the button."),
      ParameterDoc("enabled: Boolean = true", "Disables clicks and applies disabled tonal colors when false."),
      ParameterDoc("colors: ButtonColors", "Customizes container and content tokens via ButtonDefaults."),
    ),
    defaultSnippet = """
@Composable
fun ActionButtonDemo() {
  Button(onClick = { /* Confirm */ }, enabled = true) {
    Icon(Icons.Rounded.Check, null, Modifier.size(ButtonDefaults.IconSize))
    Spacer(Modifier.size(ButtonDefaults.IconSpacing))
    Text("Confirm Action")
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      val variants = listOf("Button", "FilledTonalButton", "OutlinedButton", "ElevatedButton", "TextButton")
      var selectedVariant by remember { mutableStateOf("Button") }
      var enabled by remember { mutableStateOf(true) }
      var showIcon by remember { mutableStateOf(true) }
      var clicks by remember { mutableIntStateOf(0) }

      LaunchedEffect(selectedVariant, enabled, showIcon) {
        val iconBlock = if (showIcon) {
          "    Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))\n" +
            "    Spacer(Modifier.size(ButtonDefaults.IconSpacing))\n"
        } else ""
        onSnippet(
          "@Composable\nfun ActionButtonDemo() {\n  $selectedVariant(\n    onClick = { /* Handle action */ },\n    enabled = $enabled,\n  ) {\n${iconBlock}    Text(\"Confirm Action\")\n  }\n}"
        )
      }

      Column(verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        val content: @Composable () -> Unit = {
          if (showIcon) {
            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
          }
          Text(if (clicks == 0) "Confirm Action" else "Clicked ($clicks)")
        }
        when (selectedVariant) {
          "Button" -> Button(onClick = { clicks++ }, enabled = enabled) { content() }
          "FilledTonalButton" -> FilledTonalButton(onClick = { clicks++ }, enabled = enabled) { content() }
          "OutlinedButton" -> OutlinedButton(onClick = { clicks++ }, enabled = enabled) { content() }
          "ElevatedButton" -> ElevatedButton(onClick = { clicks++ }, enabled = enabled) { content() }
          else -> TextButton(onClick = { clicks++ }, enabled = enabled) { content() }
        }

        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          variants.forEach { v ->
            FilterChip(
              selected = selectedVariant == v,
              onClick = { selectedVariant = v },
              label = { Text(v.removeSuffix("Button").ifEmpty { "Filled" }) },
            )
          }
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceEvenly,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Enabled", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(6.dp))
            Switch(checked = enabled, onCheckedChange = { enabled = it })
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Leading Icon", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(6.dp))
            Switch(checked = showIcon, onCheckedChange = { showIcon = it })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "icon_button",
    name = "IconButton",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.IconButton",
    shortSummary = "Compact 48dp touch-target icon actions and toggleable icon buttons.",
    explanation = "IconButton guarantees an accessible 48.dp minimum touch target around a 24.dp icon. Material 3 adds FilledIconButton, OutlinedIconButton, and FilledIconToggleButton.",
    whenToUse = listOf(
      "Use standard IconButton inside TopAppBar actions or text field trailing icons.",
      "Use FilledIconToggleButton for binary states such as Favorite, Bookmark, or Mute.",
    ),
    parameters = listOf(
      ParameterDoc("onClick: () -> Unit", "Callback triggered on tap."),
      ParameterDoc("checked: Boolean", "Used on Toggle variants to swap container colors automatically."),
    ),
    defaultSnippet = """
@Composable
fun FavoriteToggleDemo() {
  var favorited by remember { mutableStateOf(true) }
  FilledIconToggleButton(
    checked = favorited,
    onCheckedChange = { favorited = it },
  ) {
    Icon(
      imageVector = if (favorited) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
      contentDescription = "Toggle favorite",
    )
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var style by remember { mutableStateOf("Toggle") }
      var checked by remember { mutableStateOf(true) }

      LaunchedEffect(style, checked) {
        val code = when (style) {
          "Standard" -> "IconButton(onClick = { }) {\n  Icon(Icons.Rounded.Favorite, contentDescription = \"Favorite\")\n}"
          "Filled" -> "FilledIconButton(onClick = { }) {\n  Icon(Icons.Rounded.Favorite, contentDescription = \"Favorite\")\n}"
          "Outlined" -> "OutlinedIconButton(onClick = { }) {\n  Icon(Icons.Rounded.Favorite, contentDescription = \"Favorite\")\n}"
          else -> "var favorited by remember { mutableStateOf($checked) }\nFilledIconToggleButton(checked = favorited, onCheckedChange = { favorited = it }) {\n  Icon(if (favorited) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder, \"Favorite\")\n}"
        }
        onSnippet("@Composable\nfun IconButtonDemo() {\n  ${code.replace("\n", "\n  ")}\n}")
      }

      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        when (style) {
          "Standard" -> IconButton(onClick = { checked = !checked }) {
            Icon(Icons.Rounded.Favorite, contentDescription = "Favorite")
          }
          "Filled" -> FilledIconButton(onClick = { checked = !checked }) {
            Icon(Icons.Rounded.Favorite, contentDescription = "Favorite")
          }
          "Outlined" -> OutlinedIconButton(onClick = { checked = !checked }) {
            Icon(Icons.Rounded.Favorite, contentDescription = "Favorite")
          }
          else -> FilledIconToggleButton(checked = checked, onCheckedChange = { checked = it }) {
            Icon(
              imageVector = if (checked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
              contentDescription = "Favorite",
            )
          }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          listOf("Toggle", "Standard", "Filled", "Outlined").forEach { option ->
            FilterChip(selected = style == option, onClick = { style = option }, label = { Text(option) })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "fab",
    name = "FloatingActionButton",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.FloatingActionButton",
    shortSummary = "Prominent floating button for the primary constructive screen action.",
    explanation = "FloatingActionButton (FAB) floats above content inside Scaffold(floatingActionButton = ...). Material 3 offers Small (40dp), Regular (56dp), and Large (96dp) sizes.",
    whenToUse = listOf(
      "Reserve for positive primary actions like Compose, Create, Add, or New Note.",
      "Place in Scaffold's floatingActionButton slot so Snackbars automatically dodge it.",
    ),
    parameters = listOf(
      ParameterDoc("onClick: () -> Unit", "Primary creation callback."),
      ParameterDoc("containerColor: Color", "Defaults to MaterialTheme.colorScheme.primaryContainer."),
    ),
    defaultSnippet = """
@Composable
fun FabDemo() {
  FloatingActionButton(onClick = { /* Create item */ }) {
    Icon(Icons.Rounded.Add, contentDescription = "Create")
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var sizeVariant by remember { mutableStateOf("Regular") }
      LaunchedEffect(sizeVariant) {
        val fn = when (sizeVariant) {
          "Small" -> "SmallFloatingActionButton"
          "Large" -> "LargeFloatingActionButton"
          else -> "FloatingActionButton"
        }
        onSnippet("@Composable\nfun FabDemo() {\n  $fn(onClick = { /* Create */ }) {\n    Icon(Icons.Rounded.Add, contentDescription = \"Create\")\n  }\n}")
      }
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        when (sizeVariant) {
          "Small" -> SmallFloatingActionButton(onClick = {}) { Icon(Icons.Rounded.Add, "Create") }
          "Large" -> LargeFloatingActionButton(onClick = {}) {
            Icon(Icons.Rounded.Add, "Create", modifier = Modifier.size(36.dp))
          }
          else -> FloatingActionButton(onClick = {}) { Icon(Icons.Rounded.Add, "Create") }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          listOf("Small", "Regular", "Large").forEach { s ->
            FilterChip(selected = sizeVariant == s, onClick = { sizeVariant = s }, label = { Text(s) })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "extended_fab",
    name = "ExtendedFloatingActionButton",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.ExtendedFloatingActionButton",
    shortSummary = "FAB with an animated text label that collapses on scroll.",
    explanation = "ExtendedFloatingActionButton pairs an icon and a text label, smoothly collapsing to an icon-only FAB when expanded is set to false (typically driven by LazyListState).",
    whenToUse = listOf(
      "Bind expanded = listState.firstVisibleItemIndex == 0 to collapse smoothly while scrolling down.",
    ),
    parameters = listOf(
      ParameterDoc("expanded: Boolean", "Animates between icon + label and collapsed icon-only FAB."),
      ParameterDoc("icon / text", "Composable slots for the 24dp icon and action text."),
    ),
    defaultSnippet = """
@Composable
fun ComposeMessageFab(expanded: Boolean) {
  ExtendedFloatingActionButton(
    onClick = { /* New draft */ },
    expanded = expanded,
    icon = { Icon(Icons.Rounded.Edit, contentDescription = null) },
    text = { Text("New Snippet") },
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var expanded by remember { mutableStateOf(true) }
      LaunchedEffect(expanded) {
        onSnippet(
          "@Composable\nfun ComposeMessageFab() {\n  ExtendedFloatingActionButton(\n    onClick = { /* New draft */ },\n    expanded = $expanded,\n    icon = { Icon(Icons.Rounded.Edit, contentDescription = null) },\n    text = { Text(\"New Snippet\") },\n  )\n}"
        )
      }
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        ExtendedFloatingActionButton(
          onClick = { expanded = !expanded },
          expanded = expanded,
          icon = { Icon(Icons.Rounded.Edit, contentDescription = null) },
          text = { Text("New Snippet") },
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text("Expanded State", style = MaterialTheme.typography.labelMedium)
          Spacer(Modifier.width(8.dp))
          Switch(checked = expanded, onCheckedChange = { expanded = it })
        }
      }
    },
  ),
  CheatSheetItem(
    id = "single_segmented_button",
    name = "SingleChoiceSegmentedButton",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.SingleChoiceSegmentedButtonRow",
    shortSummary = "Connected pill strip for selecting one mutually exclusive view or mode.",
    explanation = "SingleChoiceSegmentedButtonRow groups 2 to 5 mutually exclusive choices into a connected pill bar using SegmentedButtonDefaults.itemShape(index, count).",
    whenToUse = listOf(
      "Ideal for switching calendar density (Day / Week / Month) or sorting modes.",
      "Keep labels short (1 word) so segments never wrap onto two lines.",
    ),
    parameters = listOf(
      ParameterDoc("selected: Boolean", "Highlights the active segment and animates the leading checkmark."),
      ParameterDoc("shape: Shape", "Computed via SegmentedButtonDefaults.itemShape(index, count)."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewSwitcherDemo() {
  var selectedIndex by remember { mutableIntStateOf(0) }
  val options = listOf("Day", "Week", "Month")
  SingleChoiceSegmentedButtonRow {
    options.forEachIndexed { index, label ->
      SegmentedButton(
        selected = selectedIndex == index,
        onClick = { selectedIndex = index },
        shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
      ) { Text(label) }
    }
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var selectedIndex by remember { mutableIntStateOf(0) }
      val options = listOf(
        "Day" to Icons.Rounded.CalendarViewDay,
        "Week" to Icons.Rounded.CalendarViewWeek,
        "Month" to Icons.Rounded.CalendarMonth,
      )
      LaunchedEffect(selectedIndex) {
        onSnippet(
          "@OptIn(ExperimentalMaterial3Api::class)\n@Composable\nfun ViewSwitcherDemo() {\n  var selectedIndex by remember { mutableIntStateOf($selectedIndex) }\n  val options = listOf(\"Day\", \"Week\", \"Month\")\n  SingleChoiceSegmentedButtonRow {\n    options.forEachIndexed { index, label ->\n      SegmentedButton(\n        selected = selectedIndex == index,\n        onClick = { selectedIndex = index },\n        shape = SegmentedButtonDefaults.itemShape(index, options.size),\n      ) { Text(label) }\n    }\n  }\n}"
        )
      }
      SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        options.forEachIndexed { index, (label, icon) ->
          SegmentedButton(
            selected = selectedIndex == index,
            onClick = { selectedIndex = index },
            shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
            icon = {
              SegmentedButtonDefaults.Icon(active = selectedIndex == index) {
                Icon(icon, null, Modifier.size(16.dp))
              }
            },
          ) { Text(label) }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "multi_segmented_button",
    name = "MultiChoiceSegmentedButton",
    category = ComponentCategory.ACTIONS,
    importPath = "androidx.compose.material3.MultiChoiceSegmentedButtonRow",
    shortSummary = "Connected pill strip allowing multiple simultaneous selections.",
    explanation = "MultiChoiceSegmentedButtonRow works like a grouped row of checkboxes or filter chips inside a unified Material 3 pill outline.",
    whenToUse = listOf(
      "Use for multi-select formatting bars (Bold / Italic / Code) or price tier filters.",
    ),
    parameters = listOf(
      ParameterDoc("checked: Boolean", "Whether the current segment is included in the active selection."),
      ParameterDoc("onCheckedChange: (Boolean) -> Unit", "Toggles selection state for this segment."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MultiFilterSegmentedDemo() {
  val checked = remember { mutableStateListOf(true, false, true) }
  val labels = listOf("Kotlin", "Compose", "M3")
  MultiChoiceSegmentedButtonRow {
    labels.forEachIndexed { i, label ->
      SegmentedButton(
        checked = checked[i],
        onCheckedChange = { checked[i] = it },
        shape = SegmentedButtonDefaults.itemShape(i, labels.size),
      ) { Text(label) }
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val checked = remember { mutableStateListOf(true, false, true) }
      val labels = listOf("Kotlin", "Compose", "M3")
      MultiChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        labels.forEachIndexed { i, label ->
          SegmentedButton(
            checked = checked[i],
            onCheckedChange = { checked[i] = it },
            shape = SegmentedButtonDefaults.itemShape(i, labels.size),
          ) { Text(label) }
        }
      }
    },
  ),
)
