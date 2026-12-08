package com.composecheatsheet.data.registry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc

@OptIn(ExperimentalMaterial3Api::class)
fun buildNavigationDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "top_app_bar",
    name = "TopAppBar & CenterAlignedTopAppBar",
    category = ComponentCategory.NAVIGATION,
    importPath = "androidx.compose.material3.TopAppBar",
    shortSummary = "Material 3 screen headers supporting navigation icons, actions, and scroll behavior.",
    explanation = "Material 3 offers four top bar variants: TopAppBar (small left-aligned), CenterAlignedTopAppBar, MediumTopAppBar, and LargeTopAppBar. Connect scrollBehavior to Modifier.nestedScroll() on Scaffold.",
    whenToUse = listOf(
      "Use CenterAlignedTopAppBar for top-level brand screens and standard TopAppBar for deeper detail destinations.",
    ),
    parameters = listOf(
      ParameterDoc("title: @Composable () -> Unit", "Screen heading text."),
      ParameterDoc("navigationIcon / actions", "Leading back/drawer button and trailing IconButtons."),
      ParameterDoc("scrollBehavior: TopAppBarScrollBehavior?", "Pinned, enterAlways, or exitUntilCollapsed scroll physics."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailTopBarDemo(onBack: () -> Unit) {
  TopAppBar(
    title = { Text("Screen Title") },
    navigationIcon = {
      IconButton(onClick = onBack) {
        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
      }
    },
    actions = {
      IconButton(onClick = { }) { Icon(Icons.Rounded.Search, contentDescription = "Search") }
    },
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var centered by remember { mutableStateOf(false) }
      LaunchedEffect(centered) {
        val fn = if (centered) "CenterAlignedTopAppBar" else "TopAppBar"
        onSnippet(
          "@OptIn(ExperimentalMaterial3Api::class)\n@Composable\nfun HeaderDemo() {\n  $fn(\n    title = { Text(\"Compose Reference\") },\n    navigationIcon = {\n      IconButton(onClick = { }) { Icon(Icons.Rounded.Menu, \"Menu\") }\n    },\n    actions = {\n      IconButton(onClick = { }) { Icon(Icons.Rounded.Search, \"Search\") }\n    },\n  )\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (centered) {
          CenterAlignedTopAppBar(
            title = { Text("Compose Reference", style = MaterialTheme.typography.titleMedium) },
            navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Rounded.Menu, "Menu") } },
            actions = { IconButton(onClick = {}) { Icon(Icons.Rounded.Search, "Search") } },
            windowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier.clip(MaterialTheme.shapes.small),
          )
        } else {
          TopAppBar(
            title = { Text("Compose Reference", style = MaterialTheme.typography.titleMedium) },
            navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back") } },
            actions = { IconButton(onClick = {}) { Icon(Icons.Rounded.Search, "Search") } },
            windowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier.clip(MaterialTheme.shapes.small),
          )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          FilterChip(selected = !centered, onClick = { centered = false }, label = { Text("TopAppBar") })
          FilterChip(selected = centered, onClick = { centered = true }, label = { Text("CenterAligned") })
        }
      }
    },
  ),
  CheatSheetItem(
    id = "navigation_bar",
    name = "NavigationBar",
    category = ComponentCategory.NAVIGATION,
    importPath = "androidx.compose.material3.NavigationBar",
    shortSummary = "Bottom navigation bar for 3–5 top-level destinations with pill indicator.",
    explanation = "NavigationBar replaces the Material 2 BottomNavigation with a taller bar, tonal surface container, and active stadium pill indicator around the selected icon.",
    whenToUse = listOf(
      "Use on compact phone widths for 3 to 5 primary destinations; switch to NavigationRail on tablets.",
    ),
    parameters = listOf(
      ParameterDoc("selected: Boolean", "Animates the pill indicator around the active item."),
      ParameterDoc("alwaysShowLabel: Boolean = true", "Set false to show labels only for the active tab."),
    ),
    defaultSnippet = """
@Composable
fun BottomNavDemo() {
  var selected by remember { mutableIntStateOf(0) }
  val items = listOf("Home" to Icons.Rounded.Home, "Explore" to Icons.Rounded.Explore, "Profile" to Icons.Rounded.Person)
  NavigationBar {
    items.forEachIndexed { index, (label, icon) ->
      NavigationBarItem(
        selected = selected == index,
        onClick = { selected = index },
        icon = { Icon(icon, contentDescription = label) },
        label = { Text(label) },
      )
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var selected by remember { mutableIntStateOf(0) }
      var alwaysShowLabel by remember { mutableStateOf(true) }
      val items = listOf(
        "Home" to Icons.Rounded.Home,
        "Explore" to Icons.Rounded.Explore,
        "Saved" to Icons.Rounded.Bookmark,
      )
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        NavigationBar(
          windowInsets = WindowInsets(0, 0, 0, 0),
          modifier = Modifier.clip(MaterialTheme.shapes.medium),
        ) {
          items.forEachIndexed { index, (label, icon) ->
            NavigationBarItem(
              selected = selected == index,
              onClick = { selected = index },
              alwaysShowLabel = alwaysShowLabel,
              icon = { Icon(icon, contentDescription = label) },
              label = { Text(label) },
            )
          }
        }
        FilterChip(
          selected = alwaysShowLabel,
          onClick = { alwaysShowLabel = !alwaysShowLabel },
          label = { Text("alwaysShowLabel = $alwaysShowLabel") },
        )
      }
    },
  ),
  CheatSheetItem(
    id = "navigation_drawer",
    name = "ModalNavigationDrawer",
    category = ComponentCategory.NAVIGATION,
    importPath = "androidx.compose.material3.ModalNavigationDrawer",
    shortSummary = "Slide-out side drawer with pill-shaped NavigationDrawerItem rows.",
    explanation = "ModalNavigationDrawer wraps screen content and opens a ModalDrawerSheet via rememberDrawerState(DrawerValue.Closed). Inside the sheet, use NavigationDrawerItem for active pill styling.",
    whenToUse = listOf(
      "Use when an app has 5+ top-level sections or account-switching menus.",
    ),
    parameters = listOf(
      ParameterDoc("drawerState: DrawerState", "Controlled via drawerState.open() / close() in a coroutine."),
      ParameterDoc("drawerContent: @Composable () -> Unit", "Slot containing ModalDrawerSheet and NavigationDrawerItems."),
    ),
    defaultSnippet = """
@Composable
fun DrawerSheetItemsDemo() {
  var selected by remember { mutableIntStateOf(0) }
  ModalDrawerSheet {
    Spacer(Modifier.height(12.dp))
    NavigationDrawerItem(
      label = { Text("Dashboard") },
      selected = selected == 0,
      onClick = { selected = 0 },
      icon = { Icon(Icons.Rounded.Home, null) },
      modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
    )
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var selected by remember { mutableIntStateOf(0) }
      val entries = listOf(
        "Home" to Icons.Rounded.Home,
        "Settings" to Icons.Rounded.Settings,
      )
      ModalDrawerSheet(
        windowInsets = WindowInsets(0, 0, 0, 0),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Spacer(Modifier.height(8.dp))
        entries.forEachIndexed { index, (label, icon) ->
          NavigationDrawerItem(
            label = { Text(label) },
            selected = selected == index,
            onClick = { selected = index },
            icon = { Icon(icon, contentDescription = null) },
            badge = if (index == 0) ({ Text("12") }) else null,
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding),
          )
        }
        Spacer(Modifier.height(8.dp))
      }
    },
  ),
  CheatSheetItem(
    id = "tab_row",
    name = "PrimaryTabRow",
    category = ComponentCategory.NAVIGATION,
    importPath = "androidx.compose.material3.PrimaryTabRow",
    shortSummary = "Horizontal sibling tabs with animated pill underline indicator.",
    explanation = "PrimaryTabRow organizes peer content categories inside the same screen (such as Overview, Specs, and Reviews). Pair with HorizontalPager for swipe synchronization.",
    whenToUse = listOf(
      "Use PrimaryTabRow for 2–4 fixed tabs, or PrimaryScrollableTabRow when tab titles exceed screen width.",
    ),
    parameters = listOf(
      ParameterDoc("selectedTabIndex: Int", "Zero-based index of the currently active tab."),
      ParameterDoc("tabs: @Composable () -> Unit", "Row of Tab(selected, onClick, text, icon) composables."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SiblingTabsDemo() {
  var index by remember { mutableIntStateOf(0) }
  val titles = listOf("Overview", "Parameters", "Preview")
  PrimaryTabRow(selectedTabIndex = index) {
    titles.forEachIndexed { i, title ->
      Tab(selected = index == i, onClick = { index = i }, text = { Text(title) })
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var index by remember { mutableIntStateOf(0) }
      val titles = listOf("Overview", "Parameters", "Preview")
      Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        PrimaryTabRow(
          selectedTabIndex = index,
          modifier = Modifier.clip(MaterialTheme.shapes.small),
        ) {
          titles.forEachIndexed { i, title ->
            Tab(
              selected = index == i,
              onClick = { index = i },
              text = { Text(title) },
            )
          }
        }
        Text(
          "Showing content for: ${titles[index]}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    },
  ),
  CheatSheetItem(
    id = "search_bar",
    name = "DockedSearchBar",
    category = ComponentCategory.NAVIGATION,
    importPath = "androidx.compose.material3.DockedSearchBar",
    shortSummary = "Expandable Material 3 pill search bar with live suggestion dropdown.",
    explanation = "Material 3 provides SearchBar (expands full-screen) and DockedSearchBar (expands an anchored card below the pill) powered by SearchBarDefaults.InputField.",
    whenToUse = listOf(
      "Use DockedSearchBar on tablets or inside catalog screens where full-screen takeover feels heavy.",
    ),
    parameters = listOf(
      ParameterDoc("inputField: @Composable () -> Unit", "SearchBarDefaults.InputField(query, onQueryChange, ...)."),
      ParameterDoc("expanded: Boolean", "Controls visibility of the suggestion results container."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentSearchBarDemo() {
  var query by rememberSaveable { mutableStateOf("") }
  var expanded by rememberSaveable { mutableStateOf(false) }
  DockedSearchBar(
    inputField = {
      SearchBarDefaults.InputField(
        query = query,
        onQueryChange = { query = it },
        onSearch = { expanded = false },
        expanded = expanded,
        onExpandedChange = { expanded = it },
        placeholder = { Text("Search composables...") },
        leadingIcon = { Icon(Icons.Rounded.Search, null) },
      )
    },
    expanded = expanded,
    onExpandedChange = { expanded = it },
  ) {
    ListItem(headlineContent = { Text("Suggestion: Button") })
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var query by remember { mutableStateOf("") }
      var expanded by remember { mutableStateOf(false) }
      val suggestions = listOf("Button", "OutlinedTextField", "ModalBottomSheet", "NavHost")
        .filter { it.contains(query, ignoreCase = true) }

      DockedSearchBar(
        inputField = {
          SearchBarDefaults.InputField(
            query = query,
            onQueryChange = { query = it },
            onSearch = { expanded = false },
            expanded = expanded,
            onExpandedChange = { expanded = it },
            placeholder = { Text("Tap to see suggestions...") },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
            trailingIcon = if (query.isNotEmpty() || expanded) {
              {
                IconButton(onClick = { query = ""; expanded = false }) {
                  Icon(Icons.Rounded.Close, contentDescription = "Clear")
                }
              }
            } else null,
          )
        },
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.fillMaxWidth(),
      ) {
        suggestions.take(3).forEach { match ->
          ListItem(
            headlineContent = { Text(match) },
            modifier = Modifier.padding(horizontal = 4.dp),
          )
        }
      }
    },
  ),
)
