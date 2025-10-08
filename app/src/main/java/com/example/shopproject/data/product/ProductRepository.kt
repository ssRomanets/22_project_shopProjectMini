package com.example.shopproject.data.product

import com.example.shopproject.data.Syncable
import com.example.shopproject.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository : Syncable {
    fun getProductById(productId: String): Flow<Product?>
    fun getProductsByCategory(categoryId: String?): Flow<List<Product>>
    suspend fun getProductsByName(name: String): List<Product>
    suspend fun getProductsByKeywords(keywords: List<String>): List<Product>
    suspend fun updateProductCategory(productId: String, categoryId: String?)
    suspend fun updateProductIcon(productId: String, iconId: String?)
    suspend fun deleteProductById(productId: String)
}