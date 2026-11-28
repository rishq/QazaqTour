package com.qazaqtour.app.feature.navigation

import android.os.SystemClock
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.repository.RoutingRepository
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.domain.model.RoutePlan
import com.qazaqtour.app.core.domain.model.TravelMode
import com.qazaqtour.app.core.domain.util.RouteGeometry
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.abs

data class NavigationArgs(
    val startLat: Double,
    val startLon: Double,
    val destinationLat: Double,
    val destinationLon: Double,
    val mode: TravelMode,
    val destinationName: String
)

data class NavigationUiState(
    val destinationName: String,
    val route: RoutePlan? = null,
    val isLoading: Boolean = true,
    val hasError: Boolean = false,
    val isPaused: Boolean = false,
    val elapsedSeconds: Long = 0,
    val distanceTraveledMeters: Double = 0.0,
    val elevationGainMeters: Double = 0.0,
    val remainingMeters: Double = 0.0,
    val currentSpeedKmh: Double = 0.0,
    val averagePaceMinPerKm: Double = 0.0,
    val progress: Float = 0f,
    val userLat: Double,
    val userLon: Double,
    val bearing: Float = 0f,
    val currentElevationMeters: Double? = null,
    val isPanelExpanded: Boolean = true,
    val showReportDialog: Boolean = false,
    val showSummary: Boolean = false,
    val reportSent: Boolean = false,
    val reportError: Boolean = false
)

