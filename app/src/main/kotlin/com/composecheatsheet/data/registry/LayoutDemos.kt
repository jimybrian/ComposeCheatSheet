package com.composecheatsheet.data.registry

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
fun buildLayoutDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "row_column_box",
    name = "Row, Column & Box",
    category = ComponentCategory.LAYOUT,
    importPath = "androidx.compose.foundation.layout.Row",
    shortSummary = "The three core building blocks for horizontal, vertical, and stacked Z-order layouts.",
    explanation = "Row arranges children horizontally (horizontalArrangement + verticalAlignment), Column arranges vertically, and Box stacks children along the Z-axis (contentAlignment).",
    whenToUse = listOf(
      "Prefer Arrangement.spacedBy(8.dp) over sprinkling Spacer() elements between every child.",
    ),
    parameters = listOf(
      ParameterDoc("horizontalArrangement", "SpaceBetween, SpaceEvenly, Center, Start, or spacedBy(dp)."),
      ParameterDoc("verticalAlignment", "Alignment.CenterVertically, Top, or Bottom."),
    ),
    defaultSnippet = """
@Composable
fun RowArrangementDemo() {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Box(Modifier.size(36.dp).background(MaterialTheme.colorScheme.primary))
    Box(Modifier.size(36.dp).background(MaterialTheme.colorScheme.secondary))
    Box(Modifier.size(36.dp).background(MaterialTheme.colorScheme.tertiary))
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var mode by remember { mutableStateOf("SpaceBetween") }
      val arrangement = when (mode) {
        "SpaceBetween" -> Arrangement.SpaceBetween
        "SpaceEvenly" -> Arrangement.SpaceEvenly
        else -> Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
      }
      LaunchedEffect(mode) {
        val expr = if (mode == "spacedBy") "Arrangement.spacedBy(10.dp)" else "Arrangement.$mode"
        onSnippet(
          "@Composable\nfun RowArrangementDemo() {\n  Row(\n    modifier = Modifier.fillMaxWidth(),\n    horizontalArrangement = $expr,\n  ) {\n    repeat(3) { ChipBox(it) }\n  }\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
          modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface, MaterialTheme.shapes.small)
            .padding(12.dp),
          horizontalArrangement = arrangement,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          listOf("A", "B", "C").forEach { label ->
            Box(
              modifier = Modifier
                .size(38.dp)
                .clip(MaterialTheme.shapes.small)
                .background(MaterialTheme.colorScheme.primaryContainer),
              contentAlignment = Alignment.Center,
            ) {
              Text(label, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
          }
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
          listOf("SpaceBetween", "SpaceEvenly", "spacedBy").forEach { m ->
            FilterChip(selected = mode == m, onClick = { mode = m }, label = { Text(m) })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "flow_row",
    name = "FlowRow & FlowColumn",
    category = ComponentCategory.LAYOUT,
    importPath = "androidx.compose.foundation.layout.FlowRow",
    shortSummary = "Auto-wrapping flex row/column for dynamic tags, chips, and responsive grids.",
    explanation = "FlowRow automatically wraps overflowing items onto new lines without horizontal scrolling, making it ideal for tag clouds and responsive chip bars.",
    whenToUse = listOf(
      "Use maxItemsInEachRow or Modifier.weight(1f) inside FlowRow to create responsive card grids.",
    ),
    parameters = listOf(
      ParameterDoc("horizontalArrangement", "Spacing and alignment across each wrapped row."),
      ParameterDoc("verticalArrangement", "Vertical spacing between wrapped lines."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WrappingTagsDemo(tags: List<String>) {
  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    tags.forEach { tag -> AssistChip(onClick = { }, label = { Text(tag) }) }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var count by remember { mutableIntStateOf(5) }
      val allTags = listOf("#Kotlin", "#JetpackCompose", "#Material3", "#Coroutines", "#NavHost", "#DataStore", "#Android15")
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          allTags.take(count).forEach { tag ->
            AssistChip(onClick = {}, label = { Text(tag) })
          }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilledTonalButton(onClick = { if (count < allTags.size) count++ }) { Text("+ Add Tag") }
          OutlinedButton(onClick = { if (count > 2) count-- }) { Text("- Remove") }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "lazy_column",
    name = "LazyColumn",
    category = ComponentCategory.LAYOUT,
    importPath = "androidx.compose.foundation.lazy.LazyColumn",
    shortSummary = "Virtualized scrolling vertical list replacing RecyclerView.",
    explanation = "LazyColumn composes and lays out only the items currently visible on screen. Always supply a stable key = { item.id } so state and animations track items across insertions or shuffles.",
    whenToUse = listOf(
      "Never place an unbounded LazyColumn inside a verticalScroll Column—Compose throws an infinite height constraint exception.",
    ),
    parameters = listOf(
      ParameterDoc("contentPadding: PaddingValues", "Pads list content without clipping overscroll at the edges."),
      ParameterDoc("items(list, key = { it.id })", "DSL extension defining stable item identity."),
    ),
    defaultSnippet = """
