package com.example.pharmacitytn.ui.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Medicines : Screen("medicines")
}