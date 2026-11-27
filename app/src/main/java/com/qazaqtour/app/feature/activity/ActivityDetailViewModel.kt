package com.qazaqtour.app.feature.activity

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import com.qazaqtour.app.R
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
import com.qazaqtour.app.core.domain.util.GeoMath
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
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import java.io.File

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
    private val settingsRepository: SettingsRepository,
    private val applicationScope: CoroutineScope
) : ViewModel() {

    private val _uiState = MutableStateFlow(ActivityDetailUiState())
    val uiState: StateFlow<ActivityDetailUiState> = _uiState.asStateFlow()

    private var notesSaveJob: Job? = null
    private var pointsLoaded = false
    private var notesDirty = false

    init {
        loadActivity()
        observeSettings()
        observePhotos()
    }

    private fun loadActivity() {
        viewModelScope.launch {
            combine(activityRepository.observe(activityId), trailRepository.allTrails) { detail, trails -> detail to trails }
                .collect { (detail, trails) ->
                if (detail == null) {
                    _uiState.update { it.copy(isLoading = false, isDeleted = true) }
                    return@collect
                }

                val pts = if (pointsLoaded) _uiState.value.points else activityRepository.loadPoints(activityId).also { pointsLoaded = true }
                val elevPts = if (_uiState.value.elevationPoints.isNotEmpty() || pts.size < 2) _uiState.value.elevationPoints else buildElevationPoints(pts)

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
                        allTrails = trails,
                        notes = if (it.activity == null || !notesDirty) detail.notes else it.notes,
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
        notesDirty = true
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
        applicationScope.launch {
            activityRepository.update(
                id = detail.id,
                title = detail.title,
                type = detail.activityType,
                notes = currentNotes,
                rating = detail.rating,
                trailId = detail.trailId
            )
            // Only retire the dirty flag when no newer keystroke arrived while
            // the write was in flight. Otherwise the newer debounce must stay
            // responsible for persisting the latest text (BH-4).
            if (_uiState.value.notes == currentNotes) {
                notesDirty = false
            }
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
            completionsRepository.unmarkByActivityId(detail.id)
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
            completionsRepository.unmarkByActivityId(detail.id)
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
            // An undecodable file makes ImageProcessor return null, which the
            // repository turns into an exception. Never let that kill the app.
            runCatching { photosRepository.addFromUri(uri = uri, activityId = activityId) }
                .onFailure { _uiState.update { it.copy(snackbarMessageRes = R.string.photo_failed_snackbar) } }
        }
    }

    fun addPhotoFile(photoFile: File) {
        viewModelScope.launch {
            runCatching { photosRepository.addFromCamera(photoFile = photoFile, activityId = activityId) }
                .onFailure { _uiState.update { it.copy(snackbarMessageRes = R.string.photo_failed_snackbar) } }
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
        val withAlt = points.filter { it.altitudeMeters.isFinite() }
        if (withAlt.size < 2) return emptyList()

        var cumulativeKm = 0.0
        val result = ArrayList<ElevationPoint>(withAlt.size)
        result.add(ElevationPoint(0.0, withAlt[0].altitudeMeters))

        for (i in 1 until withAlt.size) {
            val p1 = withAlt[i - 1]
            val p2 = withAlt[i]
            val distKm = GeoMath.haversineMeters(p1.latitude, p1.longitude, p2.latitude, p2.longitude) / 1000.0
            cumulativeKm += distKm
            result.add(ElevationPoint(cumulativeKm, p2.altitudeMeters))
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

}