class NavigationViewModel(
    private val startLat: Double,
    private val startLon: Double,
    private val destinationLat: Double,
    private val destinationLon: Double,
    private val mode: TravelMode,
    destinationName: String,
    private val routingRepository: RoutingRepository,
    private val trackingRepository: TrackingRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        NavigationUiState(
            destinationName = destinationName,
            userLat = startLat,
            userLon = startLon,
            bearing = RouteGeometry.bearingDegrees(startLat, startLon, destinationLat, destinationLon)
        )
    )
    val uiState: StateFlow<NavigationUiState> = _uiState.asStateFlow()

    private var routeJob: Job? = null
    private var routeLengthMeters = 0.0
    private var lastFixLat: Double? = null
    private var lastFixLon: Double? = null
    private var lastFixAtMillis: Long = 0L
    private var lastAltitude: Double? = null
    /** Discard the first fix after a pause so paused-time movement is not counted. */
    private var resetNextFix = false
    private var startedAtMillis = SystemClock.elapsedRealtime()
    private var pausedAtMillis: Long? = null
    private var totalPausedMillis = 0L

    init {
        loadRoute()
        viewModelScope.launch {
            while (isActive) {
                delay(1_000)
                val state = _uiState.value
                if (!state.isPaused && !state.showSummary) {
                    _uiState.update {
                        it.copy(elapsedSeconds = elapsedSeconds(), averagePaceMinPerKm = averagePace())
                    }
                }
            }
        }
    }

    fun retry() {
        loadRoute()
    }

    fun onLocation(
        lat: Double,
        lon: Double,
        altitudeMeters: Double?,
        speedMetersPerSecond: Float,
        accuracyMeters: Float
    ) {
        val state = _uiState.value
        val route = state.route
        if (route == null || state.showSummary) return

        val now = SystemClock.elapsedRealtime()
        if (state.isPaused) {
            _uiState.update { it.copy(userLat = lat, userLon = lon) }
            return
        }

        if (resetNextFix) {
            // The user may have kept moving (or GPS may have drifted) while
            // paused. Re-anchor here and skip this fix's distance delta.
            lastFixLat = lat
            lastFixLon = lon
            lastFixAtMillis = now
            resetNextFix = false
        } else if (accuracyMeters <= 60f) {
            val previousLat = lastFixLat
            val previousLon = lastFixLon
            if (previousLat != null && previousLon != null) {
                val delta = RouteGeometry.distanceMeters(previousLat, previousLon, lat, lon)
                val seconds = (now - lastFixAtMillis) / 1000.0
                if (delta in 1.5..150.0 && seconds > 0.0) {
                    val speed = if (speedMetersPerSecond >= 0f) {
                        speedMetersPerSecond * 3.6
                    } else {
                        (delta / seconds) * 3.6
                    }
                    _uiState.update {
                        it.copy(
                            distanceTraveledMeters = it.distanceTraveledMeters + delta,
                            currentSpeedKmh = speed
                        )
                    }
                }
            }
            lastFixLat = lat
            lastFixLon = lon
            lastFixAtMillis = now
        }

        if (altitudeMeters != null) {
            val previousAltitude = lastAltitude
            if (previousAltitude != null) {
                val difference = altitudeMeters - previousAltitude
                if (difference > 3.0) {
                    _uiState.update {
                        it.copy(elevationGainMeters = it.elevationGainMeters + difference)
                    }
                }
                if (abs(difference) > 1.0) lastAltitude = altitudeMeters
            } else {
                lastAltitude = altitudeMeters
            }
        }

        val totalMeters = routeLengthMeters.takeIf { it > 1.0 } ?: route.distanceMeters
        val progressMeters = RouteGeometry.projectProgressMeters(route.points, lat, lon)
        val remaining = (totalMeters - progressMeters).coerceAtLeast(0.0)
        val progress = if (totalMeters > 0.0) {
            (progressMeters / totalMeters).toFloat().coerceIn(0f, 1f)
        } else {
            0f
        }

        _uiState.update {
            it.copy(
                userLat = lat,
                userLon = lon,
                remainingMeters = remaining,
                progress = progress,
                currentElevationMeters = altitudeMeters,
                bearing = RouteGeometry.bearingDegrees(lat, lon, destinationLat, destinationLon),
                elapsedSeconds = elapsedSeconds(),
                averagePaceMinPerKm = averagePace()
            )
        }
    }

    fun togglePause() {
        val now = SystemClock.elapsedRealtime()
        val paused = _uiState.value.isPaused
        if (paused) {
            pausedAtMillis?.let { totalPausedMillis += now - it }
            pausedAtMillis = null
            resetNextFix = true
            lastAltitude = null
        } else {
            pausedAtMillis = now
        }
        _uiState.update { it.copy(isPaused = !paused) }
    }

    fun togglePanel() {
        _uiState.update { it.copy(isPanelExpanded = !it.isPanelExpanded) }
    }

    fun finish() {
        _uiState.update { it.copy(showSummary = true) }
    }

    fun openReportDialog() {
        _uiState.update { it.copy(showReportDialog = true) }
    }

    fun dismissReportDialog() {
        _uiState.update { it.copy(showReportDialog = false) }
    }

    fun reportProblem(note: String) {
        val state = _uiState.value
        viewModelScope.launch {
            val result = runCatching {
                trackingRepository.submitEcoReport(
                    latitude = state.userLat,
                    longitude = state.userLon,
                    category = "NAVIGATION",
                    note = note
                )
            }
            _uiState.update {
                it.copy(
                    showReportDialog = false,
                    reportSent = result.isSuccess,
                    reportError = result.isFailure
                )
            }
        }
    }

    fun clearReportStatus() {
        _uiState.update { it.copy(reportSent = false, reportError = false) }
    }

    private fun loadRoute() {
        routeJob?.cancel()
        _uiState.update { it.copy(isLoading = true, hasError = false) }
        routeJob = viewModelScope.launch {
            val result = routingRepository.route(
                fromLat = startLat,
                fromLon = startLon,
                toLat = destinationLat,
                toLon = destinationLon,
                mode = mode
            )
            result.onSuccess { plan ->
                routeLengthMeters = RouteGeometry.totalLengthMeters(plan.points)
                    .takeIf { it > 1.0 } ?: plan.distanceMeters
                startedAtMillis = SystemClock.elapsedRealtime()
                totalPausedMillis = 0L
                pausedAtMillis = null
                _uiState.update {
                    it.copy(
                        route = plan,
                        isLoading = false,
                        remainingMeters = plan.distanceMeters
                    )
                }
                val elevations = routingRepository.elevationProfile(plan.points)
                if (elevations.isNotEmpty()) {
                    _uiState.update {
                        it.copy(route = it.route?.copy(elevations = elevations))
                    }
                }
            }.onFailure {
                _uiState.update { it.copy(isLoading = false, hasError = true) }
            }
        }
    }

    private fun elapsedSeconds(): Long {
        val now = SystemClock.elapsedRealtime()
        val runningPause = pausedAtMillis?.let { now - it } ?: 0L
        return ((now - startedAtMillis - totalPausedMillis - runningPause) / 1000L)
            .coerceAtLeast(0L)
    }

    private fun averagePace(): Double {
        val state = _uiState.value
        if (state.distanceTraveledMeters < 20.0) return 0.0
        val minutes = state.elapsedSeconds / 60.0
        return minutes / (state.distanceTraveledMeters / 1000.0)
    }
}
