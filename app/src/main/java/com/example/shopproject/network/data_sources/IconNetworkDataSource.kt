package com.example.shopproject.network.data_sources

import com.example.shopproject.model.IconReference
import com.example.shopproject.network.model.NetworkChangeList

interface IconNetworkDataSource {
    suspend fun downloadIcons(): List<IconReference>
    suspend fun downloadIconsByIds(ids: List<String>): List<IconReference>
    suspend fun getIconChangeList(after: Int): List<NetworkChangeList>
}