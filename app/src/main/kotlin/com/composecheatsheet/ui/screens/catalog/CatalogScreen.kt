package com.composecheatsheet.ui.screens.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ThemeConfig
import com.composecheatsheet.model.ThemeMode
import com.composecheatsheet.ui.components.ComponentListCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
  items: List<CheatSheetItem>,
  totalCount: Int,
  searchQuery: String,
  selectedCategory: ComponentCategory?,
  bookmarks: Set<String>,
  themeConfig: ThemeConfig,
  onSearchQueryChange: (String) -> Unit,
  onSelectCategory: (ComponentCategory?) -> Unit,
  onOpenComponent: (String) -> Unit,
  onToggleBookmark: (String) -> Unit,
  onToggleDarkMode: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    TopAppBar(
      title = {
        Column {
          Text("Compose Cheat Sheet", style = MaterialTheme.typography.titleLarge)
          Text(
            text = "Material 3 • $totalCount Interactive Demos",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      },
      actions = {
        val isDark = themeConfig.mode == ThemeMode.DARK
        IconButton(onClick = onToggleDarkMode) {
          Icon(
            imageVector = if (isDark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
            contentDescription = "Toggle Dark Theme",
          )
        }
      },
    )

    // Material 3 Pill Search Input
    OutlinedTextField(
      value = searchQuery,
      onValueChange = onSearchQueryChange,
      placeholder = { Text("Search Button, TextField, NavHost, Modifier...") },
      leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
      trailingIcon = if (searchQuery.isNotEmpty()) {
        {
          IconButton(onClick = { onSearchQueryChange("") }) {
            Icon(Icons.Rounded.Close, contentDescription = "Clear search")
          }
        }
      } else null,
      singleLine = true,
      shape = CircleShape,
      colors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
      ),
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp),
    )

    // Category FilterChips Strip
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      item {
        FilterChip(
          selected = selectedCategory == null,
          onClick = { onSelectCategory(null) },
          label = { Text("All") },
          leadingIcon = if (selectedCategory == null) {
            { Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
          } else null,
        )
      }
      items(ComponentCategory.entries) { category ->
        val selected = selectedCategory == category
        FilterChip(
          selected = selected,
          onClick = { onSelectCategory(if (selected) null else category) },
          label = { Text(category.label) },
          leadingIcon = if (selected) {
            { Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp)) }
          } else null,
        )
      }
    }

    if (items.isEmpty()) {
      Box(
        modifier = Modifier
          .fillMaxSize()
          .padding(32.dp),
        contentAlignment = Alignment.Center,
      ) {
        Text(
          text = "No composables match \"$searchQuery\".",
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
      }
    } else {
      LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxSize(),
      ) {
        items(items = items, key = { it.id }) { item ->
          ComponentListCard(
            item = item,
            isBookmarked = item.id in bookmarks,
            onClick = { onOpenComponent(item.id) },
            onToggleBookmark = { onToggleBookmark(item.id) },
          )
        }
      }
    }
  }
}
