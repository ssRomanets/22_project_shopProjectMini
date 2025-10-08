package com.example.shopproject.data.model

import com.example.shopproject.database.grocery.CombinedGrocery
import com.example.shopproject.model.Category
import com.example.shopproject.model.Grocery
import com.example.shopproject.model.IconReference

fun CombinedGrocery.asExternalModel() = Grocery(
    productId = productId,
    name = name,
    purchased = purchased,
    description = description,
    icon = icon,
    category = category,
    purchasedLastModified = purchasedLastModified,
    productIsDefault = productIsDefault,
)

val CombinedGrocery.icon
    get() = when {
        iconId != null && iconFilePath != null -> IconReference(
            uniqueFileName = iconId,
            filePath = iconFilePath,
            name = this.name,
        )

        else -> null
    }

val CombinedGrocery.category
    get() = when {
        categoryId != null
                && categoryName != null
                && categorySortingPriority != null -> Category(
            id = categoryId,
            name = categoryName,
            sortingPriority = categorySortingPriority,
        )

        else -> null
    }










