package com.qazaqtour.app.ui.navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.data.HikingRoute
import com.qazaqtour.app.data.Place
import com.qazaqtour.app.data.PlaceRepository
import com.qazaqtour.app.data.RouteRepository
import com.qazaqtour.app.data.activityLabel
import com.qazaqtour.app.data.formatDistance
import com.qazaqtour.app.data.formatDuration
import com.qazaqtour.app.ui.theme.Forest
import com.qazaqtour.app.ui.theme.ForestLight
import com.qazaqtour.app.ui.theme.TextSecondary

@Composable
fun NavigationScreen(onRouteClick: (String) -> Unit) {
    val context = LocalContext.current
    val routes = remember { RouteRepository.get(context).routes }
    val places = remember { PlaceRepository().all().associateBy { it.id } }
    val totalKm = routes.sumOf { it.distanceM } / 1000.0

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Text("Навигация", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(4.dp))
            Text(
                "${routes.size} маршрутов · ${formatDistance(totalKm * 1000)} · GPS-трекинг",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary,
            )
        }

        items(routes, key = { it.id }) { route ->
            RouteListCard(
                route = route,
                place = places[route.placeId],
                onClick = { onRouteClick(route.id) },
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = ForestLight,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Маршруты уже внутри приложения",
                        style = MaterialTheme.typography.titleSmall,
                        color = Forest,
                        fontWeight = FontWeight.SemiBold,
                    )
                    Text(
                        "Карта и треки работают без интернета. GPS нужен только для подсчёта пройденного пути.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Forest,
                    )
                }
            }
        }
    }
}

@Composable
private fun RouteListCard(route: HikingRoute, place: Place?, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(158.dp)
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)),
        ) {
            if (place != null) {
                Image(
                    painter = painterResource(place.photoRes),
                    contentDescription = route.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
            } else {
                Box(Modifier.fillMaxSize().background(ForestLight))
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color.Transparent, Color.Black.copy(alpha = 0.62f)),
                        ),
                    ),
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.92f),
                modifier = Modifier.align(Alignment.TopStart).padding(12.dp),
            ) {
                Text(
                    "Офлайн",
                    style = MaterialTheme.typography.labelSmall,
                    color = Forest,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
            }
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.Black.copy(alpha = 0.48f),
                modifier = Modifier.align(Alignment.TopEnd).padding(12.dp),
            ) {
                Text(
                    route.difficulty,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                )
            }
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 14.dp, vertical = 12.dp),
            ) {
                Text(
                    route.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                )
                Text(
                    listOfNotNull(place?.name, route.subtitle).distinct().joinToString(" · "),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.82f),
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Metric("📏", formatDistance(route.distanceM))
            Spacer(Modifier.width(16.dp))
            Metric("⛰", "+${route.ascentM} м")
            Spacer(Modifier.width(16.dp))
            Metric("⏱", formatDuration(route.durationFor(activityLabel(route.activity))))
            Spacer(Modifier.weight(1f))
            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = TextSecondary,
            )
        }
    }
}

@Composable
private fun Metric(emoji: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(emoji, fontSize = 13.sp)
        Spacer(Modifier.width(4.dp))
        Text(
            value,
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary,
        )
    }
}
