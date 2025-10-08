package com.example.shopproject.sync.work.initializers

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.Constraints
import androidx.work.ForegroundInfo
import androidx.work.NetworkType
import com.example.shopproject.R

private const val SYNC_NOTIFICATION_ID = 0
private const val SYNC_NOTIFICATION_CHANNEL_ID = "SyncNotificationChannel"

val SyncConstraints
    get() = Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build()

/**
 * Foreground information for sync on lower API levels when sync workers are being
 * run with a foreground service
 */
fun Context.syncForegroundInfo() = ForegroundInfo(SYNC_NOTIFICATION_ID, syncWorkNotification())

/**
 * Notification displayed on lower API levels when sync workers are being
 * run with a foreground service
 */
private fun Context.syncWorkNotification(): Notification {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            SYNC_NOTIFICATION_CHANNEL_ID, "Sync", NotificationManager.IMPORTANCE_DEFAULT
        ).apply { description = "Background tasks for Grocery Genius" }

        //Register the channel with the system
        val notificationManager: NotificationManager? = getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        notificationManager?.createNotificationChannel(channel)
    }

    return NotificationCompat.Builder(
        this, SYNC_NOTIFICATION_CHANNEL_ID
    )
        .setSmallIcon(R.drawable.shopping_cart)
        .setContentTitle("Syncing your groceries")
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .build()
}





