package com.example.shopproject.network.di

import com.example.shopproject.network.data_sources.CategoryNetworkDataSource
import com.example.shopproject.network.data_sources.IconNetworkDataSource
import com.example.shopproject.network.data_sources.ProductNetworkDataSource
import com.example.shopproject.network.data_sources.fake.FakeCategoryNetworkDataSource
import com.example.shopproject.network.data_sources.fake.FakeIconNetworkDataSource
import com.example.shopproject.network.data_sources.fake.FakeProductNetworkDataSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {
    @Binds
    @Singleton
    abstract fun bindCategoryNetworkDataSource(
        categoryNetworkDataSource: FakeCategoryNetworkDataSource
    ): CategoryNetworkDataSource

    @Binds
    @Singleton
    abstract fun bindProductNetworkDataSource(
        productNetworkDataSource: FakeProductNetworkDataSource
    ): ProductNetworkDataSource

    @Binds
    @Singleton
    abstract fun bindIconNetworkDataSource(
        iconNetworkDataSource: FakeIconNetworkDataSource
    ): IconNetworkDataSource
}









