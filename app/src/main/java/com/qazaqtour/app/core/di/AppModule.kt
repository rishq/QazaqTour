package com.qazaqtour.app.core.di

import androidx.room.Room
import com.qazaqtour.app.BuildConfig
import com.qazaqtour.app.core.data.local.MIGRATION_3_4
import com.qazaqtour.app.core.data.local.MIGRATION_4_5
import com.qazaqtour.app.core.data.local.QazaqTourDatabase
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.data.remote.GeminiApi
import com.qazaqtour.app.core.data.remote.OverpassApi
import com.qazaqtour.app.core.data.remote.RoutingApi
import com.qazaqtour.app.core.data.remote.WeatherApi
import com.qazaqtour.app.core.data.repository.RoutingRepository
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.util.TrackMetricsCalculator
import com.qazaqtour.app.core.ui.model.labelRes
import com.qazaqtour.app.feature.advisor.AiAdvisorViewModel
import com.qazaqtour.app.feature.advisor.AiTrailAdvisor
import com.qazaqtour.app.feature.auth.AuthViewModel
import com.qazaqtour.app.feature.catalog.CatalogViewModel
import com.qazaqtour.app.feature.detail.TrailDetailViewModel
import com.qazaqtour.app.feature.favorites.FavoritesViewModel
import com.qazaqtour.app.feature.map.MapViewModel
import com.qazaqtour.app.feature.profile.ProfileViewModel
import com.qazaqtour.app.feature.tracker.TrackerViewModel
import kotlinx.serialization.json.Json
import okhttp3.Cache
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

