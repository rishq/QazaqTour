package com.qazaqtour.app.ui.place

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.ui.theme.NatureGreenLight

fun cardSections(place: Place): Map<String, String> {
    val missing = "нет данных"
    return linkedMapOf(
        "Как добраться" to place.howToGet.ifBlank { missing },
        "Без машины" to place.withoutCar.ifBlank { missing },
        "Вход" to place.entranceFee.ifBlank { missing },
        "Парковка" to place.parking.ifBlank { missing },
        "Туалеты" to place.toilets.ifBlank { missing },
        "Развлечения" to place.activities.ifBlank { missing },
        "Погода" to place.weather.ifBlank { missing },
        "Источник" to place.source.ifBlank { missing },
    )
}

@Composable
fun PlaceCardScreen(
    placeId: String,
    onBack: () -> Unit,
    onSavedChange: (Boolean) -> Unit,
) {
    val place = PlaceRepository().byId(placeId)
    var saved by remember { mutableStateOf(false) }

    if (place == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Место не найдено", style = MaterialTheme.typography.headlineMedium)
            TextButton(onClick = onBack) { Text("Назад") }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Text("Назад") }
            Text(place.name, style = MaterialTheme.typography.headlineMedium, modifier = Modifier.weight(1f))
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(NatureGreenLight),
            contentAlignment = Alignment.Center,
        ) {
            Text("Фото места", style = MaterialTheme.typography.bodyLarge)
        }

        Text(place.description, style = MaterialTheme.typography.bodyLarge)
        Text(
            "Координаты: ${place.latitude}, ${place.longitude}",
            style = MaterialTheme.typography.bodyMedium,
        )

        cardSections(place).forEach { (title, value) ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(title, fontWeight = FontWeight.SemiBold)
                    Text(value, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        Button(
            onClick = {
                saved = !saved
                onSavedChange(saved)
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(if (saved) "В сохранённых" else "Сохранить место")
        }
    }
}
