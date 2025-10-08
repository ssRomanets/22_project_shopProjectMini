package com.example.shopproject.data.category


import com.example.shopproject.data.Syncable
import com.example.shopproject.model.Category
import kotlinx.coroutines.flow.Flow

interface CategoryRepository : Syncable {
    fun getAllCategories(): Flow<List<Category>>
    fun getCategoryById(id: String): Flow<Category?>
    suspend fun updateCategories(categories: List<Category>)
}







