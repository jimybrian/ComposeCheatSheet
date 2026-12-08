package com.composecheatsheet.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.composecheatsheet.data.registry.ComponentCatalogRegistry
import com.composecheatsheet.model.ThemeMode
import com.composecheatsheet.ui.screens.bookmarks.BookmarksScreen
import com.composecheatsheet.ui.screens.catalog.AppViewModel
import com.composecheatsheet.ui.screens.catalog.CatalogScreen
import com.composecheatsheet.ui.screens.detail.ComponentDetailScreen
import com.composecheatsheet.ui.screens.foundations.FoundationsScreen
import kotlinx.coroutines.launch

@Composable
fun MainScaffold(viewModel: AppViewModel) {
  val navController = rememberNavController()
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  val themeConfig by viewModel.themeConfig.collectAsStateWithLifecycle()
  val bookmarks by viewModel.bookmarks.collectAsStateWithLifecycle()
  val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
  val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
  val filteredItems by viewModel.filteredCatalogItems.collectAsStateWithLifecycle()
  val bookmarkedItems by viewModel.bookmarkedItems.collectAsStateWithLifecycle()

  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  val isDetailDestination = currentDestination?.hasRoute(ComponentDetailRoute::class) == true

  val showSnackbar: (String) -> Unit = { message ->
    scope.launch {
      snackbarHostState.currentSnackbarData?.dismiss()
      snackbarHostState.showSnackbar(message)
    }
  }

  Scaffold(
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    bottomBar = {
      if (!isDetailDestination) {
        NavigationBar {
          TopLevelDestinations.forEach { destination ->
            val selected = currentDestination?.hasRoute(destination.route::class) == true
            NavigationBarItem(
              selected = selected,
              onClick = {
                navController.navigate(destination.route) {
                  popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                  }
                  launchSingleTop = true
                  restoreState = true
                }
              },
              icon = {
                Icon(
                  imageVector = if (selected) destination.selectedIcon else destination.unselectedIcon,
                  contentDescription = destination.label,
                )
              },
              label = { Text(destination.label) },
            )
          }
        }
      }
    },
  ) { innerPadding ->
    NavHost(
      navController = navController,
      startDestination = CatalogRoute,
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
    ) {
      composable<CatalogRoute> {
        CatalogScreen(
          items = filteredItems,
          totalCount = ComponentCatalogRegistry.allItems.size,
          searchQuery = searchQuery,
          selectedCategory = selectedCategory,
          bookmarks = bookmarks,
          themeConfig = themeConfig,
          onSearchQueryChange = viewModel::onSearchQueryChange,
          onSelectCategory = viewModel::onSelectCategory,
          onOpenComponent = { id -> navController.navigate(ComponentDetailRoute(id)) },
          onToggleBookmark = viewModel::toggleBookmark,
          onToggleDarkMode = {
            val next = if (themeConfig.mode == ThemeMode.DARK) ThemeMode.LIGHT else ThemeMode.DARK
            viewModel.updateThemeMode(next)
          },
        )
      }

      composable<FoundationsRoute> {
        FoundationsScreen(
          themeConfig = themeConfig,
          onUpdateThemeMode = viewModel::updateThemeMode,
          onUpdateSeedPalette = viewModel::updateSeedPalette,
          onUpdateDynamicColor = viewModel::updateDynamicColor,
          onUpdateFontPreset = viewModel::updateFontPreset,
          onTryNavigationDemo = { id -> navController.navigate(ComponentDetailRoute(id)) },
          onShowMessage = showSnackbar,
        )
      }

      composable<BookmarksRoute> {
        BookmarksScreen(
          savedItems = bookmarkedItems,
          onOpenComponent = { id -> navController.navigate(ComponentDetailRoute(id)) },
          onToggleBookmark = viewModel::toggleBookmark,
          onBrowseCatalog = {
            navController.navigate(CatalogRoute) {
              popUpTo(navController.graph.findStartDestination().id) { saveState = true }
              launchSingleTop = true
              restoreState = true
            }
          },
        )
      }

      composable<ComponentDetailRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<ComponentDetailRoute>()
        ComponentDetailScreen(
          componentId = route.componentId,
          isBookmarked = route.componentId in bookmarks,
          onToggleBookmark = { viewModel.toggleBookmark(route.componentId) },
          onBack = { navController.navigateUp() },
          onShowMessage = showSnackbar,
        )
      }
    }
  }
}
