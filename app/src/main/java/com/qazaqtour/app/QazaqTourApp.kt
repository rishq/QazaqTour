package com.qazaqtour.app

import android.app.Application
import android.util.Log
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.di.appModule
import com.qazaqtour.app.core.domain.util.AppInitializer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.maplibre.android.MapLibre
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import okhttp3.OkHttpClient

class QazaqTourApp : Application(), ImageLoaderFactory {
    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private val appInitializer: AppInitializer by inject()
    private val trailRepository: TrailRepository by inject()
    private val preferences: UserPreferencesDataStore by inject()

    override fun onCreate() {
        super.onCreate()
        MapLibre.getInstance(this)
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@QazaqTourApp)
            modules(appModule)
        }
        appScope.launch {
            // An uncaught failure here would crash the whole process on startup.
            runCatching { preferences.syncLanguageWithPlatform() }
                .onFailure { Log.e("QazaqTourApp", "Language sync failed", it) }
            runCatching { trailRepository.preloadI18n() }
                .onFailure { Log.e("QazaqTourApp", "i18n preload failed", it) }
            runCatching { trailRepository.seedDatabaseIfEmpty() }
                .onFailure { Log.e("QazaqTourApp", "Trail seeding failed", it) }
            runCatching { appInitializer.initialize() }
                .onFailure { Log.e("QazaqTourApp", "App initialization failed", it) }
        }
    }

    override fun newImageLoader(): ImageLoader = ImageLoader.Builder(this)
        .memoryCache {
            MemoryCache.Builder(this)
                .maxSizePercent(0.25)
                .build()
        }
        .diskCache {
            DiskCache.Builder()
                .directory(cacheDir.resolve("image_cache"))
                .maxSizePercent(0.05)
                .build()
        }
        .crossfade(true)
        .okHttpClient {
            OkHttpClient.Builder()
                .addInterceptor { chain ->
                    chain.proceed(chain.request().newBuilder().header("User-Agent", "QazaqTour/1.0 (Android)").build())
                }
                .build()
        }
        .build()
}
