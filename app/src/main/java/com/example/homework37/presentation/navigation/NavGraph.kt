package com.example.homework37.presentation.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework37.presentation.screen.home.HomeScreen
import com.example.homework37.presentation.screen.home.HomeViewModel

@Composable
fun NavGraph(viewModel: HomeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(viewModel = viewModel)
        }
    }
}