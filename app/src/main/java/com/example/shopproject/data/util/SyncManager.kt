package com.example.shopproject.data.util

import com.example.shopproject.sync.work.status.SyncStatus
import kotlinx.coroutines.flow.Flow

/**
 * Reports on if synchronization is in progress
 */
interface SyncManager {
    val syncStatus: Flow<SyncStatus>
    fun startOrRetrySync()
}
