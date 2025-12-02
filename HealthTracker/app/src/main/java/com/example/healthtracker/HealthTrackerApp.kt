package com.example.healthtracker

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.healthtracker.navigation.AuthNavHost
import com.example.healthtracker.navigation.HealthTrackerNavHost

@Composable
fun HealthTrackerApp() {
    // Auth ViewModel (for login/register/forgot + logout)
    val authViewModel: AuthViewModel = viewModel()
    val authState by authViewModel.authState.collectAsState()

    val navController = rememberNavController()

    if (authState.isLoggedIn) {
        HealthTrackerNavHost(
            navController = navController,
            authViewModel = authViewModel
        )
    } else {
        AuthNavHost(
            navController = navController,
            authViewModel = authViewModel
        )
    }
}
