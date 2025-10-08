package com.example.shopproject.datastore

import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import com.example.shopproject.model.ChangeListVersions
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import okio.IOException
import javax.inject.Inject

class ChangeListVersionsDataSource @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    suspend fun getChangeListVersions() = dataStore.data
        .map {
            ChangeListVersions(
                iconVersion = it[ICON_VERSION] ?: -1,
                categoryVersion = it[CATEGORY_VERSION] ?: -1,
                productVersion = it[PRODUCT_VERSION] ?: -1
            )
        }.firstOrNull() ?: ChangeListVersions()

    suspend fun updateChangeListVersion(update: ChangeListVersions.() -> ChangeListVersions) {
        try {
            dataStore.edit { currentPreferences ->
                val updatedChangeListVersions = update(
                    ChangeListVersions(
                        iconVersion = currentPreferences[ICON_VERSION] ?: -1,
                        categoryVersion = currentPreferences[CATEGORY_VERSION] ?: -1,
                        productVersion = currentPreferences[PRODUCT_VERSION] ?: -1
                    )
                )

                currentPreferences[ICON_VERSION]     = updatedChangeListVersions.iconVersion
                currentPreferences[CATEGORY_VERSION] = updatedChangeListVersions.categoryVersion
                currentPreferences[PRODUCT_VERSION]  = updatedChangeListVersions.productVersion
            }
        } catch (ioException: IOException) {
            Log.e("NiaPreferences", "Failed to update user preferences", ioException)
        }
    }

    companion object {
        val ICON_VERSION = intPreferencesKey("icon_version")
        val CATEGORY_VERSION = intPreferencesKey("category_version")
        val PRODUCT_VERSION = intPreferencesKey("product_version")
    }
}

