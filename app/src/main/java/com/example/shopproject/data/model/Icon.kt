package com.example.shopproject.data.model

import com.example.shopproject.database.grocery_icon.IconEntity
import com.example.shopproject.model.IconReference

fun IconReference.asEntity()  = IconEntity(
    uniqueFileName = uniqueFileName,
    filePath = filePath,
)