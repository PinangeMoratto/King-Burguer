package dev.tiagoaguiar.kingburguer.core.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.tiagoaguiar.kingburguer.auth.presentation.login.LoginScreen
import dev.tiagoaguiar.kingburguer.auth.presentation.signup.SignUpScreen
import dev.tiagoaguiar.kingburguer.compose.theme.KingBurguerTheme
import dev.tiagoaguiar.kingburguer.auth.presentation.login.LoginViewModel
import dev.tiagoaguiar.kingburguer.auth.presentation.signup.SignUpViewModel
import dev.tiagoaguiar.kingburguer.main.presentation.MainScreen
import dev.tiagoaguiar.kingburguer.main.presentation.MainViewModel

@Composable
fun KingBurguerApp(startDestination: Screen) {
    val navController = rememberNavController()
    KingBurguerNavHost(navController, startDestination)
}

@Composable
fun KingBurguerNavHost(navController: NavHostController, startDestination: Screen) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        composable(Screen.LOGIN.route) { navBackStackEntry ->
            val viewModel: LoginViewModel = hiltViewModel(navBackStackEntry)
           LoginScreen(
               viewModel = viewModel,
               onSignUpClick = {
               navController.navigate(Screen.SIGNUP.route)
           }, onNavigateToHome = {
               navController.navigate(Screen.MAIN.route) {
                   popUpTo(Screen.LOGIN.route) { inclusive = true }
               }
           })
        }

        composable(Screen.SIGNUP.route) { navBackStackEntry ->
            val viewModel: SignUpViewModel = hiltViewModel(navBackStackEntry)
            SignUpScreen(
                viewModel = viewModel,
                onNavigationClick = {
                navController.navigateUp()
            }, onNavigateToLogin = {
                navController.navigateUp()
            })
        }
        composable(Screen.MAIN.route) { navBackStackEntry ->
            val viewModel: MainViewModel = hiltViewModel(navBackStackEntry)
            MainScreen(
                viewModel = viewModel,
                onNavigateToLogin = {
                navController.navigate(Screen.LOGIN.route) {
                    popUpTo(Screen.MAIN.route) { inclusive = true }
                }
            })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KingBurguerAppPreview() {
    KingBurguerTheme {
        KingBurguerApp(Screen.LOGIN)
    }
}