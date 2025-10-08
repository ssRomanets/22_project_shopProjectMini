package com.example.shopproject.data.icons

import android.content.Context
import android.util.Log
import com.example.shopproject.data.Synchronizer
import com.example.shopproject.data.changeListSync
import com.example.shopproject.data.model.asEntity
import com.example.shopproject.database.grocery_icon.IconDao
import com.example.shopproject.model.Category
import com.example.shopproject.model.IconReference
import com.example.shopproject.network.data_sources.IconNetworkDataSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import okio.IOException
import java.io.File
import javax.inject.Inject

class IconRepositoryImpl @Inject constructor(
    @ApplicationContext private val appContext: Context,
    private val iconDao: IconDao,
    private val iconNetworkDataSource: IconNetworkDataSource
): IconRepository{
    override fun getIconsGroupedByCategory(): Flow<Map<Category, List<IconReference>>> {
        return iconDao.getIconsGroupedByCategory()
    }

    override suspend fun getGroceryIconsByName(name: String): List<IconReference> {
        return iconDao.getGroceryIconsByName(name)
    }

    override suspend fun syncWith(synchronizer: Synchronizer) = synchronizer.changeListSync(
        prepopulateWithInitialData = {
            val icons = iconNetworkDataSource.downloadIcons()
            iconDao.insertGroceryIcons(icons.map {it.asEntity()})
        },
        versionReader = {it.iconVersion},
        changeListFetcher = {currentVersion -> iconNetworkDataSource.getIconChangeList(after = currentVersion) },
        versionUpdater = { latestVersion -> copy(iconVersion = latestVersion) },
        modelDeleter = { iconsIds ->
            iconDao.deleteIcons(iconsIds)
            for (filleName in iconsIds) {
                val iconFile = File(appContext.filesDir, "icons/$filleName")
                try {
                    iconFile.delete()
                } catch (e: IOException) {
                    Log.w("IconRepository", "Failed to delete icon: ${iconFile.absoluteFile}; ${e.message}")
                }
            }
        },
        modelUpdater = {changedIds ->
            val networkIcons = iconNetworkDataSource.downloadIconsByIds(ids = changedIds)
            iconDao.upsertGroceryIcons(networkIcons.map { it.asEntity() })
        }
    )
}