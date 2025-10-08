package com.example.shopproject.feature.settings

import com.example.shopproject.model.Category
import com.example.shopproject.model.DEFAULT_USER_PREFERENCES
import com.example.shopproject.model.GroceryList
import com.example.shopproject.model.UserPreferences

data class SettingsScreenState (
    val userPreferences: UserPreferences = DEFAULT_USER_PREFERENCES,
    val groceryLists: List<GroceryList> = emptyList(),
    val categories: List<Category> = emptyList(),
    val isLoading: Boolean = true
)