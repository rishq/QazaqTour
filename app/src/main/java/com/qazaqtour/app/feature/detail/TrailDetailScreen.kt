package com.qazaqtour.app.feature.detail

import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.saveable.rememberSaveable
import com.qazaqtour.app.core.ui.theme.StarAmber
import androidx.compose.ui.text.style.TextAlign
import com.qazaqtour.app.core.ui.components.formatDistanceKm
import com.qazaqtour.app.core.ui.components.formatElevationGain
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.style.TextOverflow
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.annotation.StringRes
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImage
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.data.local.TrailCompletionEntity
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Review
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.repository.CompletionsRepository
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.domain.repository.PhotosRepository
import com.qazaqtour.app.core.domain.repository.ReviewsRepository
import com.qazaqtour.app.core.domain.util.ImageProcessor
import com.qazaqtour.app.core.domain.util.ListNameValidationResult
import com.qazaqtour.app.core.domain.util.ListNameValidator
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
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class TrailDetailUiState(
    val trailState: UiState<Trail> = UiState.Loading,
    val isExportingGpx: Boolean = false,
    @StringRes val exportSuccessMessageRes: Int? = null
)

private val HERO_HEIGHT = 240.dp

class TrailDetailViewModel(
    private val trailId: String,
    private val trailRepository: TrailRepository,
    private val reviewsRepository: ReviewsRepository,
    private val listsRepository: ListsRepository,
    private val completionsRepository: CompletionsRepository,
    private val photosRepository: PhotosRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrailDetailUiState())
    val uiState: StateFlow<TrailDetailUiState> = _uiState.asStateFlow()

    val reviews: StateFlow<List<Review>> = reviewsRepository.reviewsFor(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val isFavorite: StateFlow<Boolean> = listsRepository.membership(trailId)
        .map { it.contains("local:favorites") }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val listMembership: StateFlow<Set<String>> = listsRepository.membership(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val allLists: StateFlow<List<ListWithCount>> = listsRepository.lists()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val isCompleted: StateFlow<Boolean> = completionsRepository.isCompleted(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    val completions: StateFlow<List<TrailCompletionEntity>> = completionsRepository.completionsForTrail(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val myReview: StateFlow<Review?> = reviewsRepository.myReviewForTrail(trailId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    @OptIn(ExperimentalCoroutinesApi::class)
    val myReviewPhotos: StateFlow<List<UserPhoto>> = myReview.flatMapLatest { rev ->
        if (rev != null) photosRepository.forReview(rev.id)
        else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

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

    fun submitReview(
        context: Context,
        rating: Int,
        text: String,
        visitedAt: Long?,
        pendingUris: List<Uri>,
        pendingFiles: List<File>
    ) {
        viewModelScope.launch {
            val reviewId = reviewsRepository.upsertMyReview(trailId, rating, text, visitedAt)
            pendingUris.forEach { uri ->
                runCatching { photosRepository.addFromUri(uri = uri, trailId = trailId, reviewId = reviewId) }
            }
            pendingFiles.forEach { file ->
                runCatching { photosRepository.addFromCamera(photoFile = file, trailId = trailId, reviewId = reviewId) }
            }
        }
    }

    fun deleteMyReview() {
        val rev = myReview.value ?: return
        viewModelScope.launch {
            reviewsRepository.softDelete(rev.id)
        }
    }

    fun deletePhoto(photoId: String) {
        viewModelScope.launch {
            photosRepository.softDelete(photoId)
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            listsRepository.toggleFavorite(trailId)
        }
    }

    fun toggleListMembership(listId: String) {
        viewModelScope.launch {
            if (listMembership.value.contains(listId)) {
                listsRepository.removeTrail(listId, trailId)
            } else {
                listsRepository.addTrail(listId, trailId)
            }
        }
    }

    fun createListAndAddTrail(name: String) {
        viewModelScope.launch {
            val newListId = listsRepository.create(name)
            listsRepository.addTrail(newListId, trailId)
        }
    }

    fun markCompleted(dateMillis: Long) {
        viewModelScope.launch {
            completionsRepository.markCompleted(trailId, dateMillis)
        }
    }

    fun unmarkCompleted(completionId: String) {
        viewModelScope.launch {
            completionsRepository.unmark(completionId)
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
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val isFavorite by viewModel.isFavorite.collectAsStateWithLifecycle()
    val listMembership by viewModel.listMembership.collectAsStateWithLifecycle()
    val allLists by viewModel.allLists.collectAsStateWithLifecycle()
    val isCompleted by viewModel.isCompleted.collectAsStateWithLifecycle()
    val completions by viewModel.completions.collectAsStateWithLifecycle()
    val myReview by viewModel.myReview.collectAsStateWithLifecycle()
    val myReviewPhotos by viewModel.myReviewPhotos.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val shortDateFormat = remember { SimpleDateFormat("dd.MM.yy", Locale.getDefault()) }
    val fullDateFormat = remember { SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()) }

    var showListSheet by rememberSaveable { mutableStateOf(false) }
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    var showCompletionMenu by rememberSaveable { mutableStateOf(false) }
    var showCreateListDialog by rememberSaveable { mutableStateOf(false) }
    var newListNameInput by rememberSaveable { mutableStateOf("") }
    var newListNameValidation by remember { mutableStateOf<ListNameValidationResult>(ListNameValidationResult.Valid) }
    var showReviewEditor by rememberSaveable { mutableStateOf(false) }
    var showDeleteReviewDialog by rememberSaveable { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    val haptics = LocalHapticFeedback.current
    val statusBarPx = WindowInsets.statusBars.getTop(LocalDensity.current)
    val collapseDistance = with(LocalDensity.current) { (HERO_HEIGHT - 64.dp).toPx() } - statusBarPx
    val trailOrNull = (state.trailState as? UiState.Success)?.data

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            trailOrNull?.let { trail ->
                Surface(color = MaterialTheme.colorScheme.surface, shadowElevation = 8.dp) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onOpenOnMap(trail.id) },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(Icons.Default.Map, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(stringResource(R.string.trail_open_map), maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
                        }
                        OutlinedButton(
                            onClick = {
                                haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.toggleOfflineSaved(trail)
                            },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) {
                            Icon(
                                if (trail.isSavedOffline) Icons.Default.DownloadDone else Icons.Default.CloudDownload,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(
                                if (trail.isSavedOffline) stringResource(R.string.trail_saved_btn) else stringResource(R.string.trail_download_gpx),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    ) { padding ->
        // No top padding: the hero photo draws behind the status bar.
        Box(modifier = Modifier.fillMaxSize().padding(bottom = padding.calculateBottomPadding())) {
        when (val result = state.trailState) {
            is UiState.Loading -> LoadingView(modifier = Modifier.statusBarsPadding().padding(top = 64.dp))
            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.trail_not_found), color = MaterialTheme.colorScheme.error)
                }
            }
            is UiState.Empty -> Unit
            is UiState.Success -> {
                val trail = result.data
                val reviews by viewModel.reviews.collectAsStateWithLifecycle()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                ) {
                  Box(
                      modifier = Modifier
                          .fillMaxWidth()
                          .height(HERO_HEIGHT)
                          .clipToBounds()
                          .background(MaterialTheme.colorScheme.surfaceVariant)
                  ) {
                      Box(
                          // Parallax: the photo scrolls at half speed.
                          modifier = Modifier.fillMaxSize().graphicsLayer { translationY = scrollState.value * 0.5f },
                          contentAlignment = Alignment.Center
                      ) {
                          Icon(
                              Icons.Default.Landscape,
                              contentDescription = null,
                              tint = MaterialTheme.colorScheme.outline,
                              modifier = Modifier.size(64.dp)
                          )
                          trail.imageUrls.firstOrNull()?.let { url ->
                              AsyncImage(
                                  model = url,
                                  contentDescription = trail.name,
                                  modifier = Modifier.fillMaxSize(),
                                  contentScale = ContentScale.Crop
                              )
                          }
                      }
                  }
                  Column(modifier = Modifier.background(MaterialTheme.colorScheme.background).padding(16.dp)) {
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

                            // Key Stats Row or POI indicator
                            if (trail.distanceKm <= 0.0) {
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = stringResource(R.string.trail_point_of_interest),
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            } else {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(stringResource(R.string.activity_metrics_distance), fontSize = 11.sp, color = TextMuted, textAlign = TextAlign.Center)
                                        Text(formatDistanceKm(trail.distanceKm), fontSize = 16.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    }
                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(stringResource(R.string.trail_elevation_gain_label), fontSize = 11.sp, color = TextMuted, textAlign = TextAlign.Center)
                                        Text(formatElevationGain(trail.elevationGainMeters), fontSize = 16.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    }
                                    Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(stringResource(R.string.trail_time_label), fontSize = 11.sp, color = TextMuted, textAlign = TextAlign.Center)
                                        Text(
                                            "${trail.durationMinutes / 60} ${stringResource(R.string.unit_h)} ${trail.durationMinutes % 60} ${stringResource(R.string.unit_min)}",
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center
                                        )
                                    }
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
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                    Text(
                                        text = stringResource(R.string.trail_no_cell_warning),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Elevation Profile
                    val elevationProfile = remember(trail) { if (trail.routePoints.size >= 2) {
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
                    } }
                    ElevationProfileChart(elevationPoints = elevationProfile)

                    Spacer(modifier = Modifier.height(16.dp))

                    // Weather
                    WeatherWidget(
                        latitude = trail.startLat,
                        longitude = trail.startLon,
                        elevationMeters = remember(trail) { trail.routePoints.firstOrNull { it.ele.isFinite() }?.ele?.toInt() ?: 1800 },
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

                    Spacer(modifier = Modifier.height(20.dp))

                    // Secondary Action buttons (Row 2: Add to List + Mark Completed)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Add to list button
                        OutlinedButton(
                            onClick = { showListSheet = true },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.BookmarkBorder, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(stringResource(R.string.trail_add_to_list))
                        }

                        // Mark completed button with menu
                        Box(modifier = Modifier.weight(1f)) {
                            if (isCompleted) {
                                val latestDate = completions.firstOrNull()?.completedAtMillis
                                val dateStr = if (latestDate != null) {
                                    shortDateFormat.format(Date(latestDate))
                                } else ""
                                val labelText = stringResource(R.string.trail_completed_date, dateStr)

                                Button(
                                    onClick = { showCompletionMenu = true },
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = MountainGreenPrimary)
                                ) {
                                    Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.size(4.dp))
                                    Text(labelText, fontSize = 12.sp, maxLines = 1)
                                }

                                DropdownMenu(
                                    expanded = showCompletionMenu,
                                    onDismissRequest = { showCompletionMenu = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.trail_add_another_completion)) },
                                        leadingIcon = { Icon(Icons.Default.Add, contentDescription = null) },
                                        onClick = {
                                            showCompletionMenu = false
                                            showDatePicker = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.trail_remove_completion)) },
                                        leadingIcon = { Icon(Icons.Default.DeleteOutline, contentDescription = null) },
                                        onClick = {
                                            showCompletionMenu = false
                                            completions.firstOrNull()?.id?.let(viewModel::unmarkCompleted)
                                        }
                                    )
                                }
                            } else {
                                OutlinedButton(
                                    onClick = { showDatePicker = true },
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.CheckCircleOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.size(6.dp))
                                    Text(stringResource(R.string.trail_mark_completed), fontSize = 12.sp, lineHeight = 14.sp, maxLines = 2, textAlign = TextAlign.Center)
                                }
                            }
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
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.size(6.dp))
                        Text(stringResource(R.string.common_share))
                    }

                    state.exportSuccessMessageRes?.let { msgRes ->
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(msgRes),
                                fontSize = 13.sp,
                                color = MountainGreenPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Reviews & Ratings Section (Phase 8 full implementation)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            val avg = remember(reviews) { if (reviews.isEmpty()) 0.0 else reviews.sumOf { it.rating }.toDouble() / reviews.size }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${stringResource(R.string.trail_reviews_title)} (${reviews.size})", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                                if (reviews.isNotEmpty()) {
                                    Text("★ ${String.format(Locale.US, "%.1f", avg)}", fontWeight = FontWeight.Bold, color = StarAmber)
                                }
                            }

                            // 1. User's Own Review Card (if exists)
                            val userReview = myReview
                            if (userReview != null) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = MountainGreenPrimary.copy(alpha = 0.06f))
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = stringResource(R.string.trail_your_review),
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MountainGreenPrimary,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Row {
                                                IconButton(
                                                    onClick = { showReviewEditor = true },
                                                    modifier = Modifier.size(48.dp)
                                                ) {
                                                    Icon(Icons.Default.Edit, contentDescription = null, tint = MountainGreenPrimary, modifier = Modifier.size(16.dp))
                                                }
                                                IconButton(
                                                    onClick = { showDeleteReviewDialog = true },
                                                    modifier = Modifier.size(48.dp)
                                                ) {
                                                    Icon(Icons.Default.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp))
                                                }
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(4.dp))
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text("★".repeat(userReview.rating), color = StarAmber, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                            Spacer(modifier = Modifier.width(8.dp))
                                            val dateStr = fullDateFormat.format(Date(userReview.createdAtMillis))
                                            Text(dateStr, fontSize = 11.sp, color = TextMuted)
                                        }

                                        if (userReview.text.isNotBlank()) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(userReview.text, fontSize = 13.sp)
                                        }

                                        // Attached Photos for this review
                                        if (myReviewPhotos.isNotEmpty()) {
                                            Spacer(modifier = Modifier.height(8.dp))
                                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                items(myReviewPhotos, key = { it.id }, contentType = { "myReviewPhotos" }) { photo ->
                                                    val photoFile = remember(photo.fileName) {
                                                        File(context.filesDir, "photos/${photo.fileName}")
                                                    }
                                                    AsyncImage(
                                                        model = photoFile,
                                                        contentDescription = null,
                                                        contentScale = ContentScale.Crop,
                                                        modifier = Modifier
                                                            .size(60.dp)
                                                            .clip(RoundedCornerShape(8.dp))
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                // Write Review Button
                                OutlinedButton(
                                    onClick = { showReviewEditor = true },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Default.Star, contentDescription = null, modifier = Modifier.size(18.dp), tint = StarAmber)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(stringResource(R.string.trail_write_review))
                                }
                            }

                            Spacer(modifier = Modifier.height(8.dp))

                            // 2. Other reviews list
                            val otherReviews = remember(reviews, userReview?.id) { reviews.filter { it.id != userReview?.id } }
                            if (otherReviews.isEmpty() && userReview == null) {
                                Text(
                                    text = stringResource(R.string.trail_no_reviews),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextMuted
                                )
                            } else {
                                otherReviews.forEach { rev ->
                                    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                        Row(
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(rev.authorName, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                            val dateStr = fullDateFormat.format(Date(rev.createdAtMillis))
                                            Text(dateStr, fontSize = 11.sp, color = TextMuted)
                                        }
                                        Text("★".repeat(rev.rating), color = StarAmber, fontSize = 12.sp)
                                        if (rev.text.isNotBlank()) {
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(rev.text, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))
                                        }
                                    }
                                }
                            }
                        }
                    }
                  }
                }
            }
        }

            // Collapsing top bar: transparent over the photo, solid once it scrolls away.
            val collapsed = { if (trailOrNull == null) 1f else (scrollState.value / collapseDistance).coerceIn(0f, 1f) }
            val barColor = MaterialTheme.colorScheme.surface
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .drawBehind {
                        // Scrim so status bar icons stay readable over the photo.
                        if (statusBarPx > 0) {
                            drawRect(
                                Brush.verticalGradient(
                                    listOf(barColor.copy(alpha = 0.8f), Color.Transparent),
                                    endY = statusBarPx * 1.2f
                                )
                            )
                        }
                        drawRect(barColor, alpha = collapsed())
                    }
                    .statusBarsPadding()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val buttonColors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = barColor.copy(alpha = 0.85f),
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
                FilledIconButton(onClick = onBackClick, modifier = Modifier.size(48.dp), colors = buttonColors) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.common_back))
                }
                Text(
                    text = trailOrNull?.name.orEmpty(),
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(horizontal = 8.dp).graphicsLayer { alpha = collapsed() }
                )
                FilledIconButton(
                    onClick = {
                        haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.toggleFavorite()
                    },
                    modifier = Modifier.size(48.dp),
                    colors = buttonColors
                ) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = stringResource(R.string.lists_favorites),
                        tint = if (isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }


    // ModalBottomSheet for Lists membership
    if (showListSheet) {
        ModalBottomSheet(
            onDismissRequest = { showListSheet = false },
            sheetState = rememberModalBottomSheetState()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Text(
                    text = stringResource(R.string.lists_sheet_title),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))

                allLists.forEach { list ->
                    val displayName = when (list.type) {
                        "FAVORITES" -> stringResource(R.string.lists_favorites)
                        "WANT_TO_DO" -> stringResource(R.string.lists_want_to_do)
                        else -> list.name
                    }
                    val isChecked = listMembership.contains(list.id)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.toggleListMembership(list.id) }
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = displayName,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        newListNameInput = ""
                        newListNameValidation = ListNameValidationResult.Valid
                        showCreateListDialog = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.lists_sheet_new))
                }

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    // Create List Dialog from BottomSheet
    if (showCreateListDialog) {
        val existingNames = allLists.map { it.name }
        AlertDialog(
            onDismissRequest = { showCreateListDialog = false },
            title = { Text(stringResource(R.string.lists_create_dialog_title)) },
            text = {
                Column {
                    OutlinedTextField(
                        value = newListNameInput,
                        onValueChange = { newListNameInput = it },
                        label = { Text(stringResource(R.string.lists_name_hint)) },
                        singleLine = true,
                        isError = newListNameValidation != ListNameValidationResult.Valid,
                        supportingText = {
                            when (newListNameValidation) {
                                ListNameValidationResult.Empty -> Text(stringResource(R.string.lists_validation_empty))
                                ListNameValidationResult.TooLong -> Text(stringResource(R.string.lists_validation_length))
                                ListNameValidationResult.Duplicate -> Text(stringResource(R.string.lists_validation_duplicate))
                                ListNameValidationResult.Valid -> Unit
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val validation = ListNameValidator.validate(newListNameInput, existingNames)
                        if (validation == ListNameValidationResult.Valid) {
                            viewModel.createListAndAddTrail(newListNameInput.trim())
                            showCreateListDialog = false
                        } else {
                            newListNameValidation = validation
                        }
                    }
                ) {
                    Text(stringResource(R.string.common_save))
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateListDialog = false }) {
                    Text(stringResource(R.string.common_cancel))
                }
            }
        )
    }

    // DatePicker Dialog for Mark Completed
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = System.currentTimeMillis(),
            selectableDates = object : SelectableDates {
                override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                    return utcTimeMillis <= System.currentTimeMillis()
                }
            }
        )
        val screenWidth = LocalConfiguration.current.screenWidthDp
        DatePickerDialog(
            modifier = if (screenWidth < 360) Modifier.scale(screenWidth / 360f) else Modifier,
            properties = DialogProperties(usePlatformDefaultWidth = false),
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                Button(
                    onClick = {
                        val dateMillis = datePickerState.selectedDateMillis ?: System.currentTimeMillis()
                        viewModel.markCompleted(dateMillis)
                        showDatePicker = false
                    }
                ) {
                    Text(stringResource(R.string.common_confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) {
                    Text(stringResource(R.string.common_cancel))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    // Review Editor Sheet
    if (showReviewEditor) {
        val existingRev = myReview
        ReviewEditorSheet(
            isEditing = existingRev != null,
            initialRating = existingRev?.rating ?: 5,
            initialText = existingRev?.text.orEmpty(),
            initialVisitedAt = existingRev?.visitedAtMillis,
            initialPhotos = myReviewPhotos,
            onDismiss = { showReviewEditor = false },
            onSubmit = { rating, text, visitedAt, pendingUris, pendingFiles ->
                viewModel.submitReview(context, rating, text, visitedAt, pendingUris, pendingFiles)
                showReviewEditor = false
            },
            onDeleteExistingPhoto = { photoId ->
                viewModel.deletePhoto(photoId)
            }
        )
    }

    // Delete Review Confirmation Dialog
    if (showDeleteReviewDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteReviewDialog = false },
            title = { Text(stringResource(R.string.review_delete)) },
            text = { Text(stringResource(R.string.review_delete_confirm)) },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteMyReview()
                        showDeleteReviewDialog = false
                    }
                ) {
                    Text(stringResource(R.string.common_delete))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteReviewDialog = false }) {
                    Text(stringResource(R.string.common_cancel))
                }
            }
        )
    }
}
