package com.skif.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SkifApplication : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}