package com.example.shopproject.network.data_sources

import com.example.shopproject.network.model.NetworkChangeList
import com.example.shopproject.network.model.ProductNetwork

interface ProductNetworkDataSource {
    suspend fun getAllProducts(): List<ProductNetwork>
    suspend fun getProductsByIds(ids: List<String>): List<ProductNetwork>
    suspend fun getProductChangeList(after: Int): List<NetworkChangeList>
}