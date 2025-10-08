package com.example.shopproject.feature.edit_grocery

import com.example.shopproject.model.Category
import com.example.shopproject.model.Grocery

data class EditGroceryUiState(
    val editGrocery: Grocery? = null,
    val clearEditGroceryDescriptionButtonIsShown: Boolean = false,
    val groceryCategories: List<Category> = emptyList()
)