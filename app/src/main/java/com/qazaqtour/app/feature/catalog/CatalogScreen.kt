package com.qazaqtour.app.feature.catalog

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.components.ErrorView
import com.qazaqtour.app.core.ui.components.LoadingView
import com.qazaqtour.app.core.ui.components.TrailCard
import com.qazaqtour.app.core.ui.state.UiState
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CatalogUiState(
    val searchQuery: String = "",
    val selectedRegion: Region? = null,
    val selectedDifficulty: Difficulty? = null,
    val trailsState: UiState<List<Trail>> = UiState.Loading,
    val isDiscoveringOsm: Boolean = false,
    val discoveryMessage: String? = null
)

class CatalogViewModel(
    private val trailRepository: TrailRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _selectedRegion = MutableStateFlow<Region?>(null)
    private val _selectedDifficulty = MutableStateFlow<Difficulty?>(null)
    private val _isDiscoveringOsm = MutableStateFlow(false)
    private val _discoveryMessage = MutableStateFlow<String?>(null)
    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            trailRepository.seedDatabaseIfEmpty()
        }

        viewModelScope.launch {
            combine(
                trailRepository.allTrails,
                _searchQuery,
                _selectedRegion,
                _selectedDifficulty
            ) { trails, query, region, diff ->
                var filtered = trails
                if (query.isNotBlank()) {
                    filtered = filtered.filter {
                        it.name.contains(query, ignoreCase = true) ||
                            it.description.contains(query, ignoreCase = true)
                    }
                }
                if (region != null) {
                    filtered = filtered.filter { it.region == region }
                }
                if (diff != null) {
                    filtered = filtered.filter { it.difficulty == diff }
                }

                CatalogUiState(
                    searchQuery = query,
                    selectedRegion = region,
                    selectedDifficulty = diff,
                    trailsState = if (filtered.isEmpty()) UiState.Empty else UiState.Success(filtered),
                    isDiscoveringOsm = _isDiscoveringOsm.value,
                    discoveryMessage = _discoveryMessage.value
                )
            }.catch { e ->
                _uiState.update { it.copy(trailsState = UiState.Error(e.message ?: "Ошибка загрузки")) }
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onRegionSelected(region: Region?) {
        _selectedRegion.value = if (_selectedRegion.value == region) null else region
    }

    fun onDifficultySelected(diff: Difficulty?) {
        _selectedDifficulty.value = if (_selectedDifficulty.value == diff) null else diff
    }

    fun retry() {
        viewModelScope.launch {
            trailRepository.seedDatabaseIfEmpty()
        }
    }

    fun discoverMoreFromOsm() {
        val targetRegion = _selectedRegion.value ?: Region.ALMATY
        viewModelScope.launch {
            _isDiscoveringOsm.value = true
            _discoveryMessage.value = null
            _uiState.update { it.copy(isDiscoveringOsm = true, discoveryMessage = null) }
            val result = trailRepository.discoverTrailsFromOsm(targetRegion)
            val msg = result.fold(
                onSuccess = { count ->
                    if (count > 0) "Добавлено $count маршрутов (${targetRegion.displayName})"
                    else "Новых троп в регионе ${targetRegion.displayName} не найдено"
                },
                onFailure = { "Не удалось загрузить маршруты. Попробуйте позже." }
            )
            _isDiscoveringOsm.value = false
            _discoveryMessage.value = msg
            _uiState.update { it.copy(isDiscoveringOsm = false, discoveryMessage = msg) }
        }
    }
}

@Composable
fun CatalogScreen(
    viewModel: CatalogViewModel,
    onTrailClick: (String) -> Unit,
    onOpenAdvisor: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        floatingActionButton = {
            FloatingActionButton(
                onClick = onOpenAdvisor,
                containerColor = MountainGreenPrimary,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.height(42.dp)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("AI Гид", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Маршруты Казахстана 🏔️",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = viewModel::onSearchQueryChanged,
                placeholder = { Text("Поиск тропы, озера, каньона...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Regions Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Region.entries.forEach { reg ->
                    FilterChip(
                        selected = state.selectedRegion == reg,
                        onClick = { viewModel.onRegionSelected(reg) },
                        label = { Text(reg.displayName) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Difficulty Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Difficulty.entries.forEach { diff ->
                    FilterChip(
                        selected = state.selectedDifficulty == diff,
                        onClick = { viewModel.onDifficultySelected(diff) },
                        label = { Text(diff.displayName) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (val result = state.trailsState) {
                is UiState.Loading -> LoadingView()
                is UiState.Empty -> {
                    Text(
                        text = "Маршруты по заданным фильтрам не найдены.",
                        fontSize = 14.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 32.dp)
                    )
                }
                is UiState.Error -> {
                    ErrorView(message = result.message, onRetry = viewModel::retry)
                }
                is UiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(bottom = 80.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(result.data, key = { it.id }) { trail ->
                            TrailCard(
                                trail = trail,
                                onClick = { onTrailClick(trail.id) }
                            )
                        }
                        item {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (state.discoveryMessage != null) {
                                    Text(
                                        text = state.discoveryMessage.orEmpty(),
                                        fontSize = 12.sp,
                                        color = MountainGreenPrimary
                                    )
                                }
                                OutlinedButton(
                                    onClick = viewModel::discoverMoreFromOsm,
                                    enabled = !state.isDiscoveringOsm,
                                    modifier = Modifier.height(38.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    if (state.isDiscoveringOsm) {
                                        CircularProgressIndicator(modifier = Modifier.height(16.dp))
                                    } else {
                                        Text("Найти еще тропы", fontSize = 13.sp)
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
