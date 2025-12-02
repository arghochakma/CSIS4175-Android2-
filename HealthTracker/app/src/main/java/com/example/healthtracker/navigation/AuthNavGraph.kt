package com.example.healthtracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.healthtracker.AuthViewModel
import com.example.healthtracker.ui.screens.ForgotPasswordScreen
import com.example.healthtracker.ui.screens.LoginScreen
import com.example.healthtracker.ui.screens.RegisterScreen

object AuthDestinations {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val FORGOT = "forgot"
}

@Composable
fun AuthNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel
) {
    NavHost(
        navController = navController,
        startDestination = AuthDestinations.LOGIN
    ) {
        composable(AuthDestinations.LOGIN) {
            LoginScreen(
                viewModel = authViewModel,
                onGoToRegister = { navController.navigate(AuthDestinations.REGISTER) },
                onGoToForgot = { navController.navigate(AuthDestinations.FORGOT) }
            )
        }

        composable(AuthDestinations.REGISTER) {
            RegisterScreen(
                viewModel = authViewModel,
                onBackToLogin = { navController.popBackStack(AuthDestinations.LOGIN, inclusive = false) }
            )
        }

        composable(AuthDestinations.FORGOT) {
            ForgotPasswordScreen(
                viewModel = authViewModel,
                onBackToLogin = { navController.popBackStack(AuthDestinations.LOGIN, inclusive = false) }
            )
        }
    }
}
