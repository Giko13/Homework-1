package com.example.homework33.ui.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework33.ui.screens.WelcomeScreen
import com.example.homework33.ui.screens.LoginScreen
import com.example.homework33.ui.screens.RegisterStep1
import com.example.homework33.ui.screens.RegisterStep2
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {
        composable("welcome") {
            WelcomeScreen(navController = navController)
        }
        composable("login") {
            LoginScreen(navController = navController)
        }
        composable("register_1") {
            RegisterStep1(navController = navController)
        }
        composable("register_2") {
            RegisterStep2(navController = navController)
        }
    }
}