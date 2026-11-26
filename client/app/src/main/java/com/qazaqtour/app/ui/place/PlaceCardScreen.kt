package com.qazaqtour.app.ui.place

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.R
import com.qazaqtour.app.data.PROBLEM_TYPES
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.data.ProblemReport
import com.qazaqtour.app.data.ProblemStore
import com.qazaqtour.app.data.Review
import com.qazaqtour.app.data.ReviewStore
import com.qazaqtour.app.data.SessionStore
import com.qazaqtour.app.data.averageRating
import com.qazaqtour.app.data.forecastFor
import com.qazaqtour.app.data.reviewWord
import com.qazaqtour.app.ui.components.CategoryBadge
import com.qazaqtour.app.ui.components.CircleIconButton
import com.qazaqtour.app.ui.components.FactTile
import com.qazaqtour.app.ui.components.InfoRow
import com.qazaqtour.app.ui.components.PlacePhoto
import com.qazaqtour.app.ui.components.SaveButton
import com.qazaqtour.app.ui.components.SectionCard
import com.qazaqtour.app.ui.components.SectionDivider
import com.qazaqtour.app.ui.navigation.ExternalMapsRow
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestDark
import com.qazaqtour.app.ui.theme.ForestLight
import com.qazaqtour.app.ui.theme.OutlineWarm
import com.qazaqtour.app.ui.theme.Terracotta
import com.qazaqtour.app.ui.theme.TextSecondary

private val sectionEmoji = mapOf(
    "Вход" to "🎟️",
    "Парковка" to "🅿️",
    "Туалеты" to "🚻",
    "Развлечения" to "🥾",
    "Климат" to "🌡️",
)

fun cardSections(place: Place): Map<String, String> {
    val missing = "нет данных"
    return linkedMapOf(
        "Вход" to place.entranceFee.ifBlank { missing },
        "Парковка" to place.parking.ifBlank { missing },
        "Туалеты" to place.toilets.ifBlank { missing },
        "Развлечения" to place.activities.ifBlank { missing },
        "Климат" to place.weather.ifBlank { missing },
    )
}

