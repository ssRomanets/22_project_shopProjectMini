package com.example.shopproject.data.user_preferences

import android.util.Log
import com.example.shopproject.data.grocery_list.GroceryListRepository
import com.example.shopproject.datastore.UserPreferencesDataSource
import com.example.shopproject.model.DarkThemeConfig
import com.example.shopproject.model.GroceryGeniusColorScheme
import com.example.shopproject.model.UserPreferences
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserPreferencesRepositoryImpl @Inject constructor(
    private val userPreferencesDataSource: UserPreferencesDataSource,
    private val groceryListRepository: GroceryListRepository
): UserPreferencesRepository {

    @OptIn(ExperimentalCoroutinesApi::class)
    override val userPreferencesFlow: Flow<UserPreferences>
        get() = userPreferencesDataSource.userPreferencesFlow
            .flatMapLatest { userPreferences ->
                if (userPreferences.defaultListId != null) {
                    groceryListRepository.getGroceryListById(userPreferences.defaultListId)
                        .map {groceryList -> userPreferences.copy(defaultListId = groceryList?.id)}
                } else flowOf(userPreferences)
            }

    override suspend fun updateDefaultListId(listId: String?) {
        userPreferencesDataSource.updateDefaultListId(listId)
    }

    override suspend fun updateLastOpenedListId(listId: String) {
        userPreferencesDataSource.updateLastOpenedListId(listId)
    }

    override suspend fun updateDarkThemeConfig(darkThemeConfig: DarkThemeConfig) {
        userPreferencesDataSource.updateDarkThemeConfig(darkThemeConfig)
    }

    override suspend fun updateUseSystemAccentColor(useSystemAccentColor: Boolean) {
        userPreferencesDataSource.updateUseSystemAccentColor(useSystemAccentColor)
    }

    override suspend fun updateOpenLastViewedList(openLastViewedList: Boolean) {
        userPreferencesDataSource.updateOpenLastViewedList(openLastViewedList)
    }

    override suspend fun updateSelectedTheme(selectedTheme: GroceryGeniusColorScheme) {
        userPreferencesDataSource.updateSelectedTheme(selectedTheme)
    }

    override suspend fun getGroceryListIdToOpenOnStartup(): String? {
        val userPreferences = userPreferencesFlow.first()
        val lastOpenedListId = if (userPreferences.openLastViewedList) userPreferences.lastOpenedListId else null
        val resultingListId = lastOpenedListId ?: userPreferences.defaultListId
        return resultingListId?.let {listId -> groceryListRepository.getGroceryListById(listId).first()?.id }
    }
}







