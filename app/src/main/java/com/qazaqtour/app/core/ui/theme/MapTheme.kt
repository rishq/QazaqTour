package com.qazaqtour.app.core.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf

/** True when the user selected the dark app theme (or follows a dark system theme). */
val LocalMapDarkTheme = staticCompositionLocalOf { false }

/** MapLibre style URIs for every combination of app theme and map source. */
object MapStyles {
    const val OFFLINE_LIGHT = "asset://map/demo-style.json"
    const val OFFLINE_DARK = "asset://map/demo-style-dark.json"
    const val ONLINE_LIGHT = "https://tiles.openfreemap.org/styles/liberty"
    const val ONLINE_DARK = "https://tiles.openfreemap.org/styles/dark"

    fun uri(dark: Boolean, online: Boolean = false): String = when {
        online && dark -> ONLINE_DARK
        online -> ONLINE_LIGHT
        dark -> OFFLINE_DARK
        else -> OFFLINE_LIGHT
    }
}
