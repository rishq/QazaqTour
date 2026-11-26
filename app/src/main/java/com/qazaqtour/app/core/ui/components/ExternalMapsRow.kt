package com.qazaqtour.app.core.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class MapProvider(val label: String, val packageName: String) {
    TWO_GIS("2ГИС", "ru.dublgis.dgismobile"),
    GOOGLE("Google Maps", "com.google.android.apps.maps"),
    YANDEX("Яндекс", "ru.yandex.yandexnavi")
}

fun openInExternalMap(context: Context, provider: MapProvider, latitude: Double, longitude: Double, label: String) {
    val encodedLabel = Uri.encode(label)
    val appUri = when (provider) {
        MapProvider.GOOGLE -> Uri.parse("geo:$latitude,$longitude?q=$latitude,$longitude($encodedLabel)")
        MapProvider.TWO_GIS -> Uri.parse("https://2gis.kz/geo/$longitude,$latitude")
        MapProvider.YANDEX -> Uri.parse("yandexnavi://build_route_on_map?lat_to=$latitude&lon_to=$longitude")
    }
    val webUri = when (provider) {
        MapProvider.GOOGLE -> Uri.parse("https://maps.google.com/?q=$latitude,$longitude")
        MapProvider.TWO_GIS -> Uri.parse("https://2gis.kz/geo/$longitude,$latitude")
        MapProvider.YANDEX -> Uri.parse("https://yandex.ru/maps/?rtext=~$latitude,$longitude&rtt=auto")
    }
    val appIntent = Intent(Intent.ACTION_VIEW, appUri).setPackage(provider.packageName)
    try {
        context.startActivity(appIntent)
    } catch (_: Exception) {
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, webUri))
        } catch (_: Exception) {
            Toast.makeText(context, "Не найдено приложение карт", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun ExternalMapsRow(
    latitude: Double,
    longitude: Double,
    label: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MapProvider.entries.forEach { provider ->
            Surface(
                onClick = { openInExternalMap(context, provider, latitude, longitude, label) },
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, Color.Black.copy(alpha = 0.12f))
            ) {
                Text(
                    text = provider.label,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                )
            }
        }
    }
}