val appModule = module {

    single<CoroutineScope> { CoroutineScope(SupervisorJob() + Dispatchers.IO) }

    // Database & DataStore
    single {
        Room.databaseBuilder(
            androidContext(),
            QazaqTourDatabase::class.java,
            "qazaqtour_offline.db"
        )
            .addMigrations(MIGRATION_3_4, MIGRATION_4_5)
            .fallbackToDestructiveMigrationFrom(1, 2)
            .build()
    }
    single { get<QazaqTourDatabase>().trailDao() }
    single { get<QazaqTourDatabase>().trackDao() }
    single { get<QazaqTourDatabase>().ecoReportDao() }
    single { get<QazaqTourDatabase>().userProfileDao() }
    single { get<QazaqTourDatabase>().trailListDao() }
    single { get<QazaqTourDatabase>().trailCompletionDao() }
    single { get<QazaqTourDatabase>().trailReviewDao() }
    single { get<QazaqTourDatabase>().userPhotoDao() }
    single { get<QazaqTourDatabase>().achievementDao() }
    single { UserPreferencesDataStore(androidContext()) }

    // Repositories
    single { TrailRepository(androidContext(), get(), get(), get(), get()) }
    single { TrackingRepository(get(), get(), get()) }
    factory { TrackMetricsCalculator() }
    factory { com.qazaqtour.app.core.domain.util.GpxExporter() }
    factory { com.qazaqtour.app.core.domain.util.ActivityMetricsCalculator() }

    // Domain Repositories (Profile & Offline features)
    single<com.qazaqtour.app.core.domain.repository.ProfileRepository> {
        com.qazaqtour.app.core.data.repository.ProfileRepositoryImpl(androidContext(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.ActivityRepository> {
        com.qazaqtour.app.core.data.repository.ActivityRepositoryImpl(androidContext(), get(), get(), get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.ListsRepository> {
        com.qazaqtour.app.core.data.repository.ListsRepositoryImpl(get())
    }
    single<com.qazaqtour.app.core.domain.repository.CompletionsRepository> {
        com.qazaqtour.app.core.data.repository.CompletionsRepositoryImpl(get(), get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.ReviewsRepository> {
        com.qazaqtour.app.core.data.repository.ReviewsRepositoryImpl(get(), get(), get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.PhotosRepository> {
        com.qazaqtour.app.core.data.repository.PhotosRepositoryImpl(androidContext(), get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.AchievementsRepository> {
        com.qazaqtour.app.core.data.repository.AchievementsRepositoryImpl(get(), get(), get(), get(), get(), get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.StatsRepository> {
        com.qazaqtour.app.core.data.repository.StatsRepositoryImpl(get(), get())
    }
    single<com.qazaqtour.app.core.domain.repository.SettingsRepository> {
        com.qazaqtour.app.core.data.repository.SettingsRepositoryImpl(
            androidContext(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get(), get()
        )
    }

    single {
        com.qazaqtour.app.core.domain.util.AppInitializer(get(), get(), get(), get(), get(), get())
    }

    // Networking & Gemini API
    single { Json { ignoreUnknownKeys = true } }
    single { Cache(File(androidContext().cacheDir, "http_cache"), 10L * 1024L * 1024L) }
    single {
        val logging = HttpLoggingInterceptor().apply {
            redactHeader("x-goog-api-key")
            level = if (BuildConfig.DEBUG) HttpLoggingInterceptor.Level.BASIC else HttpLoggingInterceptor.Level.NONE
        }
        OkHttpClient.Builder()
            .cache(get<Cache>())
            .addInterceptor(logging)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    single {
        val json: Json = get()
        Retrofit.Builder()
            .baseUrl("https://generativelanguage.googleapis.com/")
            .client(get())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(GeminiApi::class.java)
    }

    single {
        val json: Json = get()
        Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .client(get())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(WeatherApi::class.java)
    }

    single {
        val json: Json = get()
        Retrofit.Builder()
            .baseUrl("https://overpass-api.de/")
            .client(get())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(OverpassApi::class.java)
    }

    single {
        val json: Json = get()
        Retrofit.Builder()
            .baseUrl("https://routing.openstreetmap.de/")
            .client(get())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(RoutingApi::class.java)
    }
    single { RoutingRepository(get()) }

    single<AiTrailAdvisor> {
        AiTrailAdvisor(
            api = get<GeminiApi>(),
            apiKey = BuildConfig.GEMINI_API_KEY,
            context = androidContext()
        )
    }

    // ViewModels
    viewModel { AuthViewModel(get(), get()) }
    viewModel {
        val context = androidContext()
        CatalogViewModel(get(), get(), { region -> context.getString(region.labelRes) }, get())
    }
    viewModel { (trailId: String) -> TrailDetailViewModel(trailId, get(), get(), get(), get(), get()) }
    viewModel { MapViewModel(get(), get(), get(), get()) }
    viewModel { (args: com.qazaqtour.app.feature.navigation.NavigationArgs) ->
        com.qazaqtour.app.feature.navigation.NavigationViewModel(
            startLat = args.startLat,
            startLon = args.startLon,
            destinationLat = args.destinationLat,
            destinationLon = args.destinationLon,
            mode = args.mode,
            destinationName = args.destinationName,
            routingRepository = get(),
            trackingRepository = get()
        )
    }
    viewModel { TrackerViewModel(get(), get(), get(), androidContext(), get()) }
    viewModel { com.qazaqtour.app.feature.tracker.LiveNavViewModel(get(), get(), get()) }
    viewModel { (activityId: Long) ->
        com.qazaqtour.app.feature.activity.ActivityDetailViewModel(
            activityId = activityId,
            activityRepository = get(),
            trailRepository = get(),
            completionsRepository = get(),
            photosRepository = get(),
            settingsRepository = get(),
            applicationScope = get()
        )
    }
    viewModel { (listId: String) ->
        com.qazaqtour.app.feature.lists.TrailListDetailViewModel(
            listId = listId,
            listsRepository = get(),
            trailRepository = get(),
            saved = get()
        )
    }
    viewModel {
        ProfileViewModel(
            profileRepository = get(),
            statsRepository = get(),
            activityRepository = get(),
            listsRepository = get(),
            completionsRepository = get(),
            reviewsRepository = get(),
            photosRepository = get(),
            achievementsRepository = get(),
            settingsRepository = get(),
            trailRepository = get(),
            saved = get()
        )
    }
    viewModel { com.qazaqtour.app.feature.profile.EditProfileViewModel(get(), get()) }
    viewModel { com.qazaqtour.app.feature.achievements.AchievementsViewModel(get()) }
    viewModel { com.qazaqtour.app.feature.settings.SettingsViewModel(get()) }
    viewModel { AiAdvisorViewModel(get(), get(), get()) }
    viewModel { FavoritesViewModel(get(), get()) }
}
