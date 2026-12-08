package com.composecheatsheet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.composecheatsheet.navigation.MainScaffold
import com.composecheatsheet.ui.screens.catalog.AppViewModel
import com.composecheatsheet.ui.theme.ComposeCheatSheetTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      val appViewModel: AppViewModel = viewModel()
      val themeConfig by appViewModel.themeConfig.collectAsStateWithLifecycle()

      ComposeCheatSheetTheme(themeConfig = themeConfig) {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.background,
        ) {
          MainScaffold(viewModel = appViewModel)
        }
      }
    }
  }
}
