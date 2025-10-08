package com.example.shopproject.database

import com.example.shopproject.database.category.CategoryDao
import com.example.shopproject.database.grocery.GroceryDao
import com.example.shopproject.database.grocery_icon.IconDao
import com.example.shopproject.database.grocery_list.GroceryListDao
import com.example.shopproject.database.product.ProductDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DaosModule {
    @Provides
    fun providesCategoryDao(appDatabase: AppDatabase): CategoryDao = appDatabase.categoryDao()

    @Provides
    fun providesGroceryDao(appDatabase: AppDatabase): GroceryDao = appDatabase.groceryDao()

    @Provides
    fun providesGroceryListDao(appDatabase: AppDatabase): GroceryListDao = appDatabase.groceryListDao()

    @Provides
    fun providesProductDao(appDatabase: AppDatabase): ProductDao = appDatabase.productDao()

    @Provides
    fun providesIconDao(appDatabase: AppDatabase): IconDao = appDatabase.iconDao()
}












