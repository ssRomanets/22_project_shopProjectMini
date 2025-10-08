package com.example.shopproject.feature.dashboard_screen

import com.example.shopproject.model.GroceryList

sealed interface GroceryListsDashboardUiIntent {
    data class OnUpdateGroceryLists(val groceryLists: List<GroceryList>) : GroceryListsDashboardUiIntent
    data object OnAdderItemClick : GroceryListsDashboardUiIntent
}