package com.qazaqtour.app.feature.favorites

import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.local.ListWithCount
import com.qazaqtour.app.core.data.repository.TrailRepository
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.domain.repository.ListsRepository
import com.qazaqtour.app.core.ui.components.TrailCard
import com.qazaqtour.app.core.ui.theme.TextMuted
import com.qazaqtour.app.feature.profile.TrailListsContent
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(
    private val listsRepository: ListsRepository,
    private val trailRepository: TrailRepository
) : ViewModel() {

    val lists: StateFlow<List<ListWithCount>> = listsRepository.lists()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedTrails: StateFlow<List<Trail>> = trailRepository.savedTrails
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun createList(name: String) {
        viewModelScope.launch {
            listsRepository.create(name)
        }
    }
}

@Composable
fun FavoritesScreen(
    viewModel: FavoritesViewModel,
    onTrailClick: (String) -> Unit,
    onNavigateToList: (String) -> Unit = {},
    startOfflineOnly: Boolean = false,
    onBackClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val lists by viewModel.lists.collectAsStateWithLifecycle()
    val savedTrails by viewModel.savedTrails.collectAsStateWithLifecycle()
    var viewingOfflineOnly by rememberSaveable(startOfflineOnly) { mutableStateOf(startOfflineOnly) }

    if (viewingOfflineOnly) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = {
                    if (startOfflineOnly) onBackClick() else viewingOfflineOnly = false
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.common_back)
                    )
                }
                Text(
                    text = stringResource(R.string.lists_offline_downloads),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.lists_offline_desc),
                fontSize = 13.sp,
                color = TextMuted,
                modifier = Modifier.padding(start = 48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (savedTrails.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.lists_empty),
                        fontSize = 14.sp,
                        color = TextMuted
                    )
                    Text(
                        text = stringResource(R.string.lists_empty_hint),
                        fontSize = 13.sp,
                        color = TextMuted
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = LocalBottomBarPadding.current + 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(savedTrails, key = { it.id }, contentType = { "savedTrails" }) { trail ->
                        TrailCard(trail = trail, onClick = { onTrailClick(trail.id) })
                    }
                }
            }
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
                .padding(bottom = LocalBottomBarPadding.current)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.common_back)
                    )
                }
                Text(
                    text = stringResource(R.string.nav_favorites),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            TrailListsContent(
                lists = lists,
                offlineCount = savedTrails.size,
                onNavigateToList = onNavigateToList,
                onNavigateToOfflineTrails = { viewingOfflineOnly = true },
                onCreateList = viewModel::createList
            )
        }
    }
}
