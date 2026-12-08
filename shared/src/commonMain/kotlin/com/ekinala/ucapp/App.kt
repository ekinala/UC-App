package com.ekinala.ucapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import ucapp.shared.generated.resources.Res
import ucapp.shared.generated.resources.compose_multiplatform

@Composable
fun App() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }
    var fromUnit by remember { mutableStateOf(LengthUnit.KILOMETER) }
    var toUnit by remember { mutableStateOf(LengthUnit.METER) }
    val converter = remember { LengthConverter() }

    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("UC App", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = input,
                onValueChange = {
                    input = it
                    result = ""
                },
                label = { Text("Wert") },
                singleLine = true
            )

            UnitPicker("Von", fromUnit) { unit ->
                fromUnit = unit
                result = ""
            }

            UnitPicker("Nach", toUnit) { unit ->
                toUnit = unit
                result = ""
            }

            Button(onClick = {
                val value = input.trim().replace(',', '.').toDoubleOrNull()

                result = if (value != null && value.isFinite()) {
                    val converted = converter.convert(value, fromUnit, toUnit)
                    "$converted ${toUnit.symbol}"
                } else {
                    "Bitte gib eine gültige Zahl ein."
                }
            }) {
                Text("Umrechnen")
            }

            if (result.isNotEmpty()) {
                Text(result)
            }
        }
    }
}

@Composable
private fun UnitPicker(
    label: String,
    selected: LengthUnit,
    onSelect: (LengthUnit) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("$label: ${selected.symbol}")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            LengthUnit.entries.forEach { unit ->
                DropdownMenuItem(
                    text = { Text(unit.symbol) },
                    onClick = {
                        onSelect(unit)
                        expanded = false
                    }
                )
            }
        }
    }
}