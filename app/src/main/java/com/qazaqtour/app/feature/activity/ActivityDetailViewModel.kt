package com.qazaqtour.app.feature.activity

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.ActivityDetail
import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.repository.ActivityRepository
import com.qazaqtour.app.core.domain.repository.CompletionsRepository
import com.qazaqtour.app.core.domain.repository.PhotosRepository
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.util.ImageProcessor
import com.qazaqtour.app.core.domain.util.TrailMatcher
import com.qazaqtour.app.core.domain.util.UnitSystem
import com.qazaqtour.app.core.ui.components.ElevationPoint
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import kotlin.math.asin
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

data class ActivityDetailUiState(
    val activity: ActivityDetail? = null,
    val points: List<GeoPoint> = emptyList(),
    val elevationPoints: List<ElevationPoint> = emptyList(),
    val linkedTrail: Trail? = null,
    val suggestedTrail: Trail? = null,
    val allTrails: List<Trail> = emptyList(),
    val photos: List<UserPhoto> = emptyList(),
    val unitSystem: UnitSystem = UnitSystem.METRIC,
    val isLoading: Boolean = true,
    val isDeleted: Boolean = false,
    val showEditTitleDialog: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val showLinkTrailDialog: Boolean = false,
    val trailSearchQuery: String = "",
    val notes: String = "",
    val titleInput: String = "",
    val snackbarMessageRes: Int? = null,
    val canUndoDelete: Boolean = false
)

