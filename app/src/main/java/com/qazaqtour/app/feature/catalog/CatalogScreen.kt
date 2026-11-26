package com.qazaqtour.app.feature.catalog

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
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
    var filtersExpanded by remember { mutableStateOf(false) }
    val hasActiveFilters = state.selectedRegion != null || state.selectedDifficulty != null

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
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Маршруты",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Compact Search Bar + Collapsible Filter Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Gray,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (state.searchQuery.isEmpty()) {
                                Text(
                                    text = "Поиск троп и локаций...",
                                    fontSize = 14.sp,
                                    color = Color.Gray,
                                    maxLines = 1
                                )
                            }
                            BasicTextField(
                                value = state.searchQuery,
                                onValueChange = viewModel::onSearchQueryChanged,
                                singleLine = true,
                                textStyle = TextStyle(
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                ),
                                cursorBrush = SolidColor(MountainGreenPrimary),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        if (state.searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { viewModel.onSearchQueryChanged("") },
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Очистить",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }

                Surface(
                    onClick = { filtersExpanded = !filtersExpanded },
                    modifier = Modifier.size(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = if (filtersExpanded || hasActiveFilters) MountainGreenPrimary else MaterialTheme.colorScheme.surface,
                    shadowElevation = 1.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            Icons.Default.Tune,
                            contentDescription = "Фильтры",
                            tint = if (filtersExpanded || hasActiveFilters) Color.White else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = filtersExpanded) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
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
                                label = { Text(reg.displayName, fontSize = 12.sp) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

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
                                label = { Text(diff.displayName, fontSize = 12.sp) }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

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
                                    modifier = Modifier.height(40.dp),
                                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 0.dp),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    if (state.isDiscoveringOsm) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            strokeWidth = 2.dp,
                                            color = MountainGreenPrimary
                                        )
                                    } else {
                                        Text("Найти еще тропы", fontSize = 13.sp, maxLines = 1)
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
