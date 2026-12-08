package com.composecheatsheet.data.registry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
fun buildCommunicationDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "snackbar",
    name = "Snackbar & SnackbarHost",
    category = ComponentCategory.COMMUNICATION,
    importPath = "androidx.compose.material3.SnackbarHost",
    shortSummary = "Transient bottom feedback toast with optional Undo action.",
    explanation = "Place SnackbarHost(hostState) inside Scaffold(snackbarHost = ...) and call hostState.showSnackbar(...) from a coroutine scope to queue transient messages.",
    whenToUse = listOf(
      "Inspect the returned SnackbarResult.ActionPerformed to handle 'Undo' clicks cleanly.",
    ),
    parameters = listOf(
      ParameterDoc("message: String", "Brief single-line status text."),
      ParameterDoc("actionLabel: String?", "Optional button text such as 'Undo' or 'Retry'."),
      ParameterDoc("withDismissAction: Boolean", "Adds a trailing close 'X' icon when true."),
    ),
    defaultSnippet = """
@Composable
fun UndoSnackbarDemo() {
  val hostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  Scaffold(snackbarHost = { SnackbarHost(hostState) }) { padding ->
    Button(
      modifier = Modifier.padding(padding),
      onClick = {
        scope.launch {
          hostState.showSnackbar(message = "Item archived", actionLabel = "Undo")
        }
      },
    ) { Text("Archive") }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val hostState = remember { SnackbarHostState() }
      val scope = rememberCoroutineScope()
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(
          onClick = {
            scope.launch {
              hostState.showSnackbar(
                message = "Item archived",
                actionLabel = "Undo",
                duration = SnackbarDuration.Short,
              )
            }
          }
        ) {
          Text("Trigger Inline Snackbar")
        }
        SnackbarHost(hostState = hostState)
      }
    },
  ),
  CheatSheetItem(
    id = "progress_indicators",
    name = "ProgressIndicator (Linear & Circular)",
    category = ComponentCategory.COMMUNICATION,
    importPath = "androidx.compose.material3.LinearProgressIndicator",
    shortSummary = "Determinate and indeterminate Material 3 loading indicators.",
    explanation = "Use the overload accepting progress = { float } for determinate progress (0f..1f) to avoid unnecessary recompositions, or omit progress for indeterminate animation.",
    whenToUse = listOf(
      "Always pass progress as a lambda `{ currentProgress }` in Material 3 so progress animations skip parent recomposition.",
    ),
    parameters = listOf(
      ParameterDoc("progress: () -> Float", "Lambda returning completion fraction in 0f..1f."),
      ParameterDoc("strokeCap: StrokeCap", "Defaults to rounded caps in modern Material 3."),
    ),
    defaultSnippet = """
@Composable
fun UploadProgressDemo(progress: Float) {
  Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
    CircularProgressIndicator(progress = { progress })
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var indeterminate by remember { mutableStateOf(false) }
      var progress by remember { mutableFloatStateOf(0.65f) }

      LaunchedEffect(indeterminate) {
        val code = if (indeterminate) {
          "LinearProgressIndicator(modifier = Modifier.fillMaxWidth())\n  CircularProgressIndicator()"
        } else {
          "LinearProgressIndicator(progress = { 0.65f }, modifier = Modifier.fillMaxWidth())\n  CircularProgressIndicator(progress = { 0.65f })"
        }
        onSnippet("@Composable\nfun ProgressDemo() {\n  $code\n}")
      }

      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (indeterminate) {
          LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
          CircularProgressIndicator(modifier = Modifier.size(36.dp))
        } else {
          LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth())
          CircularProgressIndicator(progress = { progress }, modifier = Modifier.size(36.dp))
          Slider(value = progress, onValueChange = { progress = it })
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilterChip(selected = !indeterminate, onClick = { indeterminate = false }, label = { Text("Determinate") })
          FilterChip(selected = indeterminate, onClick = { indeterminate = true }, label = { Text("Indeterminate") })
        }
      }
    },
  ),
  CheatSheetItem(
    id = "badge",
    name = "BadgedBox & Badge",
    category = ComponentCategory.COMMUNICATION,
    importPath = "androidx.compose.material3.BadgedBox",
    shortSummary = "Notification dot or unread count pill anchored to an icon.",
    explanation = "BadgedBox anchors a small dot (empty Badge()) or numeric counter Badge { Text(\"3\") } to the top-end corner of navigation or toolbar icons.",
    whenToUse = listOf(
      "Cap large counts at '99+' so the badge pill doesn't obscure the underlying icon.",
    ),
    parameters = listOf(
      ParameterDoc("badge: @Composable BoxScope.() -> Unit", "Slot holding Badge() or Badge { Text(...) }."),
      ParameterDoc("content: @Composable BoxScope.() -> Unit", "Anchor icon or NavigationBarItem icon."),
    ),
    defaultSnippet = """
@Composable
fun NotificationBadgeDemo(unreadCount: Int) {
  BadgedBox(
    badge = {
      if (unreadCount > 0) {
        Badge { Text(if (unreadCount > 99) "99+" else "${'$'}unreadCount") }
      }
    }
  ) {
    Icon(Icons.Rounded.Notifications, contentDescription = "Notifications")
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var count by remember { mutableIntStateOf(4) }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        BadgedBox(
          badge = {
            if (count > 0) {
              Badge { Text("$count") }
            }
          }
        ) {
          Icon(Icons.Rounded.Notifications, contentDescription = "Alerts", modifier = Modifier.size(28.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilledTonalButton(onClick = { count++ }) { Text("+1 Alert") }
          OutlinedButton(onClick = { count = 0 }) { Text("Clear") }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "tooltip",
    name = "TooltipBox & PlainTooltip",
    category = ComponentCategory.COMMUNICATION,
    importPath = "androidx.compose.material3.TooltipBox",
    shortSummary = "Contextual hover or long-press label explaining icon-only controls.",
    explanation = "TooltipBox wraps an icon control and displays PlainTooltip (or RichTooltip with actions) on long-press, pointer hover, or tooltipState.show().",
    whenToUse = listOf(
      "Wrap every unmarked toolbar IconButton in a TooltipBox to boost discoverability.",
    ),
    parameters = listOf(
      ParameterDoc("positionProvider: PopupPositionProvider", "TooltipDefaults.rememberPlainTooltipPositionProvider()."),
      ParameterDoc("state: TooltipState", "Created via rememberTooltipState()."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IconWithTooltipDemo() {
  val tooltipState = rememberTooltipState()
  TooltipBox(
    positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
    tooltip = { PlainTooltip { Text("Inspect component docs") } },
    state = tooltipState,
  ) {
    IconButton(onClick = { }) {
      Icon(Icons.Rounded.Info, contentDescription = "Info")
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val tooltipState = rememberTooltipState(isPersistent = true)
      val scope = rememberCoroutineScope()
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        TooltipBox(
          positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
          tooltip = { PlainTooltip { Text("Long-press or tap button to preview!") } },
          state = tooltipState,
        ) {
          IconButton(onClick = { scope.launch { tooltipState.show() } }) {
            Icon(Icons.Rounded.Info, contentDescription = "Info")
          }
        }
        Spacer(Modifier.width(8.dp))
        FilledTonalButton(onClick = { scope.launch { tooltipState.show() } }) {
          Text("Show Tooltip")
        }
      }
    },
  ),
)
