package com.example.shopproject.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shopproject.database.category.CategoryDao
import com.example.shopproject.database.category.CategoryEntity
import com.example.shopproject.database.grocery.GroceryDao
import com.example.shopproject.database.grocery.GroceryEntity
import com.example.shopproject.database.grocery_icon.IconDao
import com.example.shopproject.database.grocery_icon.IconEntity
import com.example.shopproject.database.grocery_list.GroceryListDao
import com.example.shopproject.database.grocery_list.GroceryListEntity
import com.example.shopproject.database.product.ProductDao
import com.example.shopproject.database.product.ProductEntity

@Database(
    entities = [
        CategoryEntity::class,
        ProductEntity::class,
        IconEntity::class,
        GroceryListEntity::class,
        GroceryEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun categoryDao(): CategoryDao
    abstract fun groceryDao(): GroceryDao
    abstract fun groceryListDao(): GroceryListDao
    abstract fun productDao(): ProductDao
    abstract fun iconDao(): IconDao
}