@Composable
fun PlaceCardScreen(
    placeId: String,
    isSaved: Boolean,
    onBack: () -> Unit,
    onSavedChange: (Boolean) -> Unit,
    onHelpClick: () -> Unit = {},
) {
    val place = remember(placeId) { PlaceRepository().byId(placeId) }
    var showReviewDialog by remember { mutableStateOf(false) }
    var showReportDialog by remember { mutableStateOf(false) }
    var reportThanks by remember { mutableStateOf(false) }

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

    val reviews = ReviewStore.forPlace(place.id)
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

                WeatherCard(place)

                SectionCard(title = "Как добраться") {
                    InfoRow("🚗", "На машине", place.howToGet)
                    SectionDivider()
                    InfoRow("🚌", "Без машины", place.withoutCar)
                    SectionDivider()
                    Column(modifier = Modifier.padding(vertical = 12.dp)) {
                        Text(
                            "Открыть в карте",
                            style = MaterialTheme.typography.labelLarge,
                            color = TextSecondary,
                        )
                        Spacer(Modifier.height(8.dp))
                        ExternalMapsRow(
                            latitude = place.latitude,
                            longitude = place.longitude,
                            label = place.name,
                        )
                    }
                }

                SectionCard(title = "На месте") {
                    cardSections(place).entries.forEachIndexed { index, (title, value) ->
                        if (index > 0) SectionDivider()
                        InfoRow(sectionEmoji[title] ?: "•", title, value)
                    }
                }

                ReviewsCard(
                    reviews = reviews,
                    onAddReview = { showReviewDialog = true },
                )

                SectionCard(title = "Безопасность") {
                    ActionRow(
                        emoji = "🆘",
                        title = "Экстренная помощь",
                        subtitle = "112 · контакты · правила посещения",
                        onClick = onHelpClick,
                    )
                    SectionDivider()
                    ActionRow(
                        emoji = "⚠️",
                        title = "Сообщить о проблеме",
                        subtitle = "Мусор, закрыто, опасно, дорога",
                        onClick = { showReportDialog = true },
                    )
                    if (reportThanks) {
                        SectionDivider()
                        Text(
                            text = "Спасибо! Сообщение сохранено.",
                            style = MaterialTheme.typography.labelLarge,
                            color = Forest,
                            modifier = Modifier.padding(vertical = 10.dp),
                        )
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

    if (showReviewDialog) {
        ReviewDialog(place = place, onDismiss = { showReviewDialog = false })
    }
    if (showReportDialog) {
        ReportDialog(
            place = place,
            onDismiss = { showReportDialog = false },
            onSent = { reportThanks = true },
        )
    }
}

@Composable
private fun WeatherCard(place: Place) {
    SectionCard(title = "Погода на 3 дня") {
        Row(modifier = Modifier.fillMaxWidth()) {
            forecastFor(place).forEach { day ->
                Column(
                    modifier = Modifier.weight(1f).padding(vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = day.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                    )
                    Text(text = day.icon, fontSize = 24.sp)
                    Text(text = "+${day.day}°", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "ночью +${day.night}°",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                    )
                }
            }
        }
    }
}

@Composable
private fun ReviewsCard(
    reviews: List<Review>,
    onAddReview: () -> Unit,
) {
    SectionCard(title = "Отзывы") {
        if (reviews.isEmpty()) {
            Text(
                text = "Пока нет отзывов. Будьте первым.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
                modifier = Modifier.padding(vertical = 12.dp),
            )
        } else {
            Row(
                modifier = Modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "★ ${"%.1f".format(averageRating(reviews))}",
                    style = MaterialTheme.typography.titleLarge,
                    color = Terracotta,
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "${reviews.size} ${reviewWord(reviews.size)}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                )
            }
            reviews.forEach { review ->
                SectionDivider()
                ReviewRow(review)
            }
        }
        OutlinedButton(
            onClick = onAddReview,
            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text("Оставить отзыв")
        }
    }
}

@Composable
private fun ReviewRow(review: Review) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier.size(34.dp).background(ForestLight, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = review.author.take(1),
                style = MaterialTheme.typography.titleSmall,
                color = ForestDark,
            )
        }
        Spacer(Modifier.width(10.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(review.author, style = MaterialTheme.typography.titleSmall)
                Text(
                    text = review.date,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary,
                )
            }
            Text(
                text = "★".repeat(review.rating) + "☆".repeat(5 - review.rating),
                color = Terracotta,
                fontSize = 12.sp,
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = review.text,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
            )
        }
    }
}

@Composable
private fun ActionRow(
    emoji: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(36.dp).background(ForestLight, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = emoji, fontSize = 16.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
        }
        Text(text = "›", fontSize = 22.sp, color = TextSecondary)
    }
}

@Composable
private fun ReviewDialog(place: Place, onDismiss: () -> Unit) {
    var rating by remember { mutableStateOf(5) }
    var text by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Оставить отзыв") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Оценка", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    (1..5).forEach { star ->
                        Text(
                            text = "★",
                            fontSize = 32.sp,
                            color = if (star <= rating) Terracotta else OutlineWarm,
                            modifier = Modifier.clickable { rating = star },
                        )
                    }
                }
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Что понравилось? Что стоит знать другим?") },
                    minLines = 3,
                    shape = RoundedCornerShape(14.dp),
                )
            }
        },
        confirmButton = {
            TextButton(
                enabled = text.isNotBlank(),
                onClick = {
                    ReviewStore.add(Review(place.id, "Вы", "сегодня", rating, text.trim()))
                    SessionStore.review(place)
                    onDismiss()
                },
            ) {
                Text("Отправить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        },
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ReportDialog(
    place: Place,
    onDismiss: () -> Unit,
    onSent: () -> Unit,
) {
    var type by remember { mutableStateOf(PROBLEM_TYPES.first()) }
    var comment by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Сообщить о проблеме") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Что случилось?", style = MaterialTheme.typography.labelLarge)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PROBLEM_TYPES.forEach { option ->
                        FilterChip(
                            selected = type == option,
                            onClick = { type = option },
                            label = { Text(option) },
                            shape = RoundedCornerShape(50),
                        )
                    }
                }
                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Комментарий (необязательно)") },
                    minLines = 2,
                    shape = RoundedCornerShape(14.dp),
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    ProblemStore.add(ProblemReport(place.id, type, comment.trim()))
                    SessionStore.report(place, type)
                    onSent()
                    onDismiss()
                },
            ) {
                Text("Отправить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Отмена") }
        },
    )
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
