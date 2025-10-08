package com.example.shopproject

import com.example.shopproject.feature.dashboard_screen.GROCERY_LISTS_DASHBOARD_ROUTE
import com.example.shopproject.model.DEFAULT_USER_PREFERENCES
import com.example.shopproject.model.DarkThemeConfig
import com.example.shopproject.model.GroceryGeniusColorScheme

data class MainActivityUiState(
    val defaultListId: String? = null,
    val startDestinationRoute: String = GROCERY_LISTS_DASHBOARD_ROUTE,
    val darkThemeConfig: DarkThemeConfig = DEFAULT_USER_PREFERENCES.darkThemeConfig,
    val useSystemAccentColor: Boolean = DEFAULT_USER_PREFERENCES.useSystemAccentColor,
    val selectedTheme: GroceryGeniusColorScheme = DEFAULT_USER_PREFERENCES.selectedTheme
)