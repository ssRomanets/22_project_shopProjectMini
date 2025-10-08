package com.example.shopproject.ui.components.grocery_list

import androidx.annotation.StringRes
import com.example.shopproject.model.Grocery

data class GroceryGroup (
    @StringRes val titleId: Int?,
    val groceries: List<Grocery>
)