package com.example.healthtracker.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.healthtracker.AuthViewModel
import com.example.healthtracker.HealthViewModel
import com.example.healthtracker.ui.screens.AddWorkoutScreen
import com.example.healthtracker.ui.screens.HistoryScreen
import com.example.healthtracker.ui.screens.HomeScreen
import com.example.healthtracker.ui.screens.ProfileScreen


object Destinations {
    const val HOME = "home"
    const val ADD_WORKOUT = "add_workout"
    const val HISTORY = "history"
    const val PROFILE = "profile"
}

@Composable
fun HealthTrackerNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    val healthViewModel: HealthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Destinations.HOME
    ) {
        composable(Destinations.HOME) {
            HomeScreen(
                viewModel = healthViewModel,
                onAddGoalClick = {
                    navController.navigate(Destinations.ADD_WORKOUT)
                },
                onProfileClick = {                     // ✅ NEW
                    navController.navigate(Destinations.PROFILE)
                },
                onLogout = {
                    authViewModel.logout()
                }
            )
        }

        composable(Destinations.ADD_WORKOUT) {
            AddWorkoutScreen(
                viewModel = healthViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Destinations.PROFILE) {
            ProfileScreen(
                viewModel = healthViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Destinations.HISTORY) {
            HistoryScreen(
                viewModel = healthViewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
