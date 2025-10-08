package com.example.shopproject.data.model

import com.example.shopproject.database.product.CombinedProduct
import com.example.shopproject.database.product.ProductEntity
import com.example.shopproject.model.Category
import com.example.shopproject.model.IconReference
import com.example.shopproject.model.Product
import com.example.shopproject.network.model.ProductNetwork

fun CombinedProduct.asExternalModel() = Product(
    id = id,
    name = name,
    icon = icon,
    category = category,
    isDefault = isDefault
)

val CombinedProduct.icon
    get() = when {
        iconId != null && iconFilePath != null -> IconReference(
            uniqueFileName = iconId,
            filePath = iconFilePath,
            name = this.name
        )
        else -> null
    }

val CombinedProduct.category
    get() = when {
        categoryId != null && categoryName != null && categorySortingPriority != null -> Category(
            id = categoryId,
            name = categoryName,
            sortingPriority = categorySortingPriority
        )
        else -> null
    }


fun ProductNetwork.asEntity() = ProductEntity(
    id = id,
    name = name,
    categoryId = categoryId,
    iconFileName = iconId,
    isDefault = isDefault
)








