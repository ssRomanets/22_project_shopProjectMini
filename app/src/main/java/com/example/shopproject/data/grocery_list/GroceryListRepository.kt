package com.example.shopproject.data.grocery_list

import com.example.shopproject.model.GroceryList
import kotlinx.coroutines.flow.Flow

interface GroceryListRepository {
    suspend fun insertGroceryList(groceryList: GroceryList)
    fun getGroceryListById(id: String): Flow<GroceryList?>
    fun getAllGroceryLists(): Flow<List<GroceryList>>
    suspend fun updateGroceryListName(listId: String, name: String)
    suspend fun deleteGroceryListById(groceryListById: String)
    suspend fun updateGroceryLists(groceryLists: List<GroceryList>)
}