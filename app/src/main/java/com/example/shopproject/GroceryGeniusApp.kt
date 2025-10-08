package com.example.shopproject

import android.app.Application
import com.example.shopproject.sync.work.initializers.Sync
import com.example.shopproject.sync.work.initializers.SyncConstraints
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class GroceryGeniusApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize Sync; the system responsible for keeping data in the app up to date.
        Sync.initialize(context = this)
    }
}