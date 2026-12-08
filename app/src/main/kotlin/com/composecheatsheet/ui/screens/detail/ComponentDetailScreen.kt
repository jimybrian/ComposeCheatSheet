package com.composecheatsheet.ui.screens.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.composecheatsheet.data.registry.ComponentCatalogRegistry
import com.composecheatsheet.ui.components.CodeSnippetCard
import com.composecheatsheet.ui.components.ExplanationAndParametersCard
import com.composecheatsheet.ui.theme.JetBrainsMonoFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentDetailScreen(
  componentId: String,
  isBookmarked: Boolean,
  onToggleBookmark: () -> Unit,
  onBack: () -> Unit,
  onShowMessage: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val item = remember(componentId) { ComponentCatalogRegistry.findById(componentId) }

  if (item == null) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
      Text("Component not found: $componentId")
    }
    return
  }

  var activeSnippet by remember(item.id) { mutableStateOf(item.defaultSnippet) }

  Column(modifier = modifier.fillMaxSize()) {
    TopAppBar(
      navigationIcon = {
        IconButton(onClick = onBack) {
          Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
        }
      },
      title = {
        Column {
          Text(
            text = item.name,
            style = MaterialTheme.typography.titleLarge,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = item.importPath,
            fontFamily = JetBrainsMonoFamily,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      },
      actions = {
        IconButton(onClick = onToggleBookmark) {
          Icon(
            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
            contentDescription = if (isBookmarked) "Remove bookmark" else "Save snippet",
            tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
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
      // 1. Live Interactive Playground Card
      Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainer,
        tonalElevation = 2.dp,
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = "LIVE INTERACTIVE PLAYGROUND",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )
          item.demoContent { updatedCode ->
            activeSnippet = updatedCode
          }
        }
      }

      // 2. Explanation, Usage Tips & Key Parameters
      ExplanationAndParametersCard(
        explanation = item.explanation,
        whenToUse = item.whenToUse,
        parameters = item.parameters,
      )

      // 3. Syntax-Highlighted Copyable Kotlin Snippet
      CodeSnippetCard(
        title = "Kotlin • ${item.name}",
        code = activeSnippet,
        onCopied = { onShowMessage("Copied ${item.name} Kotlin snippet") },
      )

      Spacer(Modifier.height(16.dp))
    }
  }
}
