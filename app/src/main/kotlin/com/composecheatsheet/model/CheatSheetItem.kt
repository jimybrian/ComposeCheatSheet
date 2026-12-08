package com.composecheatsheet.model

import androidx.compose.runtime.Composable

data class ParameterDoc(
  val signature: String,
  val description: String,
)

data class CheatSheetItem(
  val id: String,
  val name: String,
  val category: ComponentCategory,
  val importPath: String,
  val shortSummary: String,
  val explanation: String,
  val whenToUse: List<String>,
  val parameters: List<ParameterDoc>,
  val defaultSnippet: String,
  val demoContent: @Composable (onDynamicSnippetChange: (String) -> Unit) -> Unit,
)
