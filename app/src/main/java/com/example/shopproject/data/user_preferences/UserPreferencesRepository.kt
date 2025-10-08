package com.example.shopproject.data.user_preferences

import com.example.shopproject.model.DarkThemeConfig
import com.example.shopproject.model.GroceryGeniusColorScheme
import com.example.shopproject.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface UserPreferencesRepository {
    val userPreferencesFlow: Flow<UserPreferences>
    suspend fun updateDefaultListId(listId: String?)
    suspend fun updateLastOpenedListId(listId: String)
    suspend fun updateDarkThemeConfig(darkThemeConfig: DarkThemeConfig)
    suspend fun updateUseSystemAccentColor(useSystemAccentColor: Boolean)
    suspend fun updateOpenLastViewedList(openLastViewedList: Boolean)
    suspend fun updateSelectedTheme(selectedTheme: GroceryGeniusColorScheme)

    suspend fun getGroceryListIdToOpenOnStartup(): String?
}