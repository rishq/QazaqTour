package com.qazaqtour.app.ui.places

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.data.filterPlaces
import com.qazaqtour.app.ui.components.CategoryChips
import com.qazaqtour.app.ui.components.EmptyState
import com.qazaqtour.app.ui.components.PlaceListCard
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.OutlineWarm
import com.qazaqtour.app.ui.theme.TextSecondary

@Composable
fun PlacesListScreen(onPlaceClick: (String) -> Unit) {
    val allPlaces = remember { PlaceRepository().all() }
    var query by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf<String?>(null) }
    val places = filterPlaces(allPlaces, query, category)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Column {
                Text("Места", style = MaterialTheme.typography.headlineLarge)
                Text(
                    "${allPlaces.size} направлений по Казахстану",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                )
            }
        }

        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Название, область или активность") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                trailingIcon = if (query.isNotEmpty()) {
                    {
                        IconButton(onClick = { query = "" }) {
                            Icon(Icons.Default.Close, contentDescription = "Очистить")
                        }
                    }
                } else {
                    null
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedBorderColor = Forest,
                    unfocusedBorderColor = OutlineWarm,
                ),
            )
        }

        item {
            CategoryChips(selected = category, onSelect = { category = it })
        }

        item {
            Text(
                "Найдено: ${places.size}",
                style = MaterialTheme.typography.labelLarge,
                color = TextSecondary,
            )
        }

        if (places.isEmpty()) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    EmptyState(
                        emoji = "🧭",
                        title = "Ничего не найдено",
                        text = "Попробуйте другое название или категорию.",
                    )
                    TextButton(onClick = {
                        query = ""
                        category = null
                    }) {
                        Text("Сбросить фильтры")
                    }
                }
            }
        } else {
            items(places, key = { it.id }) { place ->
                PlaceListCard(place = place, onClick = { onPlaceClick(place.id) })
            }
        }
    }
}
