package com.qazaqtour.app.ui.place

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.R
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.ui.components.CategoryBadge
import com.qazaqtour.app.ui.components.CircleIconButton
import com.qazaqtour.app.ui.components.FactTile
import com.qazaqtour.app.ui.components.InfoRow
import com.qazaqtour.app.ui.components.PlacePhoto
import com.qazaqtour.app.ui.components.SaveButton
import com.qazaqtour.app.ui.components.SectionCard
import com.qazaqtour.app.ui.components.SectionDivider
import com.qazaqtour.app.ui.theme.Terracotta
import com.qazaqtour.app.ui.theme.TextSecondary

private val sectionEmoji = mapOf(
    "Вход" to "🎟️",
    "Парковка" to "🅿️",
    "Туалеты" to "🚻",
    "Развлечения" to "🥾",
    "Погода" to "☀️",
)

fun cardSections(place: Place): Map<String, String> {
    val missing = "нет данных"
    return linkedMapOf(
        "Вход" to place.entranceFee.ifBlank { missing },
        "Парковка" to place.parking.ifBlank { missing },
        "Туалеты" to place.toilets.ifBlank { missing },
        "Развлечения" to place.activities.ifBlank { missing },
        "Погода" to place.weather.ifBlank { missing },
    )
}

@Composable
fun PlaceCardScreen(
    placeId: String,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSavedChange: (Boolean) -> Unit,
) {
    val place = remember(placeId) { PlaceRepository().byId(placeId) }

    if (place == null) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Место не найдено", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            TextButton(onClick = onBack) { Text("Назад") }
        }
        return
    }

    val bottomInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = bottomInset + 24.dp),
    ) {
        item {
            PlaceHero(
                place = place,
                saved = isSaved,
                onBack = onBack,
                onToggleSave = { onSavedChange(!isSaved) },
            )
        }
        item {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FactTile("🚗", "Дорога", place.driveTime, Modifier.weight(1f))
                    FactTile("📅", "Сезон", place.bestSeason, Modifier.weight(1f))
                    FactTile("📍", "Формат", place.category, Modifier.weight(1f))
                }

                Text(
                    text = place.description,
                    style = MaterialTheme.typography.bodyLarge,
                )

                SectionCard(title = "Как добраться") {
                    InfoRow("🚗", "На машине", place.howToGet)
                    SectionDivider()
                    InfoRow("🚌", "Без машины", place.withoutCar)
                }

                SectionCard(title = "На месте") {
                    cardSections(place).entries.forEachIndexed { index, (title, value) ->
                        if (index > 0) SectionDivider()
                        InfoRow(sectionEmoji[title] ?: "•", title, value)
                    }
                }

                SaveButton(saved = isSaved, onClick = { onSavedChange(!isSaved) })

                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    Text(
                        "Источник данных: ${place.source}",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                    )
                    Text(
                        place.photoCredit,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                    )
                }
            }
        }
    }
}

@Composable
private fun PlaceHero(
    place: Place,
    saved: Boolean,
    onBack: () -> Unit,
    onToggleSave: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxWidth().height(350.dp)) {
        PlacePhoto(
            place = place,
            modifier = Modifier.matchParentSize(),
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color.Black.copy(alpha = 0.34f),
                        0.45f to Color.Transparent,
                        1f to Color.Black.copy(alpha = 0.78f),
                    ),
                ),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            CircleIconButton(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Назад",
                onClick = onBack,
            )
            CircleIconButton(
                painter = painterResource(
                    if (saved) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark,
                ),
                contentDescription = if (saved) "Убрать из сохранённых" else "Сохранить",
                onClick = onToggleSave,
                tint = if (saved) Terracotta else Color(0xFF1B2620),
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(horizontal = 16.dp, vertical = 14.dp),
        ) {
            CategoryBadge(place.category)
            Spacer(Modifier.height(8.dp))
            Text(
                text = place.name,
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
            )
            Spacer(Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.9f),
                    modifier = Modifier.size(15.dp),
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = "${place.region} · ${place.driveTime}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.92f),
                )
            }
        }
    }
}
