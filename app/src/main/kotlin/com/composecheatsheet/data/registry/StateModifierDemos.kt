package com.composecheatsheet.data.registry

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc
import kotlinx.coroutines.delay

fun buildStateModifierDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "remember_saveable",
    name = "remember vs rememberSaveable",
    category = ComponentCategory.STATE_MODIFIERS,
    importPath = "androidx.compose.runtime.saveable.rememberSaveable",
    shortSummary = "Preserving UI state across recompositions and Android configuration changes.",
    explanation = "remember caches a value across recompositions but loses it on screen rotation or process death. rememberSaveable automatically serializes Bundle-compatible values (or custom Saver objects) across configuration changes.",
    whenToUse = listOf(
      "Use rememberSaveable for user-entered text, selected tabs, filter chips, and dialog visibility.",
      "Use plain remember for animations, scroll/coroutine scopes, or transient UI objects.",
    ),
    parameters = listOf(
      ParameterDoc("inputs: Array<out Any?>", "Keys that reset the remembered value whenever any key changes."),
      ParameterDoc("stateSaver: Saver<T, out Any>", "Custom serializer for complex data classes."),
    ),
    defaultSnippet = """
@Composable
fun CounterStateDemo() {
  // Lost on device rotation:
  var volatileCount by remember { mutableIntStateOf(0) }
  // Survives rotation & process recreation:
  var savedCount by rememberSaveable { mutableIntStateOf(0) }

  Button(onClick = { volatileCount++; savedCount++ }) {
    Text("Volatile: ${'$'}volatileCount | Saved: ${'$'}savedCount")
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var volatileCount by remember { mutableIntStateOf(0) }
      var savedCount by rememberSaveable { mutableIntStateOf(0) }
      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
          "remember: $volatileCount   •   rememberSaveable: $savedCount",
          style = MaterialTheme.typography.titleSmall,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Button(onClick = { volatileCount++; savedCount++ }) { Text("+1 Both") }
          OutlinedButton(onClick = { volatileCount = 0 }) { Text("Simulate Rotation") }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "launched_effect",
    name = "LaunchedEffect",
    category = ComponentCategory.STATE_MODIFIERS,
    importPath = "androidx.compose.runtime.LaunchedEffect",
    shortSummary = "Lifecycle-bound coroutine side-effect scoped to composition.",
    explanation = "LaunchedEffect(key) launches a coroutine when entering composition, cancels and restarts automatically whenever key changes, and cancels cleanly when leaving composition.",
    whenToUse = listOf(
      "Use LaunchedEffect for animations, timers, or one-shot Snackbar triggers driven by UI state.",
      "Never launch coroutines directly in the body of a @Composable function outside an effect or event callback.",
    ),
    parameters = listOf(
      ParameterDoc("key1: Any?", "Restarts the coroutine whenever key1 changes; use Unit to run once."),
      ParameterDoc("block: suspend CoroutineScope.() -> Unit", "Suspend lambda tied to composition lifecycle."),
    ),
    defaultSnippet = """
@Composable
fun StopwatchEffectDemo(running: Boolean) {
  var seconds by remember { mutableIntStateOf(0) }
  LaunchedEffect(running) {
    while (running) {
      delay(1_000L)
      seconds++
    }
  }
  Text("Elapsed: ${'$'}seconds s")
}
    """.trimIndent(),
    demoContent = { _ ->
      var running by remember { mutableStateOf(true) }
      var ticks by remember { mutableIntStateOf(0) }
      LaunchedEffect(running) {
        while (running) {
          delay(1000L)
          ticks++
        }
      }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text("Elapsed: ${ticks}s", style = MaterialTheme.typography.titleMedium)
        FilledTonalButton(onClick = { running = !running }) {
          Text(if (running) "Pause Effect" else "Resume Effect")
        }
      }
    },
  ),
  CheatSheetItem(
    id = "modifier_ordering",
    name = "Modifier Ordering Cheat Sheet",
    category = ComponentCategory.STATE_MODIFIERS,
    importPath = "androidx.compose.ui.Modifier",
    shortSummary = "Visual proof of why padding, clip, background, and clickable order matters.",
    explanation = "Modifiers wrap each other sequentially from outer to inner! Padding BEFORE background acts like an outer margin; padding AFTER background acts like inner content padding (and expands the clickable ripple area).",
    whenToUse = listOf(
      "Golden rule for clickable cards: outer margin padding → clip(shape) → background(color) → clickable { } → inner content padding.",
    ),
    parameters = listOf(
      ParameterDoc("padding -> background", "Creates outer margin around a tight colored box."),
      ParameterDoc("clip -> background -> clickable -> padding", "Creates a rounded pill with full-bleed ripple and inner breathing room."),
    ),
    defaultSnippet = """
@Composable
fun ClickablePillModifierOrder() {
  Box(
    modifier = Modifier
      .padding(outer = 8.dp) // 1. Outer margin
      .clip(RoundedCornerShape(16.dp)) // 2. Clip ripple & background
      .background(MaterialTheme.colorScheme.primaryContainer) // 3. Paint fill
      .clickable { /* Full pill ripples! */ } // 4. Touch & ripple
      .padding(horizontal = 20.dp, vertical = 12.dp) // 5. Inner padding
  ) {
    Text("Tap to see full-pill ripple")
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var paddingInside by remember { mutableStateOf(true) }
      LaunchedEffect(paddingInside) {
        val code = if (paddingInside) {
          "Modifier\n    .clip(MaterialTheme.shapes.medium)\n    .background(MaterialTheme.colorScheme.primaryContainer)\n    .clickable { }\n    .padding(18.dp) // Inner padding inside background!"
        } else {
          "Modifier\n    .padding(18.dp) // Outer margin BEFORE background!\n    .clip(MaterialTheme.shapes.medium)\n    .background(MaterialTheme.colorScheme.primaryContainer)\n    .clickable { }"
        }
        onSnippet("@Composable\nfun ModifierOrderDemo() {\n  Box(modifier = $code) {\n    Text(\"Tap Me\")\n  }\n}")
      }

      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        val boxModifier = if (paddingInside) {
          Modifier
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable {}
            .padding(horizontal = 24.dp, vertical = 14.dp)
        } else {
          Modifier
            .padding(horizontal = 24.dp, vertical = 14.dp)
            .clip(MaterialTheme.shapes.medium)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable {}
        }
        Box(modifier = boxModifier) {
          Text(
            text = if (paddingInside) "background → clickable → padding" else "padding → background → clickable",
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            style = MaterialTheme.typography.labelLarge,
          )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilterChip(
            selected = paddingInside,
            onClick = { paddingInside = true },
            label = { Text("Inner Padding (Pill)") },
          )
          FilterChip(
            selected = !paddingInside,
            onClick = { paddingInside = false },
            label = { Text("Outer Margin (Tight)") },
          )
        }
      }
    },
  ),
)
