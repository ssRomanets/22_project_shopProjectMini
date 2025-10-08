package com.example.shopproject.network.data_sources.fake

import com.example.shopproject.file_storage.JsonAssetDecoder
import com.example.shopproject.network.data_sources.CategoryNetworkDataSource
import com.example.shopproject.network.listAdapter
import com.example.shopproject.network.model.CategoryNetwork
import com.example.shopproject.network.model.NetworkChangeList
import com.squareup.moshi.Moshi
import javax.inject.Inject

class FakeCategoryNetworkDataSource @Inject constructor(
    private val jsonAssetDecoder: JsonAssetDecoder,
    private  val moshi: Moshi
) : CategoryNetworkDataSource{

    override suspend fun getAllCategories(): List<CategoryNetwork> {
        return jsonAssetDecoder.decodeFromFile(
            adapter = moshi.listAdapter<CategoryNetwork>(),
            fileName = "category/categories_en.json"
        ) ?: emptyList()
    }

    override suspend fun getCategoriesByIds(ids: List<String>): List<CategoryNetwork> {
        return getAllCategories().filter { it.id in ids }
    }

    override suspend fun getCategoryChangeList(after: Int): List<NetworkChangeList> {
        return jsonAssetDecoder.decodeFromFile(
            adapter = moshi.listAdapter<NetworkChangeList>(),
            fileName = "category/categories_change_list.json"
        )?.filter { it.changeListVersion > after} ?: emptyList()
    }

}









