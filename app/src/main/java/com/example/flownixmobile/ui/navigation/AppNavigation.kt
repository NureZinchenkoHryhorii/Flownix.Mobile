package com.example.flownixmobile.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.flownixmobile.ui.screens.home.HomeScreen
import com.example.flownixmobile.ui.screens.login.LoginScreen
import com.example.flownixmobile.ui.screens.profile.ProfileScreen
import com.example.flownixmobile.ui.screens.pumps.PumpsScreen
import com.example.flownixmobile.viewmodel.HomeViewModel
import com.example.flownixmobile.viewmodel.LoginViewModel
import com.example.flownixmobile.viewmodel.PumpsViewModel

object Routes {
    const val Login = "login"
    const val Home = "home"
    const val Profile = "profile"
    const val Pumps = "pumps"
}

@Composable
fun AppNavigation(
    loginViewModelFactory: LoginViewModel.Factory,
    homeViewModelFactory: HomeViewModel.Factory,
    pumpsViewModelFactory: PumpsViewModel.Factory,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Login
    ) {
        composable(Routes.Login) {
            val loginViewModel: LoginViewModel = viewModel(factory = loginViewModelFactory)
            val uiState by loginViewModel.uiState.collectAsState()

            LaunchedEffect(uiState.isLoggedIn) {
                if (uiState.isLoggedIn) {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                }
            }

            LoginScreen(
                uiState = uiState,
                onEmailChanged = loginViewModel::onEmailChanged,
                onPasswordChanged = loginViewModel::onPasswordChanged,
                onLoginClick = loginViewModel::login
            )
        }

        composable(Routes.Home) {
            val homeViewModel: HomeViewModel = viewModel(factory = homeViewModelFactory)
            val uiState by homeViewModel.uiState.collectAsState()

            HomeScreen(
                uiState = uiState,
                onPumpsClick = { navController.navigate(Routes.Pumps) },
                onProfileClick = { navController.navigate(Routes.Profile) }
            )
        }

        composable(Routes.Pumps) {
            val pumpsViewModel: PumpsViewModel = viewModel(factory = pumpsViewModelFactory)
            val uiState by pumpsViewModel.uiState.collectAsState()

            PumpsScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() },
                onTurnOnClick = pumpsViewModel::turnPumpOn,
                onTurnOffClick = pumpsViewModel::turnPumpOff
            )
        }

        composable(Routes.Profile) {
            ProfileScreen()
        }
    }
}
