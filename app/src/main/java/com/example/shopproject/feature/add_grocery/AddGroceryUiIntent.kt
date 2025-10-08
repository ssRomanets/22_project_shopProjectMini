package com.example.shopproject.feature.add_grocery

import com.example.shopproject.model.Grocery
import com.example.shopproject.model.Product

sealed interface AddGroceryUiIntent {
    data class OnUpdateSearchQuery(val query: String) : AddGroceryUiIntent
    data object OnSearchFieldKeyboardDone : AddGroceryUiIntent
    data object OnClearSearchQuery: AddGroceryUiIntent
    data object OnAddGroceryBottomSheetCollapsing: AddGroceryUiIntent
    data class OnAddGroceryBottomSheetExpanded(val groceryListId: String) : AddGroceryUiIntent

    data class OnGrocerySearchResultClick(val grocery: Grocery): AddGroceryUiIntent
    data class OnCustomProductClick(val customProduct: Product): AddGroceryUiIntent
}