class ActivityDetailViewModel(
    val activityId: Long,
    private val activityRepository: ActivityRepository,
    private val trailRepository: TrailRepository,
    private val completionsRepository: CompletionsRepository,
    private val photosRepository: PhotosRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ActivityDetailUiState())
    val uiState: StateFlow<ActivityDetailUiState> = _uiState.asStateFlow()

    private var notesSaveJob: Job? = null

    init {
        loadActivity()
        observeSettings()
        observePhotos()
    }

    private fun loadActivity() {
        viewModelScope.launch {
            val trails = trailRepository.allTrails.first()
            _uiState.update { it.copy(allTrails = trails) }

            activityRepository.observe(activityId).collect { detail ->
                if (detail == null) {
                    _uiState.update { it.copy(isLoading = false, isDeleted = true) }
                    return@collect
                }

                val pts = activityRepository.loadPoints(activityId)
                val elevPts = buildElevationPoints(pts)

                val linked = detail.trailId?.let { id -> trails.find { it.id == id } }
                val suggested = if (linked == null && pts.isNotEmpty()) {
                    val firstPt = pts.first()
                    TrailMatcher.suggest(firstPt.latitude, firstPt.longitude, trails)
                } else null

                _uiState.update {
                    it.copy(
                        activity = detail,
                        points = pts,
                        elevationPoints = elevPts,
                        linkedTrail = linked,
                        suggestedTrail = suggested,
                        notes = detail.notes,
                        titleInput = detail.title,
                        isLoading = false
                    )
                }
            }
        }
    }

    private fun observeSettings() {
        viewModelScope.launch {
            settingsRepository.unitSystem.collect { unit ->
                _uiState.update { it.copy(unitSystem = unit) }
            }
        }
    }

    private fun observePhotos() {
        viewModelScope.launch {
            photosRepository.forActivity(activityId).collect { photoList ->
                _uiState.update { it.copy(photos = photoList) }
            }
        }
    }

    fun openEditTitleDialog() {
        val currentTitle = _uiState.value.activity?.title.orEmpty()
        _uiState.update { it.copy(showEditTitleDialog = true, titleInput = currentTitle) }
    }

    fun closeEditTitleDialog() {
        _uiState.update { it.copy(showEditTitleDialog = false) }
    }

    fun updateTitleInput(value: String) {
        _uiState.update { it.copy(titleInput = value) }
    }

    fun saveTitle() {
        val detail = _uiState.value.activity ?: return
        val newTitle = _uiState.value.titleInput.trim()
        if (newTitle.isBlank()) return
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = newTitle,
                type = detail.activityType,
                notes = detail.notes,
                rating = detail.rating,
                trailId = detail.trailId
            )
            _uiState.update { it.copy(showEditTitleDialog = false) }
        }
    }

    fun updateActivityType(newType: String) {
        val detail = _uiState.value.activity ?: return
        if (detail.activityType == newType) return
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = newType,
                notes = detail.notes,
                rating = detail.rating,
                trailId = detail.trailId
            )
        }
    }

    fun updateRating(newRating: Int) {
        val detail = _uiState.value.activity ?: return
        val updated = if (detail.rating == newRating) null else newRating
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = detail.activityType,
                notes = detail.notes,
                rating = updated,
                trailId = detail.trailId
            )
        }
    }

    fun onNotesChanged(newNotes: String) {
        _uiState.update { it.copy(notes = newNotes) }
        notesSaveJob?.cancel()
        notesSaveJob = viewModelScope.launch {
            delay(600)
            flushNotes()
        }
    }

    fun flushNotes() {
        val detail = _uiState.value.activity ?: return
        val currentNotes = _uiState.value.notes
        if (detail.notes == currentNotes) return
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = detail.activityType,
                notes = currentNotes,
                rating = detail.rating,
                trailId = detail.trailId
            )
        }
    }

    fun openLinkTrailDialog() {
        _uiState.update { it.copy(showLinkTrailDialog = true, trailSearchQuery = "") }
    }

    fun closeLinkTrailDialog() {
        _uiState.update { it.copy(showLinkTrailDialog = false, trailSearchQuery = "") }
    }

    fun updateTrailSearchQuery(query: String) {
        _uiState.update { it.copy(trailSearchQuery = query) }
    }

    fun linkToTrail(trailId: String) {
        val detail = _uiState.value.activity ?: return
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = detail.activityType,
                notes = detail.notes,
                rating = detail.rating,
                trailId = trailId
            )
            completionsRepository.markCompleted(
                trailId = trailId,
                dateMillis = detail.startedAtMillis,
                activityId = detail.id
            )
            closeLinkTrailDialog()
        }
    }

    fun unlinkTrail() {
        val detail = _uiState.value.activity ?: return
        viewModelScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = detail.activityType,
                notes = detail.notes,
                rating = detail.rating,
                trailId = null
            )
            completionsRepository.unmarkByActivityId(detail.id)
        }
    }

    fun openDeleteDialog() {
        _uiState.update { it.copy(showDeleteDialog = true) }
    }

    fun closeDeleteDialog() {
        _uiState.update { it.copy(showDeleteDialog = false) }
    }

    fun confirmDelete(onDeleted: () -> Unit) {
        val detail = _uiState.value.activity ?: return
        viewModelScope.launch {
            activityRepository.softDelete(detail.id)
            _uiState.update { it.copy(showDeleteDialog = false, isDeleted = true) }
            onDeleted()
        }
    }

    fun restoreActivity() {
        viewModelScope.launch {
            activityRepository.restore(activityId)
            _uiState.update { it.copy(isDeleted = false) }
        }
    }

    suspend fun exportGpx(): String? {
        return activityRepository.exportGpx(activityId)
    }

    fun addPhotoUri(context: Context, uri: Uri) {
        viewModelScope.launch {
            val processedFile = ImageProcessor.processPhoto(context, uri)
            if (processedFile != null) {
                photosRepository.addFromCamera(photoFile = processedFile, activityId = activityId)
            } else {
                photosRepository.addFromUri(uri = uri, activityId = activityId)
            }
        }
    }

    fun addPhotoFile(photoFile: File) {
        viewModelScope.launch {
            photosRepository.addFromCamera(photoFile = photoFile, activityId = activityId)
        }
    }

    fun deletePhoto(photoId: String) {
        viewModelScope.launch {
            photosRepository.softDelete(photoId)
        }
    }

    override fun onCleared() {
        super.onCleared()
        flushNotes()
    }

    private fun buildElevationPoints(points: List<GeoPoint>): List<ElevationPoint> {
        val withAlt = points.filter { it.altitudeMeters != null }
        if (withAlt.size < 2) return emptyList()

        var cumulativeKm = 0.0
        val result = ArrayList<ElevationPoint>(withAlt.size)
        result.add(ElevationPoint(0.0, withAlt[0].altitudeMeters!!))

        for (i in 1 until withAlt.size) {
            val p1 = withAlt[i - 1]
            val p2 = withAlt[i]
            val distKm = haversineDistanceMeters(p1.latitude, p1.longitude, p2.latitude, p2.longitude) / 1000.0
            cumulativeKm += distKm
            result.add(ElevationPoint(cumulativeKm, p2.altitudeMeters!!))
        }

        if (result.size <= 200) return result
        val step = result.size.toDouble() / 199.0
        val decimated = mutableListOf<ElevationPoint>()
        for (i in 0 until 199) {
            val idx = (i * step).toInt().coerceAtMost(result.lastIndex)
            decimated.add(result[idx])
        }
        decimated.add(result.last())
        return decimated
    }

    private fun haversineDistanceMeters(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val earthRadius = 6_371_000.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val rLat1 = Math.toRadians(lat1)
        val rLat2 = Math.toRadians(lat2)
        val a = sin(dLat / 2) * sin(dLat / 2) + cos(rLat1) * cos(rLat2) * sin(dLon / 2) * sin(dLon / 2)
        return 2 * earthRadius * asin(sqrt(a))
    }
}
