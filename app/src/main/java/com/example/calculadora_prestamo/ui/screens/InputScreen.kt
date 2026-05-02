package com.example.calculadora_prestamo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.math.pow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputScreen(onCalculate: (Double, Double, Double) -> Unit) {
    var amount by remember { mutableStateOf("") }
    var term by remember { mutableStateOf("") }
    var rate by remember { mutableStateOf("") }
    var isYears by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Calculadora de Préstamo") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = { newValue ->
                    if (newValue.count { it == '.' } <= 1 && newValue.all { it.isDigit() || it == '.' }) {
                        amount = newValue
                    }
                },
                label = { Text("Monto del préstamo") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = term,
                    onValueChange = { newValue ->
                        if (newValue.all { it.isDigit() }) {
                            term = newValue
                        }
                    },
                    label = { Text(if (isYears) "Plazo (años)" else "Plazo (meses)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isYears, onCheckedChange = { isYears = it })
                    Text("Años")
                }
            }

            OutlinedTextField(
                value = rate,
                onValueChange = { newValue ->
                    if (newValue.count { it == '.' } <= 1 && newValue.all { it.isDigit() || it == '.' }) {
                        rate = newValue
                    }
                },
                label = { Text("Tasa de interés anual (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val m = amount.toDoubleOrNull()
                    val p = term.toDoubleOrNull()
                    val r = rate.toDoubleOrNull()

                    if (m != null && p != null && r != null) {
                        val months = if (isYears) p * 12 else p
                        onCalculate(m, months, r)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = amount.isNotBlank() && term.isNotBlank() && rate.isNotBlank()
            ) {
                Text("Calcular")
            }
        }
    }
}
