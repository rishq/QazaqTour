package com.qazaqtour.app.feature.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.local.CommunityStore
import com.qazaqtour.app.core.data.local.UserPreferencesDataStore
import com.qazaqtour.app.core.data.repository.TrackingRepository
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.RecordedTrack
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.components.TrailCard
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class ProfileUiState(
    val selectedTab: Int = 0 // 0: Офлайн-маршруты, 1: История походов
)

class ProfileViewModel(
    userPreferencesDataStore: UserPreferencesDataStore,
    trailRepository: TrailRepository,
    trackingRepository: TrackingRepository
) : ViewModel() {

    val userName: StateFlow<String> = userPreferencesDataStore.userNameFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Турист")

    val savedTrails: StateFlow<List<Trail>> = trailRepository.savedTrails
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val recordedTracks: StateFlow<List<RecordedTrack>> = trackingRepository.history
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun selectTab(tab: Int) {
        _uiState.update { it.copy(selectedTab = tab) }
    }
}

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onTrailClick: (String) -> Unit,
    onHelpClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    val userName by viewModel.userName.collectAsState()
    val savedTrails by viewModel.savedTrails.collectAsState()
    val recordedTracks by viewModel.recordedTracks.collectAsState()

    val totalKm = recordedTracks.sumOf { it.distanceKm }
    val totalElev = recordedTracks.sumOf { it.elevationGainMeters }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        // User Profile Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.AccountCircle,
                    contentDescription = null,
                    tint = MountainGreenPrimary,
                    modifier = Modifier.size(54.dp)
                )
                Spacer(modifier = Modifier.size(12.dp))
                Column {
                    Text(
                        text = userName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Паспорт горного туриста РК",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }
            OutlinedButton(
                onClick = onHelpClick,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFB3402F))
            ) {
                Text("SOS", fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Stats Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Пройдено", fontSize = 11.sp, color = TextMuted)
                    Text(String.format("%.1f км", totalKm), fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Набор высоты", fontSize = 11.sp, color = TextMuted)
                    Text("+$totalElev м", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Походов", fontSize = 11.sp, color = TextMuted)
                    Text("${recordedTracks.size}", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tabs
        TabRow(
            selectedTabIndex = state.selectedTab,
            containerColor = Color.Transparent,
            contentColor = MountainGreenPrimary
        ) {
            Tab(
                selected = state.selectedTab == 0,
                onClick = { viewModel.selectTab(0) },
                text = { Text("Оффлайн (${savedTrails.size})", fontSize = 12.sp, maxLines = 1) }
            )
            Tab(
                selected = state.selectedTab == 1,
                onClick = { viewModel.selectTab(1) },
                text = { Text("Треки (${recordedTracks.size})", fontSize = 12.sp, maxLines = 1) }
            )
            Tab(
                selected = state.selectedTab == 2,
                onClick = { viewModel.selectTab(2) },
                text = { Text("Лента (${CommunityStore.activity.size})", fontSize = 12.sp, maxLines = 1) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        when (state.selectedTab) {
            0 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(savedTrails, key = { it.id }) { trail ->
                    TrailCard(trail = trail, onClick = { onTrailClick(trail.id) })
                }
            }
            1 -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(recordedTracks, key = { it.id }) { track ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(track.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "${String.format("%.2f", track.distanceKm)} км • +${track.elevationGainMeters} м • ${track.durationSeconds / 60} мин",
                                fontSize = 12.sp,
                                color = TextMuted
                            )
                        }
                    }
                }
            }
            else -> LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                if (CommunityStore.activity.isEmpty()) {
                    item {
                        Text(
                            "Здесь появятся ваши просмотры, сохранения, отзывы и эко-сигналы.",
                            fontSize = 13.sp,
                            color = TextMuted
                        )
                    }
                } else {
                    items(CommunityStore.activity) { act ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text(act.emoji, fontSize = 18.sp)
                                Spacer(modifier = Modifier.size(10.dp))
                                Text(act.text, fontSize = 13.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}
