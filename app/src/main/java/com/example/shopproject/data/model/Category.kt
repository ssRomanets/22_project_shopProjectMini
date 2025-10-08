package com.example.shopproject.data.model

import com.example.shopproject.database.category.CategoryEntity
import com.example.shopproject.model.Category
import com.example.shopproject.network.model.CategoryNetwork

fun CategoryEntity.asExternalModel() = Category(
    id = id,
    name = name,
    sortingPriority = sortingPriority,
    defaultSortingPriority = defaultSortingPriority
)

fun Category.asEntity() = CategoryEntity(
    id = id,
    name = name,
    sortingPriority = sortingPriority,
    defaultSortingPriority = defaultSortingPriority
)

fun CategoryNetwork.asEntity() = CategoryEntity(
    id = id,
    name = name,
    sortingPriority = sortingPriority,
    defaultSortingPriority = sortingPriority
)