package com.composecheatsheet.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable

@Serializable
object CatalogRoute

@Serializable
object FoundationsRoute

@Serializable
object BookmarksRoute

@Serializable
data class ComponentDetailRoute(val componentId: String)

data class TopLevelDestination<T : Any>(
  val route: T,
  val label: String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
)

val TopLevelDestinations = listOf(
  TopLevelDestination(
    route = CatalogRoute,
    label = "Components",
    selectedIcon = Icons.Rounded.Widgets,
    unselectedIcon = Icons.Outlined.Widgets,
  ),
  TopLevelDestination(
    route = FoundationsRoute,
    label = "Foundations",
    selectedIcon = Icons.Rounded.Palette,
    unselectedIcon = Icons.Outlined.Palette,
  ),
  TopLevelDestination(
    route = BookmarksRoute,
    label = "Saved",
    selectedIcon = Icons.Rounded.Bookmarks,
    unselectedIcon = Icons.Outlined.Bookmarks,
  ),
)
