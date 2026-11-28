package com.qazaqtour.app.feature.profile

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.ActivitySummary
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.CompletionWithTrail
import com.qazaqtour.app.core.domain.model.ProfileData
import com.qazaqtour.app.core.domain.model.ProfileStats
import com.qazaqtour.app.core.domain.model.ReviewWithTrail
import com.qazaqtour.app.core.domain.model.StatsPeriod
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.repository.AchievementsRepository
import com.qazaqtour.app.core.domain.repository.ActivityRepository
import com.qazaqtour.app.core.domain.repository.CompletionsRepository
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.domain.repository.PhotosRepository
import com.qazaqtour.app.core.domain.repository.ProfileRepository
import com.qazaqtour.app.core.domain.repository.ReviewsRepository
import com.qazaqtour.app.core.domain.repository.SettingsRepository
import com.qazaqtour.app.core.domain.repository.StatsRepository
import com.qazaqtour.app.core.domain.util.AchievementProgress
import com.qazaqtour.app.core.domain.util.UnitSystem
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileUiState(
    val selectedPeriod: StatsPeriod = StatsPeriod.ALL_TIME,
    val selectedTab: Int = 0, // 0: Activities, 1: Lists, 2: Completed, 3: Reviews, 4: Photos
    val activityTypeFilter: String? = null,
    val activitySort: String = "DATE_DESC",
    val isFillCardDismissed: Boolean = false,
    val selectedPhotoForViewer: UserPhoto? = null
)

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileViewModel(
    private val profileRepository: ProfileRepository,
    private val statsRepository: StatsRepository,
    private val activityRepository: ActivityRepository,
    private val listsRepository: ListsRepository,
    private val completionsRepository: CompletionsRepository,
    private val reviewsRepository: ReviewsRepository,
    private val photosRepository: PhotosRepository,
    private val achievementsRepository: AchievementsRepository,
    private val settingsRepository: SettingsRepository,
    private val trailRepository: TrailRepository,
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProfileUiState(
            selectedPeriod = saved["period"] ?: StatsPeriod.ALL_TIME,
            activityTypeFilter = saved["activityFilter"]
        )
    )
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    val profile: StateFlow<ProfileData> = profileRepository.profile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ProfileData())

    val unitSystem: StateFlow<UnitSystem> = settingsRepository.unitSystem
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UnitSystem.METRIC)

    val stats: StateFlow<ProfileStats> = _uiState
        .map { it.selectedPeriod }
        .flatMapLatest { period -> statsRepository.stats(period) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ProfileStats())

    val activities: StateFlow<List<ActivitySummary>> = combine(
        _uiState.map { it.activityTypeFilter },
        _uiState.map { it.activitySort }
    ) { filter, sort -> filter to sort }
        .flatMapLatest { (filter, sort) -> activityRepository.summaries(filter, sort) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lists: StateFlow<List<ListWithCount>> = listsRepository.lists()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val offlineTrailsCount: StateFlow<Int> = trailRepository.savedTrails
        .map { it.size }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val completions: StateFlow<List<CompletionWithTrail>> = completionsRepository.completions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val reviews: StateFlow<List<ReviewWithTrail>> = reviewsRepository.myReviews()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val photos: StateFlow<List<UserPhoto>> = photosRepository.photos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val achievements: StateFlow<List<AchievementProgress>> = achievementsRepository.progress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectPeriod(period: StatsPeriod) {
        saved["period"] = period
        _uiState.update { it.copy(selectedPeriod = period) }
    }

    fun selectTab(tab: Int) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun setActivityFilter(type: String?) {
        saved["activityFilter"] = type
        _uiState.update { it.copy(activityTypeFilter = type) }
    }

    fun setActivitySort(sort: String) {
        _uiState.update { it.copy(activitySort = sort) }
    }

    fun dismissFillCard() {
        _uiState.update { it.copy(isFillCardDismissed = true) }
    }

    fun selectPhotoForViewer(photo: UserPhoto?) {
        _uiState.update { it.copy(selectedPhotoForViewer = photo) }
    }

    fun createList(name: String) {
        viewModelScope.launch {
            listsRepository.create(name)
        }
    }

    fun deleteActivity(id: Long) {
        viewModelScope.launch {
            // An ACTIVITY-sourced completion is linked to this id. Removing the
            // track without removing its completion keeps the trail counted as
            // completed in stats and achievements (BH-2).
            completionsRepository.unmarkByActivityId(id)
            activityRepository.softDelete(id)
        }
    }

    fun restoreActivity(id: Long) {
        viewModelScope.launch {
            activityRepository.restore(id)
        }
    }

    fun deleteReview(id: String) {
        viewModelScope.launch {
            reviewsRepository.softDelete(id)
        }
    }

    fun restoreReview(id: String) {
        viewModelScope.launch {
            reviewsRepository.restore(id)
        }
    }

    fun deletePhoto(id: String) {
        viewModelScope.launch {
            photosRepository.softDelete(id)
        }
    }

    fun restorePhoto(id: String) {
        viewModelScope.launch {
            photosRepository.restore(id)
        }
    }

    fun unmarkCompletion(completionId: String) {
        viewModelScope.launch {
            completionsRepository.unmark(completionId)
        }
    }
}
