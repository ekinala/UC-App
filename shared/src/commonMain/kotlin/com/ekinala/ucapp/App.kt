package com.ekinala.ucapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }
    var category by remember { mutableStateOf(ConversionCategory.LENGTH) }
    var fromUnit by remember { mutableStateOf(ConversionUnit.KILOMETER) }
    var toUnit by remember { mutableStateOf(ConversionUnit.METER) }
    val converter = remember { UnitConverter() }
    val availableUnits = remember(category) {
        ConversionUnit.entries.filter { unit -> unit.category == category }
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("UC App", style = MaterialTheme.typography.headlineMedium)

            OptionPicker("Kategorie", category, ConversionCategory.entries, { it.label }) { selected ->
                if (selected != category) {
                    val units = ConversionUnit.entries.filter { unit -> unit.category == selected }
                    category = selected
                    fromUnit = units[0]
                    toUnit = units[1]
                    input = ""
                    result = ""
                    error = false
                }
            }

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = input,
                onValueChange = {
                    input = it
                    result = ""
                    error = false
                },
                label = { Text("Wert") },
                singleLine = true,
                isError = error
            )

            OptionPicker("Von", fromUnit, availableUnits, { it.symbol }) { unit ->
                fromUnit = unit
                result = ""
                error = false
            }

            OptionPicker("Nach", toUnit, availableUnits, { it.symbol }) { unit ->
                toUnit = unit
                result = ""
                error = false
            }

            Button(onClick = {
                val converted = converter.convert(input, fromUnit, toUnit)
                error = converted == null
                result = when {
                    converted == null -> ""
                    category == ConversionCategory.NUMBER_BASE -> converted
                    else -> "$converted ${toUnit.symbol}"
                }
            }) {
                Text("Umrechnen")
            }

            if (error) {
                Text("Ungültiger Wert für diese Umrechnung.", color = MaterialTheme.colorScheme.error)
            } else if (result.isNotEmpty()) {
                Text(result)
            }
        }
    }
}

@Composable
private fun <T> OptionPicker(
    label: String,
    selected: T,
    options: List<T>,
    optionLabel: (T) -> String,
    onSelect: (T) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("$label: ${optionLabel(selected)}")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(optionLabel(option)) },
                    onClick = {
                        onSelect(option)
                        expanded = false
                    }
                )
            }
        }
    }
}
