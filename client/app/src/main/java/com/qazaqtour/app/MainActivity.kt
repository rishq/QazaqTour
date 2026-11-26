package com.qazaqtour.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.qazaqtour.app.ui.map.MapScreen
import com.qazaqtour.app.ui.theme.QazaqTourTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QazaqTourTheme {
                MapScreen(onPlaceClick = { })
            }
        }
    }
}
