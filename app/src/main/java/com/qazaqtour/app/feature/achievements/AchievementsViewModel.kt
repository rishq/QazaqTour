package com.qazaqtour.app.feature.achievements

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.domain.repository.AchievementsRepository
import com.qazaqtour.app.core.domain.util.AchievementProgress
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AchievementsViewModel(
    achievementsRepository: AchievementsRepository
) : ViewModel() {

    val achievements: StateFlow<List<AchievementProgress>> = achievementsRepository.progress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
