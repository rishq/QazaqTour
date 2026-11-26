package com.qazaqtour.app.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.data.ActivityItem
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.ui.components.EmptyState
import com.qazaqtour.app.ui.components.SectionDivider
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestDark
import com.qazaqtour.app.ui.theme.ForestLight
import com.qazaqtour.app.ui.theme.TextSecondary

private val HelpCardColor = Color(0xFFF8E7DC)
private val HelpTextColor = Color(0xFF7A3A1C)
private val HelpSubtextColor = Color(0xFF8A5A42)

@Composable
fun ProfileScreen(
    savedPlaces: List<Place> = emptyList(),
    viewedPlaces: List<Place> = emptyList(),
    activity: List<ActivityItem> = emptyList(),
    myReviewCount: Int = 0,
    onPlaceClick: (String) -> Unit = {},
    onHelpClick: () -> Unit = {},
) {
    var showLogin by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Text("Профиль", style = MaterialTheme.typography.headlineLarge)
        }

        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .background(ForestLight, CircleShape),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = ForestDark,
                                modifier = Modifier.size(28.dp),
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Гость", style = MaterialTheme.typography.titleLarge)
                            Text(
                                "Сохранения хранятся на этом устройстве",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                    }
                    Button(
                        onClick = { showLogin = true },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                    ) {
                        Text("Вход или регистрация")
                    }
                }
            }
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Stat("🔖", "${savedPlaces.size}", "Сохранено")
                    Stat("👀", "${viewedPlaces.size}", "Просмотрено")
                    Stat("⭐", "$myReviewCount", "Отзывы")
                }
            }
        }

        item {
            Card(
                onClick = onHelpClick,
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HelpCardColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("🆘", fontSize = 24.sp)
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Экстренная помощь",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = HelpTextColor,
                        )
                        Text(
                            "112 · контакты · правила посещения",
                            style = MaterialTheme.typography.bodySmall,
                            color = HelpSubtextColor,
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowRight,
                        contentDescription = null,
                        tint = HelpSubtextColor,
                    )
                }
            }
        }

        item { SectionHeader("Сохранённые", savedPlaces.size) }

        if (savedPlaces.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    EmptyState(
                        emoji = "🔖",
                        title = "Пока пусто",
                        text = "Нажмите «Сохранить место» в карточке — оно появится здесь.",
                    )
                }
            }
        } else {
            items(savedPlaces, key = { "saved-${it.id}" }) { place ->
                PlaceRow(place = place, onClick = { onPlaceClick(place.id) })
            }
        }

        item { SectionHeader("История", viewedPlaces.size) }

        if (viewedPlaces.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    EmptyState(
                        emoji = "🕘",
                        title = "История пуста",
                        text = "Открытые места появятся здесь.",
                    )
                }
            }
        } else {
            items(viewedPlaces, key = { "history-${it.id}" }) { place ->
                PlaceRow(place = place, onClick = { onPlaceClick(place.id) })
            }
        }

        item { SectionHeader("Активность", activity.size) }

        if (activity.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    EmptyState(
                        emoji = "✨",
                        title = "Пока тихо",
                        text = "Здесь появятся сохранения, отзывы и сообщения.",
                    )
                }
            }
        } else {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)) {
                        activity.take(8).forEachIndexed { index, entry ->
                            if (index > 0) SectionDivider()
                            ActivityRow(entry)
                        }
                    }
                }
            }
        }

        item {
            Text("О приложении", style = MaterialTheme.typography.titleLarge)
        }

        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
            ) {
                Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp)) {
                    AboutRow("🗺️", "Офлайн-карта", "Казахстан, работает без интернета")
                    SectionDivider()
                    AboutRow("📚", "Источники данных", "Гос-/нацпарки, демо")
                    SectionDivider()
                    AboutRow("ℹ️", "Версия", "0.3 · хакатон-макет")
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

@Composable
private fun RowScope.Stat(emoji: String, value: String, label: String) {
    Column(
        modifier = Modifier.weight(1f),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(emoji, fontSize = 18.sp)
        Text(
            value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
        )
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}

@Composable
private fun SectionHeader(title: String, count: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        if (count > 0) {
            Text(
                "$count",
                style = MaterialTheme.typography.labelLarge,
                color = Forest,
            )
        }
    }
}

@Composable
private fun ActivityRow(item: ActivityItem) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(item.emoji, fontSize = 18.sp)
        Spacer(Modifier.width(10.dp))
        Text(item.text, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun PlaceRow(
    place: Place,
    onClick: () -> Unit,
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(place.photoRes),
                contentDescription = place.name,
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(14.dp)),
                contentScale = ContentScale.Crop,
            )
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(place.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    place.region,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                )
            }
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = TextSecondary,
            )
        }
    }
}

@Composable
private fun AboutRow(emoji: String, title: String, subtitle: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(emoji, fontSize = 20.sp)
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
            )
        }
    }
}
