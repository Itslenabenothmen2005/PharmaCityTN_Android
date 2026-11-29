package com.example.pharmacitytn.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pharmacitytn.ui.home.WelcomeScreen
import com.example.pharmacitytn.ui.home.WelcomeViewModel
import com.example.pharmacitytn.ui.second.SecondScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route,
        modifier = modifier
    ) {
        composable(route = Screen.Welcome.route) {
            val viewModel: WelcomeViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            WelcomeScreen(
                title = "PharmaCityTN",
                subtitle = "Disponibilité des médicaments en Tunisie",
                uiState = uiState,
                onNextStatusClick = viewModel::onNextStatusClick,
                onNextClick = { navController.navigate(Screen.Second.route) }
            )
        }
        composable(route = Screen.Second.route) {
            SecondScreen(onBackClick = { navController.popBackStack() })
        }
    }
}