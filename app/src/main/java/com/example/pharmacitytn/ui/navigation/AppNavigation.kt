package com.example.pharmacitytn.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pharmacitytn.ui.home.WelcomeScreen
import com.example.pharmacitytn.ui.home.WelcomeViewModel
import com.example.pharmacitytn.ui.medicines.MedicineListScreen
import com.example.pharmacitytn.ui.medicines.MedicineListViewModel

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route,
        modifier = modifier
    ) {
        composable(route = Screen.Welcome.route) {
            val viewModel: WelcomeViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            WelcomeScreen(
                title = "PharmaCityTN",
                subtitle = "Disponibilité des médicaments en Tunisie",
                uiState = uiState,
                onNextStatusClick = viewModel::onNextStatusClick,
                onRetryClick = viewModel::onRetryClick,
                onNextClick = { navController.navigate(Screen.Medicines.route) }
            )
        }
        composable(route = Screen.Medicines.route) {
            val viewModel: MedicineListViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            MedicineListScreen(
                uiState = uiState,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}