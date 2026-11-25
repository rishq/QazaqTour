package com.qazaqtour.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.qazaqtour.app.core.ui.theme.QazaqTourTheme
import com.qazaqtour.app.navigation.QazaqTourAppNavigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QazaqTourTheme {
                QazaqTourAppNavigation()
            }
        }
    }
}
