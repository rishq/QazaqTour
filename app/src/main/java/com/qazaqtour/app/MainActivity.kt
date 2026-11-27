package com.qazaqtour.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.qazaqtour.app.core.domain.repository.SettingsRepository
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
            val themeMode by settingsRepository.themeMode.collectAsState(initial = "system")
            val isDark = when (themeMode) {
                "light" -> false
                "dark" -> true
                else -> isSystemInDarkTheme()
            }
            QazaqTourTheme(darkTheme = isDark) {
                QazaqTourAppNavigation()
            }
        }
    }
}
