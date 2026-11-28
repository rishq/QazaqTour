package com.qazaqtour.app

import androidx.compose.runtime.DisposableEffect
import androidx.activity.SystemBarStyle
import android.os.Build
import android.graphics.Color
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
            // System bar icons follow the app theme, which can differ from the system one.
            DisposableEffect(isDark) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) { isDark },
                    navigationBarStyle = SystemBarStyle.auto(
                        Color.argb(0xe6, 0xff, 0xff, 0xff),
                        Color.argb(0x80, 0x1b, 0x1b, 0x1b)
                    ) { isDark }
                )
                // The app draws its own bottom bars; no system scrim behind the navigation bar.
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                    window.isNavigationBarContrastEnforced = false
                }
                onDispose {}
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
