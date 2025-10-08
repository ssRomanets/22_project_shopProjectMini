package com.example.shopproject.data.icons

import com.example.shopproject.data.Syncable
import com.example.shopproject.model.Category
import com.example.shopproject.model.IconReference
import kotlinx.coroutines.flow.Flow

interface IconRepository : Syncable{
    fun getIconsGroupedByCategory(): Flow<Map<Category, List<IconReference>>>
    suspend fun getGroceryIconsByName(name: String): List<IconReference>
}