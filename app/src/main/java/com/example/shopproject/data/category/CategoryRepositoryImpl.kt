package com.example.shopproject.data.category

import android.util.Log
import com.example.shopproject.data.Synchronizer
import com.example.shopproject.data.changeListSync
import com.example.shopproject.data.model.asEntity
import com.example.shopproject.data.model.asExternalModel
import com.example.shopproject.database.category.CategoryDao
import com.example.shopproject.network.data_sources.CategoryNetworkDataSource
import kotlinx.coroutines.flow.Flow
import com.example.shopproject.model.Category
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryDao: CategoryDao,
    private val categoryNetworkDataSource: CategoryNetworkDataSource
) : CategoryRepository {

    override fun getAllCategories() : Flow<List<Category>>{
        return categoryDao.getAllCategories().map{ categories -> categories.map { categoryEntity -> categoryEntity.asExternalModel() } }
    }

    override fun getCategoryById(id: String):Flow<Category?> {
        return categoryDao.getCategoryById(id).map { categoryEntity ->
            categoryEntity?.asExternalModel()
        }
    }

    override suspend fun updateCategories(categories: List<Category>) {
        categoryDao.updateCategories(categories.map { it.asEntity()})
    }

    override suspend fun syncWith(synchronizer: Synchronizer) = synchronizer.changeListSync(
        prepopulateWithInitialData = {
            val categories = categoryNetworkDataSource.getAllCategories()
            categoryDao.insertCategories(categories.map { it.asEntity() })
        },
        versionReader = {it.categoryVersion},
        changeListFetcher = {currentVersion -> categoryNetworkDataSource.getCategoryChangeList(after = currentVersion)},
        versionUpdater = { latestVersion -> copy(categoryVersion = latestVersion)},
        modelDeleter = {categoryIds -> categoryDao.deleteCategories(categoryIds)},
        modelUpdater = {changedIds ->
            val networkCategories = categoryNetworkDataSource.getCategoriesByIds(ids = changedIds)
            categoryDao.upsertCategories(networkCategories.map {it.asEntity()})
        }
    )
}









