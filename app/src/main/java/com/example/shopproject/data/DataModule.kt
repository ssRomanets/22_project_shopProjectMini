package com.example.shopproject.data

import com.example.shopproject.data.category.CategoryRepository
import com.example.shopproject.data.category.CategoryRepositoryImpl
import com.example.shopproject.data.grocery.GroceryRepository
import com.example.shopproject.data.grocery.GroceryRepositoryImpl
import com.example.shopproject.data.grocery_list.GroceryListRepository
import com.example.shopproject.data.grocery_list.GroceryListRepositoryImpl
import com.example.shopproject.data.icons.IconRepository
import com.example.shopproject.data.icons.IconRepositoryImpl
import com.example.shopproject.data.product.ProductRepository
import com.example.shopproject.data.product.ProductRepositoryImpl
import com.example.shopproject.data.user_preferences.UserPreferencesRepository
import com.example.shopproject.data.user_preferences.UserPreferencesRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {
    @Binds
    @Singleton
    abstract fun bindCategoryRepository(categoryRepositoryImpl: CategoryRepositoryImpl): CategoryRepository

    @Binds
    @Singleton
    abstract fun groceryRepository(groceryRepositoryImpl: GroceryRepositoryImpl): GroceryRepository

    @Binds
    @Singleton
    abstract fun bindGroceryListRepository(groceryListRepositoryImpl: GroceryListRepositoryImpl): GroceryListRepository

    @Binds
    @Singleton
    abstract fun bindProductRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository

    @Binds
    @Singleton
    abstract fun bindIconRepository(iconRepositoryImpl: IconRepositoryImpl): IconRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(userPreferencesRepositoryImpl: UserPreferencesRepositoryImpl): UserPreferencesRepository
}











