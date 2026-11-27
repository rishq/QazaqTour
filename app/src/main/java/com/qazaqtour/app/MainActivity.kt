package com.qazaqtour.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.ui.components.LocalUnitSystem
import com.qazaqtour.app.core.ui.theme.QazaqTourTheme
import com.qazaqtour.app.navigation.QazaqTourAppNavigation
import org.koin.compose.koinInject

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsRepository: SettingsRepository = koinInject()
            val themeMode by settingsRepository.themeMode.collectAsStateWithLifecycle(initialValue = "system")
            val unitSystem by settingsRepository.unitSystem.collectAsStateWithLifecycle(initialValue = UnitSystem.METRIC)
            val isDark = when (themeMode) {
                "light" -> false
                "dark" -> true
                else -> isSystemInDarkTheme()
            }
            QazaqTourTheme(darkTheme = isDark) {
                CompositionLocalProvider(LocalUnitSystem provides unitSystem) {
                    QazaqTourAppNavigation()
                }
            }
        }
    }
}
