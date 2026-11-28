package com.qazaqtour.app.core.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.preferences.core.emptyPreferences
import com.qazaqtour.app.core.domain.util.AppLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferencesDataStore(private val context: Context) {

    private val preferences: Flow<Preferences> = context.dataStore.data.catch { exception ->
        if (exception is IOException) emit(emptyPreferences()) else throw exception
    }

    private val KEY_IS_GUEST = booleanPreferencesKey("is_guest")
    private val KEY_USER_NAME = stringPreferencesKey("user_name")
    private val KEY_FITNESS_LEVEL = stringPreferencesKey("fitness_level")
    private val KEY_ONBOARDING_SEEN = booleanPreferencesKey("onboarding_seen")
    private val KEY_LANGUAGE = stringPreferencesKey("app_language")
    private val KEY_UNIT_SYSTEM = stringPreferencesKey("unit_system")
    private val KEY_THEME_MODE = stringPreferencesKey("theme_mode")
    private val KEY_INIT_VERSION = intPreferencesKey("initialization_version")

    val languageFlow: Flow<String> = preferences.map { prefs ->
        prefs[KEY_LANGUAGE] ?: "system"
    }

    val unitSystemFlow: Flow<String> = preferences.map { prefs ->
        prefs[KEY_UNIT_SYSTEM] ?: "metric"
    }

    val themeModeFlow: Flow<String> = preferences.map { prefs ->
        prefs[KEY_THEME_MODE] ?: "system"
    }

    val initializationVersionFlow: Flow<Int> = preferences.map { prefs ->
        prefs[KEY_INIT_VERSION] ?: 0
    }

    val isGuestFlow: Flow<Boolean> = preferences.map { prefs ->
        prefs[KEY_IS_GUEST] ?: false
    }

    val onboardingSeenFlow: Flow<Boolean> = preferences.map { prefs ->
        prefs[KEY_ONBOARDING_SEEN] ?: false
    }

    val userNameFlow: Flow<String> = preferences.map { prefs ->
        prefs[KEY_USER_NAME] ?: ""
    }

    val fitnessLevelFlow: Flow<String> = preferences.map { prefs ->
        prefs[KEY_FITNESS_LEVEL] ?: "MODERATE"
    }

    suspend fun saveUserProfile(userName: String, fitnessLevel: String, isGuest: Boolean = true) {
        context.dataStore.edit { prefs ->
            prefs[KEY_USER_NAME] = userName
            prefs[KEY_FITNESS_LEVEL] = fitnessLevel
            prefs[KEY_IS_GUEST] = isGuest
        }
    }

    suspend fun setOnboardingSeen() {
        context.dataStore.edit { prefs ->
            prefs[KEY_ONBOARDING_SEEN] = true
        }
    }

    suspend fun setLanguage(langCode: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_LANGUAGE] = langCode
        }
    }

    /**
     * Keeps the stored preference in step with the locale the UI actually renders with.
     *
     * The per-app language can also be changed from the OS settings screen, which bypasses the
     * in-app picker and leaves the stored value stale. Content and the settings screen both read
     * this value, so mirror the platform locale whenever one is pinned.
     */
    suspend fun syncLanguageWithPlatform() {
        if (!AppLanguage.hasExplicitLocale()) return
        val effective = AppLanguage.current().code
        if (languageFlow.first() != effective) setLanguage(effective)
    }

    suspend fun setUnitSystem(unit: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_UNIT_SYSTEM] = unit
        }
    }

    suspend fun setThemeMode(mode: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_THEME_MODE] = mode
        }
    }

    suspend fun setInitializationVersion(version: Int) {
        context.dataStore.edit { prefs ->
            prefs[KEY_INIT_VERSION] = version
        }
    }

    suspend fun clearUserProfile() {
        context.dataStore.edit { prefs ->
            prefs.remove(KEY_USER_NAME)
            prefs.remove(KEY_FITNESS_LEVEL)
            prefs.remove(KEY_IS_GUEST)
        }
    }
}
