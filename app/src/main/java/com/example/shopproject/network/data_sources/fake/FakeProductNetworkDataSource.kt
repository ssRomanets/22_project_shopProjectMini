package com.example.shopproject.network.data_sources.fake

import com.example.shopproject.file_storage.JsonAssetDecoder
import com.example.shopproject.network.data_sources.IconNetworkDataSource
import com.example.shopproject.network.data_sources.ProductNetworkDataSource
import com.example.shopproject.network.listAdapter
import com.example.shopproject.network.model.NetworkChangeList
import com.example.shopproject.network.model.ProductNetwork
import com.squareup.moshi.Moshi
import javax.inject.Inject

class FakeProductNetworkDataSource @Inject constructor(
    private val jsonAssetDecoder: JsonAssetDecoder,
    private  val moshi: Moshi
) : ProductNetworkDataSource{

    override suspend fun getAllProducts(): List<ProductNetwork> {
        return jsonAssetDecoder.decodeFromFile(
            adapter = moshi.listAdapter<ProductNetwork>(),
            fileName = "product/default_products_en.json"
        ) ?: emptyList()
    }

    override suspend fun getProductsByIds(ids: List<String>): List<ProductNetwork> = getAllProducts().filter { it.id in ids }

    override suspend fun getProductChangeList(after: Int): List<NetworkChangeList> {
        return jsonAssetDecoder.decodeFromFile(
            adapter = moshi.listAdapter<NetworkChangeList>(),
            fileName = "product/default_products_change_list.json"
        )?.filter { it.changeListVersion > after} ?: emptyList()
    }

}