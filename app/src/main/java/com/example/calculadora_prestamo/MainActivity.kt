package com.example.calculadora_prestamo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.calculadora_prestamo.ui.screens.InputScreen
import com.example.calculadora_prestamo.ui.screens.ResultScreen
import com.example.calculadora_prestamo.ui.theme.Calculadora_PrestamoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calculadora_PrestamoTheme {
                LoanApp()
            }
        }
    }
}

@Composable
fun LoanApp() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "input") {
        composable("input") {
            InputScreen(onCalculate = { amount, months, rate ->
                navController.navigate("result/$amount/$months/$rate")
            })
        }
        composable(
            route = "result/{amount}/{months}/{rate}",
            arguments = listOf(
                navArgument("amount") { type = NavType.StringType },
                navArgument("months") { type = NavType.StringType },
                navArgument("rate") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val amount = backStackEntry.arguments?.getString("amount")?.toDoubleOrNull() ?: 0.0
            val months = backStackEntry.arguments?.getString("months")?.toDoubleOrNull() ?: 0.0
            val rate = backStackEntry.arguments?.getString("rate")?.toDoubleOrNull() ?: 0.0
            
            ResultScreen(
                amount = amount,
                months = months,
                annualRate = rate,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
