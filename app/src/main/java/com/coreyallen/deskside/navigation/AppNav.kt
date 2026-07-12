package com.coreyallen.deskside.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.coreyallen.deskside.ui.screens.ForgotPasswordScreen
import com.coreyallen.deskside.ui.screens.HomeScreen
import com.coreyallen.deskside.ui.screens.LoginScreen
import com.coreyallen.deskside.viewmodel.LoginViewModel

private object Routes {
    const val LOGIN = "login"
    const val FORGOT = "forgot"
    const val HOME = "home"
}

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val loginViewModel: LoginViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.LOGIN) {

        composable(Routes.LOGIN) {
            LoginScreen(
                loginViewModel = loginViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.HOME)
                },
                onForgotPassword = {
                    navController.navigate(Routes.FORGOT)
                }
            )
        }

        composable(Routes.FORGOT) {
            ForgotPasswordScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}