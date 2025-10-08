package com.example.shopproject.feature.settings

import com.example.shopproject.model.Category
import com.example.shopproject.model.DarkThemeConfig
import com.example.shopproject.model.GroceryGeniusColorScheme

sealed interface SettingsScreenIntent {
    data class ChangeDarkThemeConfig(val config: DarkThemeConfig): SettingsScreenIntent
    data class OnChangeDefaultList(val listId: String?): SettingsScreenIntent
    data class ChangeOpenLastViewedListConfig(val openLastViewedList: Boolean): SettingsScreenIntent
    data class ChangeUseSystemAccentColor(val use: Boolean): SettingsScreenIntent
    data class ChangeColorScheme(val scheme: GroceryGeniusColorScheme): SettingsScreenIntent
    data class OnUpdateCategories(val categories: List<Category>) : SettingsScreenIntent
    data object OnResetCategoriesOrder : SettingsScreenIntent
}





