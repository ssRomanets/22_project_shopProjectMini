package com.example.shopproject.data.model

import com.example.shopproject.database.grocery_list.GroceryListEntity
import com.example.shopproject.model.GroceryList

fun GroceryList.asEntity() = GroceryListEntity(
    id = id,
    name = name,
    sortingPriority = sortingPriority
)