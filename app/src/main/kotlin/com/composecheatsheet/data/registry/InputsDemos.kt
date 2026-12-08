package com.composecheatsheet.data.registry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp
import com.composecheatsheet.model.CheatSheetItem
import com.composecheatsheet.model.ComponentCategory
import com.composecheatsheet.model.ParameterDoc
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
fun buildInputsDemos(): List<CheatSheetItem> = listOf(
  CheatSheetItem(
    id = "outlined_textfield",
    name = "OutlinedTextField",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.OutlinedTextField",
    shortSummary = "Material 3 text input with floating label, icons, and error validation.",
    explanation = "Compose TextFields are stateless: always hoist value and onValueChange. Material 3 offers OutlinedTextField (clean border emphasis) and filled TextField (soft container fill).",
    whenToUse = listOf(
      "Use rememberSaveable for text inputs so user typing survives screen rotation.",
      "Pass isError and supportingText together so validation messages are announced to TalkBack.",
    ),
    parameters = listOf(
      ParameterDoc("value: String", "Current text shown inside the input box."),
      ParameterDoc("onValueChange: (String) -> Unit", "Invoked whenever the user edits text."),
      ParameterDoc("isError: Boolean", "Highlights border, label, and supportingText in error red."),
    ),
    defaultSnippet = """
@Composable
fun ProfileInputDemo() {
  var name by rememberSaveable { mutableStateOf("Ada Lovelace") }
  OutlinedTextField(
    value = name,
    onValueChange = { name = it },
    label = { Text("Developer Name") },
    leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
    singleLine = true,
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var text by remember { mutableStateOf("Jetpack Compose") }
      var outlined by remember { mutableStateOf(true) }
      var isError by remember { mutableStateOf(false) }

      LaunchedEffect(outlined, isError) {
        val fn = if (outlined) "OutlinedTextField" else "TextField"
        onSnippet(
          "@Composable\nfun TextInputDemo() {\n  var text by rememberSaveable { mutableStateOf(\"Jetpack Compose\") }\n  $fn(\n    value = text,\n    onValueChange = { text = it },\n    label = { Text(\"Framework\") },\n    leadingIcon = { Icon(Icons.Rounded.Person, null) },\n    isError = $isError,\n    supportingText = { Text(\"${if (isError) "Field fails validation" else "Required field"}\") },\n    singleLine = true,\n  )\n}"
        )
      }

      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (outlined) {
          OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Framework") },
            leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
            isError = isError,
            supportingText = { Text(if (isError) "Validation error state active" else "Type to test live hoisting") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
        } else {
          TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Framework") },
            leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
            isError = isError,
            supportingText = { Text(if (isError) "Validation error state active" else "Filled TextField style") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
          )
        }
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            FilterChip(selected = outlined, onClick = { outlined = true }, label = { Text("Outlined") })
            FilterChip(selected = !outlined, onClick = { outlined = false }, label = { Text("Filled") })
          }
          Row(verticalAlignment = Alignment.CenterVertically) {
            Text("isError", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(6.dp))
            Switch(checked = isError, onCheckedChange = { isError = it })
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "switch",
    name = "Switch",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.Switch",
    shortSummary = "Binary on/off toggle control with optional thumb icon.",
    explanation = "Switch toggles an immediate setting on or off without needing a Save button. Material 3 automatically scales the thumb and supports a 16.dp thumbContent icon.",
    whenToUse = listOf(
      "Use Switch for instant system/app preferences; use Checkbox when a form requires submission.",
    ),
    parameters = listOf(
      ParameterDoc("checked: Boolean", "Current boolean state of the switch."),
      ParameterDoc("onCheckedChange: ((Boolean) -> Unit)?", "Callback invoked when toggled."),
      ParameterDoc("thumbContent: (@Composable () -> Unit)?", "Optional icon drawn inside the switch thumb."),
    ),
    defaultSnippet = """
@Composable
fun SettingSwitchDemo() {
  var checked by remember { mutableStateOf(true) }
  Switch(
    checked = checked,
    onCheckedChange = { checked = it },
    thumbContent = if (checked) {
      { Icon(Icons.Rounded.Check, null, Modifier.size(SwitchDefaults.IconSize)) }
    } else null,
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var checked by remember { mutableStateOf(true) }
      var withIcon by remember { mutableStateOf(true) }
      LaunchedEffect(checked, withIcon) {
        val thumbCode = if (withIcon) {
          ",\n    thumbContent = if (checked) {\n      { Icon(Icons.Rounded.Check, null, Modifier.size(SwitchDefaults.IconSize)) }\n    } else null"
        } else ""
        onSnippet(
          "@Composable\nfun SettingSwitchDemo() {\n  var checked by remember { mutableStateOf($checked) }\n  Switch(\n    checked = checked,\n    onCheckedChange = { checked = it }$thumbCode\n  )\n}"
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text("Enable Push Alerts", style = MaterialTheme.typography.bodyMedium)
          Switch(
            checked = checked,
            onCheckedChange = { checked = it },
            thumbContent = if (checked && withIcon) {
              { Icon(Icons.Rounded.Check, null, Modifier.size(SwitchDefaults.IconSize)) }
            } else null,
          )
        }
        FilterChip(
          selected = withIcon,
          onClick = { withIcon = !withIcon },
          label = { Text("Include Check Thumb Icon") },
        )
      }
    },
  ),
  CheatSheetItem(
    id = "checkbox",
    name = "Checkbox & TriStateCheckbox",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.Checkbox",
    shortSummary = "Multi-select checkmarks with indeterminate parent TriState support.",
    explanation = "Checkbox lets users pick zero or more independent items. Pair a parent TriStateCheckbox (On, Off, Indeterminate) to summarize or bulk-toggle child checkboxes.",
    whenToUse = listOf(
      "Wrap the entire label Row with Modifier.toggleable(value, role = Role.Checkbox) for full-width tap accessibility.",
    ),
    parameters = listOf(
      ParameterDoc("checked: Boolean", "Selection state for a standard Checkbox."),
      ParameterDoc("state: ToggleableState", "On, Off, or Indeterminate state for TriStateCheckbox."),
    ),
    defaultSnippet = """
@Composable
fun TriStateGroupDemo() {
  val children = remember { mutableStateListOf(true, false) }
  val parentState = when {
    children.all { it } -> ToggleableState.On
    children.none { it } -> ToggleableState.Off
    else -> ToggleableState.Indeterminate
  }
  TriStateCheckbox(
    state = parentState,
    onClick = {
      val next = parentState != ToggleableState.On
      children.indices.forEach { children[it] = next }
    },
  )
}
    """.trimIndent(),
    demoContent = { _ ->
      val children = remember { mutableStateListOf(true, false) }
      val parentState = when {
        children.all { it } -> ToggleableState.On
        children.none { it } -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
      }
      Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
          TriStateCheckbox(
            state = parentState,
            onClick = {
              val next = parentState != ToggleableState.On
              children.indices.forEach { children[it] = next }
            },
          )
          Text("Select All Permissions", style = MaterialTheme.typography.titleSmall)
        }
        listOf("Camera Access", "Offline Storage").forEachIndexed { idx, label ->
          Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(start = 18.dp),
          ) {
            Checkbox(checked = children[idx], onCheckedChange = { children[idx] = it })
            Text(label, style = MaterialTheme.typography.bodyMedium)
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "radio_button",
    name = "RadioButton",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.RadioButton",
    shortSummary = "Mutually exclusive single-choice selection list.",
    explanation = "RadioButton exposes all choices visibly when users must pick exactly one option from 2–5 items. Apply Modifier.selectableGroup() to the parent Column for screen readers.",
    whenToUse = listOf(
      "Pass onClick = null on RadioButton itself when the parent Row already handles Modifier.selectable(..., role = Role.RadioButton).",
    ),
    parameters = listOf(
      ParameterDoc("selected: Boolean", "Draws the filled inner dot when true."),
      ParameterDoc("onClick: (() -> Unit)?", "Selection callback (set null if parent Row is selectable)."),
    ),
    defaultSnippet = """
@Composable
fun PriorityRadioGroup() {
  val options = listOf("Standard", "Express", "Overnight")
  var selected by remember { mutableStateOf(options[0]) }
  Column(Modifier.selectableGroup()) {
    options.forEach { text ->
      Row(
        Modifier
          .fillMaxWidth()
          .selectable(selected = (text == selected), onClick = { selected = text }, role = Role.RadioButton)
          .padding(vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        RadioButton(selected = (text == selected), onClick = null)
        Spacer(Modifier.width(10.dp))
        Text(text)
      }
    }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      val options = listOf("Kotlin Coroutines", "Jetpack DataStore", "Type-Safe Navigation")
      var selected by remember { mutableStateOf(options[0]) }
      Column(Modifier.selectableGroup()) {
        options.forEach { text ->
          Row(
            Modifier
              .fillMaxWidth()
              .selectable(
                selected = (text == selected),
                onClick = { selected = text },
                role = Role.RadioButton,
              )
              .padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            RadioButton(selected = (text == selected), onClick = null)
            Spacer(Modifier.width(10.dp))
            Text(text, style = MaterialTheme.typography.bodyMedium)
          }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "slider",
    name = "Slider",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.Slider",
    shortSummary = "Continuous or discrete stepped track for picking numeric values.",
    explanation = "Material 3 Slider features an expressive tall track and gap around the active thumb. Pass steps > 0 to snap to discrete tick marks along valueRange.",
    whenToUse = listOf(
      "Use continuous sliders for volume/brightness and stepped sliders for font scale or item counts.",
    ),
    parameters = listOf(
      ParameterDoc("value: Float", "Current slider position within valueRange."),
      ParameterDoc("valueRange: ClosedFloatingPointRange<Float>", "Min and max bounds (defaults to 0f..1f)."),
      ParameterDoc("steps: Int = 0", "Number of discrete tick intervals minus 1 (0 = continuous)."),
    ),
    defaultSnippet = """
@Composable
fun FontScaleSliderDemo() {
  var value by remember { mutableFloatStateOf(50f) }
  Slider(
    value = value,
    onValueChange = { value = it },
    valueRange = 0f..100f,
    steps = 4,
  )
}
    """.trimIndent(),
    demoContent = { onSnippet ->
      var value by remember { mutableFloatStateOf(60f) }
      var stepped by remember { mutableStateOf(false) }
      LaunchedEffect(stepped) {
        onSnippet(
          "@Composable\nfun SliderDemo() {\n  var value by remember { mutableFloatStateOf(60f) }\n  Slider(\n    value = value,\n    onValueChange = { value = it },\n    valueRange = 0f..100f,\n    steps = ${if (stepped) 4 else 0},\n  )\n}"
        )
      }
      Column {
        Text("Value: ${value.toInt()}%", style = MaterialTheme.typography.labelLarge)
        Slider(
          value = value,
          onValueChange = { value = it },
          valueRange = 0f..100f,
          steps = if (stepped) 4 else 0,
        )
        FilterChip(
          selected = stepped,
          onClick = { stepped = !stepped },
          label = { Text(if (stepped) "Discrete (steps = 4)" else "Continuous (steps = 0)") },
        )
      }
    },
  ),
  CheatSheetItem(
    id = "chips",
    name = "Assist, Filter & Input Chips",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.FilterChip",
    shortSummary = "Compact interactive pills for filters, smart actions, and user tags.",
    explanation = "Material 3 replaces generic Chip with 4 semantic types: AssistChip (contextual action), FilterChip (toggleable filter), InputChip (dismissible user entry), and SuggestionChip.",
    whenToUse = listOf(
      "Place FilterChips inside a LazyRow or FlowRow for multi-criteria filtering.",
      "Add a trailing close icon on InputChip so users can remove entered tags.",
    ),
    parameters = listOf(
      ParameterDoc("selected: Boolean", "Used by FilterChip & InputChip to tint the container."),
      ParameterDoc("leadingIcon / trailingIcon", "Slots for 18.dp icons such as Check or Close."),
    ),
    defaultSnippet = """
@Composable
fun ChipsRowDemo() {
  var filtered by remember { mutableStateOf(true) }
  Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    AssistChip(
      onClick = { /* Smart action */ },
      label = { Text("Add to Calendar") },
      leadingIcon = { Icon(Icons.Rounded.Star, null, Modifier.size(18.dp)) },
    )
    FilterChip(
      selected = filtered,
      onClick = { filtered = !filtered },
      label = { Text("Material 3") },
      leadingIcon = if (filtered) { { Icon(Icons.Rounded.Check, null, Modifier.size(18.dp)) } } else null,
    )
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var filterSelected by remember { mutableStateOf(true) }
      var showInputChip by remember { mutableStateOf(true) }
      FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AssistChip(
          onClick = {},
          label = { Text("AssistChip") },
          leadingIcon = { Icon(Icons.Rounded.Star, null, Modifier.size(18.dp)) },
        )
        FilterChip(
          selected = filterSelected,
          onClick = { filterSelected = !filterSelected },
          label = { Text("FilterChip") },
          leadingIcon = if (filterSelected) {
            { Icon(Icons.Rounded.Check, null, Modifier.size(18.dp)) }
          } else null,
        )
        if (showInputChip) {
          InputChip(
            selected = true,
            onClick = { showInputChip = false },
            label = { Text("InputChip ✕") },
            trailingIcon = { Icon(Icons.Rounded.Close, "Remove", Modifier.size(16.dp)) },
          )
        } else {
          TextButton(onClick = { showInputChip = true }) { Text("Reset InputChip") }
        }
      }
    },
  ),
  CheatSheetItem(
    id = "date_time_picker",
    name = "DatePickerDialog",
    category = ComponentCategory.INPUTS,
    importPath = "androidx.compose.material3.DatePickerDialog",
    shortSummary = "Official Material 3 calendar date selector modal dialog.",
    explanation = "DatePickerDialog wraps DatePicker with Confirm/Dismiss buttons and rememberDatePickerState(), supporting both calendar grid selection and keyboard date entry.",
    whenToUse = listOf(
      "Read datePickerState.selectedDateMillis (UTC epoch millis) inside your Confirm button handler.",
    ),
    parameters = listOf(
      ParameterDoc("state: DatePickerState", "Created via rememberDatePickerState(initialSelectedDateMillis)."),
      ParameterDoc("onDismissRequest: () -> Unit", "Closes the dialog when tapping outside or Cancel."),
    ),
    defaultSnippet = """
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BirthdayPickerDemo() {
  var open by remember { mutableStateOf(false) }
  val pickerState = rememberDatePickerState()
  Button(onClick = { open = true }) { Text("Pick Date") }
  if (open) {
    DatePickerDialog(
      onDismissRequest = { open = false },
      confirmButton = {
        TextButton(onClick = { open = false }) { Text("OK") }
      },
    ) { DatePicker(state = pickerState) }
  }
}
    """.trimIndent(),
    demoContent = { _ ->
      var open by remember { mutableStateOf(false) }
      val pickerState = rememberDatePickerState()
      val formatted = pickerState.selectedDateMillis?.let {
        SimpleDateFormat("MMM dd, yyyy", Locale.US).format(Date(it))
      } ?: "No date selected yet"

      Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Selected: $formatted", style = MaterialTheme.typography.bodyMedium)
        Button(onClick = { open = true }) {
          Icon(Icons.Rounded.CalendarToday, null, Modifier.size(18.dp))
          Spacer(Modifier.width(8.dp))
          Text("Launch DatePickerDialog")
        }
      }

      if (open) {
        DatePickerDialog(
          onDismissRequest = { open = false },
          confirmButton = {
            TextButton(onClick = { open = false }) { Text("Confirm") }
          },
          dismissButton = {
            TextButton(onClick = { open = false }) { Text("Cancel") }
          },
        ) {
          DatePicker(state = pickerState)
        }
      }
    },
  ),
)
