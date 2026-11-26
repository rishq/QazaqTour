package com.qazaqtour.app.ui.profile

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qazaqtour.app.data.Place

@Composable
fun ProfileScreen(
    savedPlaces: List<Place> = emptyList(),
    onPlaceClick: (String) -> Unit = {},
) {
    var showLogin by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Профиль", style = MaterialTheme.typography.headlineLarge)
        Text(
            "Сохраняйте места и планируйте поездки по Казахстану.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Button(
            onClick = { showLogin = true },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Вход или регистрация")
        }

        Text("Сохранённые места", style = MaterialTheme.typography.titleLarge)
        if (savedPlaces.isEmpty()) {
            Text("Пока нет сохранённых мест", style = MaterialTheme.typography.bodyMedium)
        } else {
            savedPlaces.forEach { place ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlaceClick(place.id) },
                ) {
                    Text(
                        place.name,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }
        }
    }

    if (showLogin) {
        AlertDialog(
            onDismissRequest = { showLogin = false },
            title = { Text("Вход или регистрация") },
            text = { Text("Это макет. Авторизация будет добавлена в основном приложении.") },
            confirmButton = {
                TextButton(onClick = { showLogin = false }) { Text("Понятно") }
            },
        )
    }
}
