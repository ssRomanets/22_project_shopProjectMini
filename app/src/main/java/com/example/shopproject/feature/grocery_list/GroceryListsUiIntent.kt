package com.example.shopproject.feature.grocery_list

import androidx.compose.ui.text.input.TextFieldValue
import com.example.shopproject.model.Grocery

sealed interface GroceryListsUiIntent {
    data class OnGroceryItemClick(val item: Grocery) : GroceryListsUiIntent
    data class UpdateGroceryListName(val name: TextFieldValue) : GroceryListsUiIntent
    data object OnKeyboardHidden : GroceryListsUiIntent
    data object OnDeleteGroceryList: GroceryListsUiIntent
    data class OnEditGroceryListToggle(val editModeIsEnabled: Boolean) : GroceryListsUiIntent
    data class OnNavigateToCategoryScreen(val categoryId: String?) : GroceryListsUiIntent
}