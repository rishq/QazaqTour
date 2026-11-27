package com.qazaqtour.app.feature.detail

import android.content.Intent
import androidx.annotation.StringRes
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Review
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.repository.ReviewsRepository
import com.qazaqtour.app.core.ui.components.DifficultyBadge
import com.qazaqtour.app.core.ui.components.ElevationPoint
import com.qazaqtour.app.core.ui.components.ElevationProfileChart
import com.qazaqtour.app.core.ui.components.ExternalMapsRow
import com.qazaqtour.app.core.ui.components.InfrastructureRow
import com.qazaqtour.app.core.ui.components.LoadingView
import com.qazaqtour.app.core.ui.components.TrailPhotoGallery
import com.qazaqtour.app.core.ui.components.WeatherWidget
import com.qazaqtour.app.core.ui.components.generateElevationProfile
import com.qazaqtour.app.core.ui.model.labelRes
import com.qazaqtour.app.core.ui.state.UiState
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class TrailDetailUiState(
    val trailState: UiState<Trail> = UiState.Loading,
    val isExportingGpx: Boolean = false,
    @StringRes val exportSuccessMessageRes: Int? = null
)

class TrailDetailViewModel(
    private val trailId: String,
    private val trailRepository: TrailRepository,
    private val reviewsRepository: ReviewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrailDetailUiState())
    val uiState: StateFlow<TrailDetailUiState> = _uiState.asStateFlow()

    val reviews: StateFlow<List<Review>> = reviewsRepository.reviewsFor(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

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
                _uiState.update { it.copy(trailState = UiState.Error("NOT_FOUND")) }
            }
        }
    }

    fun toggleOfflineSaved(trail: Trail) {
        viewModelScope.launch {
            val newStatus = !trail.isSavedOffline
            trailRepository.toggleSavedOffline(trail.id, newStatus)
            _uiState.update {
                it.copy(
                    trailState = UiState.Success(trail.copy(isSavedOffline = newStatus)),
                    exportSuccessMessageRes = if (newStatus) R.string.trail_saved_offline else R.string.trail_removed_from_offline
                )
            }
        }
    }

    fun submitReview(rating: Int, text: String) {
        viewModelScope.launch {
            reviewsRepository.upsertMyReview(trailId, rating, text, System.currentTimeMillis())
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
                title = { Text(stringResource(R.string.trail_details), fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.common_back))
                    }
                }
            )
        }
    ) { padding ->
        when (val result = state.trailState) {
            is UiState.Loading -> LoadingView(modifier = Modifier.padding(padding))
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.trail_not_found), color = Color.Red)
                }
            }
            is UiState.Empty -> Unit
            is UiState.Success -> {
                val trail = result.data
                val reviews by viewModel.reviews.collectAsState()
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
                                    text = stringResource(trail.region.labelRes),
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
                                    Text(stringResource(R.string.activity_metrics_distance), fontSize = 11.sp, color = TextMuted)
                                    Text("${trail.distanceKm} ${stringResource(R.string.unit_km)}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(stringResource(R.string.trail_elevation_gain_label), fontSize = 11.sp, color = TextMuted)
                                    Text("+${trail.elevationGainMeters} ${stringResource(R.string.unit_m)}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                }
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(stringResource(R.string.trail_time_label), fontSize = 11.sp, color = TextMuted)
                                    Text(
                                        "${trail.durationMinutes / 60} ${stringResource(R.string.unit_h)} ${trail.durationMinutes % 60} ${stringResource(R.string.unit_min)}",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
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
                                text = stringResource(R.string.trail_infrastructure),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            InfrastructureRow(infra = trail.infrastructure)
                            Spacer(modifier = Modifier.height(8.dp))
                            if (!trail.infrastructure.hasCellSignal) {
                                Text(
                                    text = stringResource(R.string.trail_no_cell_warning),
                                    fontSize = 12.sp,
                                    color = Color(0xFFC62828),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Elevation Profile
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
                        regionName = stringResource(trail.region.labelRes)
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
                        text = stringResource(R.string.trail_description_title),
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
                            Text(stringResource(R.string.trail_open_map))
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
                            Text(if (trail.isSavedOffline) stringResource(R.string.trail_saved_btn) else stringResource(R.string.trail_download_gpx))
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = stringResource(R.string.trail_build_route_to_start),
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
                            val regName = context.getString(trail.region.labelRes)
                            val hasSignal = if (trail.infrastructure.hasCellSignal) {
                                context.getString(R.string.trail_cell_yes)
                            } else {
                                context.getString(R.string.trail_cell_no)
                            }
                            val shareText = context.getString(
                                R.string.trail_share_format,
                                trail.name,
                                regName,
                                trail.distanceKm,
                                trail.elevationGainMeters,
                                hasSignal
                            )
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, trail.name)
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(intent, context.getString(R.string.common_share)))
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(R.string.common_share))
                    }

                    if (state.exportSuccessMessageRes != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            color = Color(0xFFE8F5E9),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(state.exportSuccessMessageRes!!),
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
                                Text("${stringResource(R.string.trail_reviews_title)} (${reviews.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                if (reviews.isNotEmpty()) {
                                    Text("★ ${String.format(java.util.Locale.US, "%.1f", avg)}", fontWeight = FontWeight.Bold, color = Color(0xFFF57F17))
                                }
                            }

                            reviews.forEach { rev ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("${rev.authorName} · ${"★".repeat(rev.rating)}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                        val dateStr = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.getDefault()).format(rev.createdAtMillis)
                                        Text(dateStr, fontSize = 11.sp, color = TextMuted)
                                    }
                                    Text(rev.text, fontSize = 13.sp, color = TextMuted)
                                }
                            }

                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(stringResource(R.string.review_rating_label), fontSize = 12.sp, color = TextMuted)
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
                                placeholder = { Text(stringResource(R.string.review_text_hint), fontSize = 13.sp) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )

                            OutlinedButton(
                                onClick = {
                                    if (newReviewText.isNotBlank()) {
                                        viewModel.submitReview(newRating, newReviewText.trim())
                                        newReviewText = ""
                                    }
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text(stringResource(R.string.trail_write_review))
                            }
                        }
                    }
                }
            }
        }
    }
}
