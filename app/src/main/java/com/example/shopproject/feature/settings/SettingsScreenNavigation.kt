package com.example.shopproject.feature.settings

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.example.shopproject.ui.GroceryGeniusTransition

const val SETTINGS_ROUTE = "settings_route"

fun NavController.navigateToSettings() { this.navigate(route = SETTINGS_ROUTE) }

fun NavGraphBuilder.settingsScreen(
    navigateBack: () -> Unit
) {
    composable(
        route = SETTINGS_ROUTE,
        enterTransition = { GroceryGeniusTransition.SlideInVertically},
        exitTransition = { GroceryGeniusTransition.SlideOutVertically}
    )   {
        SettingsRoute(navigateBack = navigateBack)
    }
}












