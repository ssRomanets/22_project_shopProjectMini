package com.example.shopproject.feature.add_grocery

import com.example.shopproject.model.Grocery
import com.example.shopproject.model.Product

data class AddGroceryUiState (
    val previouslyAddedGrocery: Grocery? = null,
    val bottomSheetContentType: AddGroceryBottomSheetContentType = AddGroceryBottomSheetContentType.Suggestions,
    val grocerySearchResults: List<Grocery> = emptyList(),
    val customProducts: List<Product> = emptyList(),
    val clearSearchQueryButtonIsShown: Boolean = false
)