package com.example.pokedex.ui.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex.ui.Pokedex.Pokedex
import com.example.pokedex.ui.admin.AdminScreen
import com.example.pokedex.ui.login.LoginScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {

        // 1. Pantalla de Login
        composable("login") {
            LoginScreen(onNavigate = { role ->
                // Si es ADMIN, vamos directo al panel, si no, a la pokedex con el rol USER
                val destination = if (role == "ADMIN") "admin_panel" else "pokedex/USER"
                navController.navigate(destination) {
                    popUpTo("login") { inclusive = true }
                }
            })
        }

        // 2. Pantalla de Pokedex (Recibe el rol para mostrar/ocultar botones)
        composable(
            route = "pokedex/{role}",
            arguments = listOf(navArgument("role") { type = NavType.StringType })
        ) { backStackEntry ->
            val role = backStackEntry.arguments?.getString("role") ?: "USER"

            Pokedex(
                role = role,
                onNavigateToAdmin = { navController.navigate("admin_panel") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // 3. Pantalla de Administrador
        composable("admin_panel") {
            AdminScreen(
                onNavigateToPokedex = {
                    // El admin puede ir a ver la pokedex con su rol de ADMIN
                    navController.navigate("pokedex/ADMIN")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(navController.graph.startDestinationId) { inclusive = true }
                    }
                }
            )
        }
    }
}