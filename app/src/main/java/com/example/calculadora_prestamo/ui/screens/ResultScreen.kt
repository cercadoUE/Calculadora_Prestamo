package com.example.calculadora_prestamo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.*
import kotlin.math.pow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    amount: Double,
    months: Double,
    annualRate: Double,
    onBack: () -> Unit
) {
    val monthlyRate = annualRate / 12 / 100
    val monthlyPayment = if (monthlyRate == 0.0) {
        amount / months
    } else {
        amount * (monthlyRate * (1 + monthlyRate).pow(months)) / ((1 + monthlyRate).pow(months) - 1)
    }

    val totalPaid = monthlyPayment * months
    val totalInterest = totalPaid - amount

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resultados") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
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
            ResultItem(label = "Cuota mensual", value = monthlyPayment)
            ResultItem(label = "Monto del préstamo", value = amount)
            ResultItem(label = "Intereses totales", value = totalInterest)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
                Text("Regresar")
            }
        }
    }
}

@Composable
fun ResultItem(label: String, value: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, style = MaterialTheme.typography.titleMedium)
            Text(
                text = String.format(Locale.US, "%.2f", value),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