@Composable
fun KeyedLazyColumnDemo(messages: List<String>) {
  LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    items(items = messages, key = { it }) { msg ->
      Surface(shape = MaterialTheme.shapes.small, tonalElevation = 2.dp) {
        Text(msg, Modifier.fillMaxWidth().padding(12.dp))
      }
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val itemsList = remember {
        mutableStateListOf("1. Always provide stable item keys", "2. Use contentPadding for edge insets", "3. Avoid nested same-axis scrolls")
      }
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LazyColumn(
          modifier = Modifier
            .fillMaxWidth()
            .height(125.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          items(items = itemsList, key = { it }) { row ->
            Surface(
              color = MaterialTheme.colorScheme.surface,
              shape = MaterialTheme.shapes.small,
            ) {
              Text(
                text = row,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(10.dp),
              )
            }
          }
        }
        FilledTonalButton(onClick = { itemsList.shuffle() }) {
          Text("Shuffle Keyed Items")
        }
      }
    },
  ),
  CheatSheetItem(
    id = "lazy_vertical_grid",
    name = "LazyVerticalGrid",
    category = ComponentCategory.LAYOUT,
    importPath = "androidx.compose.foundation.lazy.grid.LazyVerticalGrid",
    shortSummary = "Fixed or adaptive multi-column scrolling grid.",
    explanation = "LazyVerticalGrid arranges items into GridCells.Fixed(count) or GridCells.Adaptive(minSize = 150.dp), automatically expanding column count on foldables and tablets.",
    whenToUse = listOf(
      "Prefer GridCells.Adaptive(minSize = 160.dp) over hardcoded 2-column grids so large screens show 3–4 columns naturally.",
    ),
    parameters = listOf(
      ParameterDoc("columns: GridCells", "GridCells.Fixed(n) or GridCells.Adaptive(minSize)."),
      ParameterDoc("horizontalArrangement / verticalArrangement", "Gaps between grid cells."),
    ),
    defaultSnippet = """
@Composable
fun AdaptivePhotoGridDemo() {
  LazyVerticalGrid(
    columns = GridCells.Adaptive(minSize = 120.dp),
    contentPadding = PaddingValues(12.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    items(6) { index ->
      Card { Text("Tile #${'$'}{index + 1}", Modifier.padding(16.dp)) }
    }
  }
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var cols by remember { mutableIntStateOf(2) }
      LaunchedEffect(cols) {
        onSnippet(
          "@Composable\nfun GridDemo() {\n  LazyVerticalGrid(\n    columns = GridCells.Fixed($cols),\n    horizontalArrangement = Arrangement.spacedBy(8.dp),\n    verticalArrangement = Arrangement.spacedBy(8.dp),\n  ) {\n    items(6) { idx -> Card { Text(\"Tile #${'$'}idx\", Modifier.padding(12.dp)) } }\n  }\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        LazyVerticalGrid(
          columns = GridCells.Fixed(cols),
          modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
          horizontalArrangement = Arrangement.spacedBy(6.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
          contentPadding = PaddingValues(2.dp),
        ) {
          items(6) { idx ->
            Surface(
              color = MaterialTheme.colorScheme.secondaryContainer,
              shape = MaterialTheme.shapes.small,
            ) {
              Box(modifier = Modifier.padding(10.dp), contentAlignment = Alignment.Center) {
                Text("Cell ${idx + 1}", style = MaterialTheme.typography.labelMedium)
              }
            }
          }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          listOf(2, 3).forEach { c ->
            FilterChip(selected = cols == c, onClick = { cols = c }, label = { Text("Fixed($c)") })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "scaffold",
    name = "Scaffold",
    category = ComponentCategory.LAYOUT,
    importPath = "androidx.compose.material3.Scaffold",
    shortSummary = "Top-level Material 3 screen skeleton coordinating bars, FAB, Snackbar, and insets.",
    explanation = "Scaffold wires topBar, bottomBar, floatingActionButton, and snackbarHost together and passes innerPadding to your body lambda so content never hides behind bars or system cutouts.",
    whenToUse = listOf(
      "Always apply Modifier.padding(innerPadding) (or consumeWindowInsets) to the root container inside Scaffold's content lambda.",
    ),
    parameters = listOf(
      ParameterDoc("topBar / bottomBar", "Slots for TopAppBar and NavigationBar."),
      ParameterDoc("floatingActionButton / snackbarHost", "Coordinated floating overlays."),
      ParameterDoc("content: (PaddingValues) -> Unit", "Main body receiving exact bar & system inset paddings."),
    ),
    defaultSnippet = """
@Composable
fun ScreenScaffoldBlueprint() {
  Scaffold(
    topBar = { TopAppBar(title = { Text("My Screen") }) },
    floatingActionButton = {
      FloatingActionButton(onClick = { }) { Icon(Icons.Rounded.Add, "Add") }
    },
  ) { innerPadding ->
    Box(Modifier.fillMaxSize().padding(innerPadding)) {
      Text("Body respects innerPadding automatically")
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var showFab by remember { mutableStateOf(true) }
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Scaffold(
          modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clip(MaterialTheme.shapes.medium),
          contentWindowInsets = WindowInsets(0, 0, 0, 0),
          topBar = {
            Surface(color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
              Text("Mini Scaffold topBar", style = MaterialTheme.typography.labelMedium, modifier = Modifier.padding(8.dp))
            }
          },
          floatingActionButton = {
            if (showFab) {
              FloatingActionButton(onClick = {}, modifier = Modifier.size(40.dp)) {
                Icon(Icons.Rounded.Add, "Add", modifier = Modifier.size(18.dp))
              }
            }
          },
        ) { innerPadding ->
          Box(
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding),
            contentAlignment = Alignment.Center,
          ) {
            Text("Body with innerPadding applied", style = MaterialTheme.typography.bodySmall)
          }
        }
        FilterChip(
          selected = showFab,
          onClick = { showFab = !showFab },
          label = { Text("Toggle floatingActionButton Slot") },
        )
      }
    },
  ),
)
