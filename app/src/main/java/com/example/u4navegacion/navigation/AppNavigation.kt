package com.example.u4navegacion.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.u4navegacion.screens.ComponentDetailScreen
import com.example.u4navegacion.screens.ComponentListScreen

// IA generated: Main navigation configuration for the app
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        // Route for the components list
        composable("list") {
            ComponentListScreen(navController)
        }
        // Route for the component detail, receiving an ID as argument
        composable(
            route = "detail/{componentId}",
            arguments = listOf(navArgument("componentId") { type = NavType.StringType })
        ) { backStackEntry ->
            val componentId = backStackEntry.arguments?.getString("componentId") ?: ""
            ComponentDetailScreen(navController, componentId)
        }
    }
}
