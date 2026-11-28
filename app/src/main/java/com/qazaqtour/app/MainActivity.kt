package com.qazaqtour.app

import androidx.compose.runtime.SideEffect
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.ui.components.LocalUnitSystem
import com.qazaqtour.app.core.ui.theme.LocalMapDarkTheme
import com.qazaqtour.app.core.ui.theme.QazaqTourTheme
import com.qazaqtour.app.navigation.QazaqTourAppNavigation
import com.qazaqtour.app.navigation.Screen
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsRepository: SettingsRepository = koinInject()
            val prefs: UserPreferencesDataStore = koinInject()
            val onboardingSeen by prefs.onboardingSeenFlow.collectAsStateWithLifecycle(initialValue = null)

            SideEffect { splashScreen.setKeepOnScreenCondition { onboardingSeen == null } }

            val themeMode by settingsRepository.themeMode.collectAsStateWithLifecycle(initialValue = "system")
            val unitSystem by settingsRepository.unitSystem.collectAsStateWithLifecycle(initialValue = UnitSystem.METRIC)
            val isDark = when (themeMode) {
                "light" -> false
                "dark" -> true
                else -> isSystemInDarkTheme()
            }
            QazaqTourTheme(darkTheme = isDark) {
                CompositionLocalProvider(
                    LocalUnitSystem provides unitSystem,
                    LocalMapDarkTheme provides isDark
                ) {
                    onboardingSeen?.let { seen ->
                        // Decide once: finishing onboarding flips the pref, and a changed
                        // startDestination would rebuild the NavHost graph and reset the back stack.
                        val startDestination = remember {
                            if (seen) Screen.Catalog.route else Screen.Onboarding.route
                        }
                        QazaqTourAppNavigation(startDestination = startDestination)
                    }
                }
            }
        }
    }
}
