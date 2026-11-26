package com.qazaqtour.app.ui.places

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.qazaqtour.app.data.PlaceRepository

@Composable
fun PlacesListScreen(onPlaceClick: (String) -> Unit) {
    val places = PlaceRepository().all()

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        item {
            Text(
                "Места Казахстана",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 12.dp),
            )
        }
        items(places, key = { it.id }) { place ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .clickable { onPlaceClick(place.id) },
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(place.name, style = MaterialTheme.typography.titleLarge)
                    Text(place.description, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
