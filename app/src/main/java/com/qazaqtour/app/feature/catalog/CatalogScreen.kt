package com.qazaqtour.app.feature.catalog

import androidx.compose.foundation.layout.statusBarsPadding
import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.lifecycle.SavedStateHandle
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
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
import androidx.lifecycle.compose.collectAsStateWithLifecycle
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
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.ui.model.labelRes

sealed interface DiscoveryEvent {
    data class Added(val count: Int, val region: Region) : DiscoveryEvent
    data class NotFound(val region: Region) : DiscoveryEvent
    data object Error : DiscoveryEvent
}

data class CatalogUiState(
    val searchQuery: String = "",
    val selectedRegion: Region? = null,
    val selectedDifficulty: Difficulty? = null,
    val trailsState: UiState<List<Trail>> = UiState.Loading,
    val isDiscoveringOsm: Boolean = false,
    val discoveryEvent: DiscoveryEvent? = null,
    val ratingStats: Map<String, com.qazaqtour.app.core.data.local.TrailRatingStats> = emptyMap()
)

class CatalogViewModel(
    private val trailRepository: TrailRepository,
    private val listsRepository: ListsRepository,
    /** Localized region name, so searching "Алматы"/"Almaty" matches the region. */
    private val regionLabel: (Region) -> String = { it.name },
    private val saved: SavedStateHandle = SavedStateHandle()
) : ViewModel() {

    private val _searchQuery = saved.getStateFlow("query", "")
    private val _selectedRegion = saved.getStateFlow<Region?>("region", null)
    private val _selectedDifficulty = saved.getStateFlow<Difficulty?>("difficulty", null)
    private val _isDiscoveringOsm = MutableStateFlow(false)
    private val _discoveryEvent = MutableStateFlow<DiscoveryEvent?>(null)
    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()
    private var observeJob: Job? = null

    /** What the text field shows. Filtering is debounced, typing must not be. */
    val searchQuery: StateFlow<String> = _searchQuery

    val favoriteIds: StateFlow<Set<String>> = listsRepository.listTrailIds("local:favorites")
        .map { it.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    fun toggleFavorite(trailId: String) {
        viewModelScope.launch { listsRepository.toggleFavorite(trailId) }
    }

    init {
        viewModelScope.launch {
            runCatching { trailRepository.seedDatabaseIfEmpty() }
        }
        observe()
    }

    // `catch` completes the flow, so retry must re-subscribe rather than poke a trigger.
    private fun observe() {
        observeJob?.cancel()
        observeJob = viewModelScope.launch {
            combine(
                trailRepository.allTrails,
                trailRepository.allTrailRatingStats,
                _searchQuery.debounce { if (it.isEmpty()) 0L else 200L },
                _selectedRegion,
                _selectedDifficulty,
                _isDiscoveringOsm,
                _discoveryEvent
            ) { args: Array<Any?> ->
                @Suppress("UNCHECKED_CAST")
                val trails = args[0] as List<Trail>
                @Suppress("UNCHECKED_CAST")
                val ratings = args[1] as Map<String, com.qazaqtour.app.core.data.local.TrailRatingStats>
                val query = args[2] as String
                val region = args[3] as Region?
                val diff = args[4] as Difficulty?
                val isDiscovering = args[5] as Boolean
                val event = args[6] as DiscoveryEvent?

                var filtered = trails
                val normalizedQuery = query.trim().lowercase().replace('ё', 'е')
                if (normalizedQuery.isNotBlank()) {
                    filtered = filtered.filter { trail ->
                        val nameMatch = trail.name.lowercase().replace('ё', 'е').contains(normalizedQuery)
                        val descMatch = trail.description.lowercase().replace('ё', 'е').contains(normalizedQuery)
                        val regionMatch = trail.region.name.lowercase().contains(normalizedQuery) ||
                            regionLabel(trail.region).lowercase().replace('ё', 'е').contains(normalizedQuery)
                        nameMatch || descMatch || regionMatch
                    }
                }
                if (region != null) {
                    filtered = filtered.filter { it.region == region }
                }
                if (diff != null) {
                    filtered = filtered.filter { it.difficulty == diff }
                }

                fun priority(id: String): Int = when {
                    id.startsWith("osm-") -> 1
                    id.startsWith("user-") -> 2
                    else -> 0
                }
                filtered = filtered.sortedWith(
                    compareBy<Trail> { priority(it.id) }.thenBy { it.name }
                )

                CatalogUiState(
                    searchQuery = query,
                    selectedRegion = region,
                    selectedDifficulty = diff,
                    trailsState = if (filtered.isEmpty()) UiState.Empty else UiState.Success(filtered),
                    isDiscoveringOsm = isDiscovering,
                    discoveryEvent = event,
                    ratingStats = ratings
                )
            }.catch { e ->
                _uiState.update { it.copy(trailsState = UiState.Error(e.message ?: "Unknown error")) }
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        saved["query"] = query
    }

    fun onRegionSelected(region: Region?) {
        saved["region"] = if (_selectedRegion.value == region) null else region
    }

    fun onDifficultySelected(diff: Difficulty?) {
        saved["difficulty"] = if (_selectedDifficulty.value == diff) null else diff
    }

    fun retry() {
        _uiState.update { it.copy(trailsState = UiState.Loading) }
        viewModelScope.launch {
            runCatching { trailRepository.seedDatabaseIfEmpty() }
            observe()
        }
    }

    fun discoverMoreFromOsm() {
        if (_isDiscoveringOsm.value) return
        val targetRegion = _selectedRegion.value ?: Region.ALMATY
        viewModelScope.launch {
            _isDiscoveringOsm.value = true
            _discoveryEvent.value = null
            _uiState.update { it.copy(isDiscoveringOsm = true, discoveryEvent = null) }
            val result = trailRepository.discoverTrailsFromOsm(targetRegion)
            val event = result.fold(
                onSuccess = { count ->
                    if (count > 0) DiscoveryEvent.Added(count, targetRegion)
                    else DiscoveryEvent.NotFound(targetRegion)
                },
                onFailure = { DiscoveryEvent.Error }
            )
            _isDiscoveringOsm.value = false
            _discoveryEvent.value = event
            _uiState.update { it.copy(isDiscoveringOsm = false, discoveryEvent = event) }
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
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val favoriteIds by viewModel.favoriteIds.collectAsStateWithLifecycle()
    val haptics = LocalHapticFeedback.current
    val focusManager = LocalFocusManager.current
    val tick = { haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 16.dp)
    ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.catalog_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                FilledTonalButton(
                    onClick = onOpenAdvisor,
                    modifier = Modifier.heightIn(min = 48.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(stringResource(R.string.catalog_ai_guide), maxLines = 1)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).padding(start = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = TextMuted, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                        if (query.isEmpty()) {
                            Text(
                                text = stringResource(R.string.catalog_search_hint),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        BasicTextField(
                            value = query,
                            onValueChange = viewModel::onSearchQueryChanged,
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
                            cursorBrush = SolidColor(MountainGreenPrimary),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { viewModel.onSearchQueryChanged("") }, modifier = Modifier.size(48.dp)) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = stringResource(R.string.catalog_clear_search),
                                tint = TextMuted,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Difficulty.entries.forEach { diff ->
                    FilterChip(
                        selected = state.selectedDifficulty == diff,
                        onClick = { tick(); viewModel.onDifficultySelected(diff) },
                        label = { Text(stringResource(diff.labelRes)) }
                    )
                }
                VerticalDivider(modifier = Modifier.height(24.dp))
                Region.entries.forEach { reg ->
                    FilterChip(
                        selected = state.selectedRegion == reg,
                        onClick = { tick(); viewModel.onRegionSelected(reg) },
                        label = { Text(stringResource(reg.labelRes)) }
                    )
                }
            }

            when (val result = state.trailsState) {
                is UiState.Loading -> LoadingView()
                is UiState.Empty -> {
                    Text(
                        text = stringResource(R.string.catalog_empty_desc),
                        fontSize = 14.sp,
                        color = TextMuted,
                        modifier = Modifier.padding(top = 32.dp)
                    )
                }
                is UiState.Error -> {
                    ErrorView(message = stringResource(R.string.common_error), onRetry = viewModel::retry)
                }
                is UiState.Success -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(top = 4.dp, bottom = LocalBottomBarPadding.current + 12.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        item(key = "header_found_count", contentType = "header_found_count") {
                            Text(
                                text = stringResource(R.string.catalog_found_count, result.data.size),
                                style = MaterialTheme.typography.labelLarge,
                                color = TextMuted
                            )
                        }

                        items(result.data, key = { it.id }) { trail ->
                            val stats = state.ratingStats[trail.id]
                            TrailCard(
                                trail = trail,
                                onClick = { onTrailClick(trail.id) },
                                avgRating = stats?.avgRating ?: 0.0,
                                reviewCount = stats?.reviewCount ?: 0,
                                isFavorite = trail.id in favoriteIds,
                                onToggleFavorite = { viewModel.toggleFavorite(trail.id) }
                            )
                        }
                        item(key = "osm_discovery", contentType = "osm_discovery") {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val discoveryText = when (val ev = state.discoveryEvent) {
                                    is DiscoveryEvent.Added -> stringResource(R.string.catalog_osm_added, ev.count, stringResource(ev.region.labelRes))
                                    is DiscoveryEvent.NotFound -> stringResource(R.string.catalog_osm_not_found, stringResource(ev.region.labelRes))
                                    is DiscoveryEvent.Error -> stringResource(R.string.catalog_osm_error)
                                    null -> null
                                }
                                if (discoveryText != null) {
                                    Text(
                                        text = discoveryText,
                                        fontSize = 12.sp,
                                        color = MountainGreenPrimary
                                    )
                                }
                                OutlinedButton(
                                    onClick = viewModel::discoverMoreFromOsm,
                                    enabled = !state.isDiscoveringOsm,
                                    modifier = Modifier.heightIn(min = 48.dp),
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
                                        Text(stringResource(R.string.catalog_discover_more), fontSize = 13.sp, maxLines = 1)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
}
