package com.qazaqtour.app.feature.detail

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.CommunityStore
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.components.DifficultyBadge
import com.qazaqtour.app.core.ui.components.ElevationPoint
import com.qazaqtour.app.core.ui.components.ElevationProfileChart
import com.qazaqtour.app.core.ui.components.ExternalMapsRow
import com.qazaqtour.app.core.ui.components.InfrastructureRow
import com.qazaqtour.app.core.ui.components.LoadingView
import com.qazaqtour.app.core.ui.components.TrailPhotoGallery
import com.qazaqtour.app.core.ui.components.WeatherWidget
import com.qazaqtour.app.core.ui.components.generateElevationProfile
import com.qazaqtour.app.core.ui.state.UiState
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.SkyBlueAccent
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TrailDetailUiState(
    val trailState: UiState<Trail> = UiState.Loading,
    val isExportingGpx: Boolean = false,
    val exportSuccessMessage: String? = null
)

class TrailDetailViewModel(
    private val trailId: String,
    private val trailRepository: TrailRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrailDetailUiState())
    val uiState: StateFlow<TrailDetailUiState> = _uiState.asStateFlow()

    init {
        loadTrail()
    }

    private fun loadTrail() {
        viewModelScope.launch {
            _uiState.update { it.copy(trailState = UiState.Loading) }
            val trail = trailRepository.getTrailById(trailId)
            if (trail != null) {
                _uiState.update { it.copy(trailState = UiState.Success(trail)) }
            } else {
                _uiState.update { it.copy(trailState = UiState.Error("Маршрут не найден")) }
            }
        }
    }

    fun toggleOfflineSaved(trail: Trail) {
        viewModelScope.launch {
            val newStatus = !trail.isSavedOffline
            trailRepository.toggleSavedOffline(trail.id, newStatus)
            CommunityStore.logSave(trail.name, newStatus)
            _uiState.update {
                it.copy(
                    trailState = UiState.Success(trail.copy(isSavedOffline = newStatus)),
                    exportSuccessMessage = if (newStatus) "Маршрут сохранен офлайн" else "Удален из офлайн-базы"
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrailDetailScreen(
    viewModel: TrailDetailViewModel,
    onBackClick: () -> Unit,
    onOpenOnMap: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Детали маршрута", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { padding ->
        when (val result = state.trailState) {
            is UiState.Loading -> LoadingView(modifier = Modifier.padding(padding))
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    Text(result.message, color = Color.Red)
                }
            }
            is UiState.Empty -> Unit
            is UiState.Success -> {
                val trail = result.data
                LaunchedEffect(trail.id) {
                    CommunityStore.logView(trail.name)
                }
                val reviews = CommunityStore.reviewsFor(trail.id)
                var newRating by remember { mutableIntStateOf(5) }
                var newReviewText by remember { mutableStateOf("") }
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp)
                ) {
                    // Header Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = trail.region.displayName,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MountainGreenPrimary
                                )
                                DifficultyBadge(difficulty = trail.difficulty)
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = trail.name,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Key Stats Row
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceAround
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Дистанция", fontSize = 11.sp, color = TextMuted)
                                    Text("${trail.distanceKm} км", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Набор высоты", fontSize = 11.sp, color = TextMuted)
                                    Text("+${trail.elevationGainMeters} м", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("Время пути", fontSize = 11.sp, color = TextMuted)
                                    Text("${trail.durationMinutes / 60}ч ${trail.durationMinutes % 60}м", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Park Infrastructure Block
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Инфраструктура нацпарка",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            InfrastructureRow(infra = trail.infrastructure)
                            Spacer(modifier = Modifier.height(8.dp))
                            if (!trail.infrastructure.hasCellSignal) {
                                Text(
                                    text = "⚠️ Внимание: на маршруте отсутствует мобильная связь. Рекомендуется сохранить карту офлайн.",
                                    fontSize = 12.sp,
                                    color = Color(0xFFC62828),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Elevation Profile (real DEM elevations from routePoints when present)
                    val elevationProfile = if (trail.routePoints.size >= 2) {
                        val step = trail.distanceKm / (trail.routePoints.size - 1)
                        trail.routePoints.mapIndexed { idx, pt ->
                            ElevationPoint(distanceKm = step * idx, altitudeMeters = pt.ele)
                        }
                    } else {
                        generateElevationProfile(
                            distanceKm = trail.distanceKm,
                            startAltitude = 1800.0,
                            elevationGainMeters = trail.elevationGainMeters
                        )
                    }
                    ElevationProfileChart(elevationPoints = elevationProfile)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Weather
                    WeatherWidget(
                        latitude = trail.startLat,
                        longitude = trail.startLon,
                        elevationMeters = trail.elevationGainMeters + 1800,
                        regionName = trail.region.displayName
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Photo Gallery
                    TrailPhotoGallery(
                        trailName = trail.name,
                        imageUrls = trail.imageUrls
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Description
                    Text(
                        text = "Описание маршрута",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = trail.description,
                        fontSize = 14.sp,
                        lineHeight = 22.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { onOpenOnMap(trail.id) },
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
                        ) {
                            Icon(Icons.Default.Map, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text("На карту")
                        }

                        OutlinedButton(
                            onClick = { viewModel.toggleOfflineSaved(trail) },
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                if (trail.isSavedOffline) Icons.Default.DownloadDone else Icons.Default.CloudDownload,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(if (trail.isSavedOffline) "Сохранено" else "Скачать GPX")
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Построить маршрут до старта:",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    ExternalMapsRow(
                        latitude = trail.startLat,
                        longitude = trail.startLon,
                        label = trail.name
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = {
                            val shareText = buildString {
                                append("🏔️ Маршрут QazaqTour: ${trail.name}\n")
                                append("📍 Регион: ${trail.region.displayName}\n")
                                append("📏 Дистанция: ${trail.distanceKm} км • +${trail.elevationGainMeters} м\n")
                                append("📶 Связь: ${if (trail.infrastructure.hasCellSignal) "Есть" else "Нет (нужен офлайн GPX)"}")
                            }
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, trail.name)
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(intent, "Поделиться маршрутом"))
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text("Поделиться маршрутом")
                    }

                    if (state.exportSuccessMessage != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            color = Color(0xFFE8F5E9),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = state.exportSuccessMessage.orEmpty(),
                                fontSize = 13.sp,
                                color = MountainGreenPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Reviews & Ratings Section
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            val avg = if (reviews.isEmpty()) 0.0 else reviews.sumOf { it.rating }.toDouble() / reviews.size
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Отзывы туристов (${reviews.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                if (reviews.isNotEmpty()) {
                                    Text("★ ${String.format(java.util.Locale.US, "%.1f", avg)}", fontWeight = FontWeight.Bold, color = Color(0xFFF57F17))
                                }
                            }

                            reviews.forEach { rev ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("${rev.author} · ${"★".repeat(rev.rating)}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                        Text(rev.date, fontSize = 11.sp, color = TextMuted)
                                    }
                                    Text(rev.text, fontSize = 13.sp, color = TextMuted)
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Оценка:", fontSize = 12.sp, color = TextMuted)
                                (1..5).forEach { star ->
                                    IconButton(onClick = { newRating = star }, modifier = Modifier.size(28.dp)) {
                                        Icon(
                                            Icons.Default.Star,
                                            contentDescription = "$star",
                                            tint = if (star <= newRating) Color(0xFFFFB300) else Color.LightGray,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = newReviewText,
                                onValueChange = { newReviewText = it },
                                placeholder = { Text("Напишите отзыв о маршруте...", fontSize = 13.sp) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )

                            OutlinedButton(
                                onClick = {
                                    if (newReviewText.isNotBlank()) {
                                        CommunityStore.addReview(trail.id, trail.name, "Турист", newRating, newReviewText.trim())
                                        newReviewText = ""
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Оставить отзыв")
                            }
                        }
                    }
                }
            }
        }
    }
}
