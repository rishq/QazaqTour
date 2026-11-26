package com.qazaqtour.app

import android.app.Application
import com.qazaqtour.app.core.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.maplibre.android.MapLibre

class QazaqTourApp : Application() {
    override fun onCreate() {
        super.onCreate()
        MapLibre.getInstance(this)
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@QazaqTourApp)
            modules(appModule)
        }
    }
}
