package com.example.shopproject

import android.util.Log
import com.example.shopproject.feature.dashboard_screen.navigateToGroceryListsDashboard
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.shopproject.feature.dashboard_screen.GROCERY_LISTS_DASHBOARD_ROUTE
import com.example.shopproject.feature.dashboard_screen.groceryListsDashboardScreen
import com.example.shopproject.feature.grocery_list.GROCERY_LIST_CATEGORY_NESTED_NAV_ROUTE_WITH_ARGS
import com.example.shopproject.feature.grocery_list.GROCERY_LIST_ROUTE
import com.example.shopproject.feature.grocery_list.groceryListNestedNavigation
import com.example.shopproject.feature.settings.navigateToSettings
import com.example.shopproject.feature.settings.settingsScreen
import com.example.shopproject.feature.grocery_list.navigateToGroceryList
import com.example.shopproject.feature.onboarding.ONBOARDING_ROUTE
import com.example.shopproject.feature.onboarding.onboardingScreen

@Composable
fun GroceryGeniusNavHost (
    modifier: Modifier = Modifier,
    startDestination: String = GROCERY_LISTS_DASHBOARD_ROUTE,
    defaultGroceryListId: String? = null
){
    val navController = rememberNavController()
    NavHost(
        modifier = modifier.fillMaxSize(),
        navController = navController,
        startDestination = startDestination
    ) {
        groceryListsDashboardScreen(
            navigateToGroceryListScreen = { groceryListId ->
                if (navController.currentDestination?.route == GROCERY_LISTS_DASHBOARD_ROUTE) {
                    navController.navigateToGroceryList(groceryListId)
                }
            },
            navigateToSettingsScreen = {
                if (navController.currentDestination?.route == GROCERY_LISTS_DASHBOARD_ROUTE) {
                    navController.navigateToSettings()
                }
            }
        )
        groceryListNestedNavigation(
            navController = navController,
            defaultGroceryListId = defaultGroceryListId,
            navigateBack = {
                if (navController.currentDestination?.route == GROCERY_LIST_ROUTE) {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                    } else {
                        navController.navigateToGroceryListsDashboard {
                            popUpTo(route = GROCERY_LIST_CATEGORY_NESTED_NAV_ROUTE_WITH_ARGS) {
                                inclusive = true
                            }
                        }
                    }
                }
            }
        )
        settingsScreen (navigateBack = {navController.popBackStack()})
        onboardingScreen (
            closeOnboarding = {
                if (navController.currentDestination?.route == ONBOARDING_ROUTE) {
                    navController.navigateToGroceryListsDashboard {
                        popUpTo(ONBOARDING_ROUTE) {inclusive = true}
                    }
                }
            }
        )
    }
}










