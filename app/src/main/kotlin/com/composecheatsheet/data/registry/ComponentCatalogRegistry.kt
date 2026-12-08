package com.composecheatsheet.data.registry

import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory

object ComponentCatalogRegistry {

  val allItems: List<CheatSheetItem> by lazy {
    buildActionsDemos() +
      buildInputsDemos() +
      buildContainmentDemos() +
      buildCommunicationDemos() +
      buildNavigationDemos() +
      buildLayoutDemos() +
      buildStateModifierDemos()
  }

  fun findById(id: String): CheatSheetItem? = allItems.firstOrNull { it.id == id }

  fun filterItems(
    query: String,
    category: ComponentCategory?,
    onlyIds: Set<String>? = null,
  ): List<CheatSheetItem> {
    val normalized = query.trim().lowercase()
    return allItems.filter { item ->
      val matchesIds = onlyIds == null || item.id in onlyIds
      val matchesCategory = category == null || item.category == category
      val matchesQuery = normalized.isEmpty() ||
        item.name.lowercase().contains(normalized) ||
        item.shortSummary.lowercase().contains(normalized) ||
        item.explanation.lowercase().contains(normalized) ||
        item.importPath.lowercase().contains(normalized) ||
        item.category.label.lowercase().contains(normalized)
      matchesIds && matchesCategory && matchesQuery
    }
  }
}
