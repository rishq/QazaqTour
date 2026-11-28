package com.qazaqtour.app.feature.profile

import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.WindowInsets
import com.qazaqtour.app.core.ui.components.LocalBottomBarPadding
import androidx.compose.foundation.layout.heightIn
import com.qazaqtour.app.core.ui.theme.StarAmber
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.automirrored.filled.DirectionsBike
import androidx.compose.material.icons.automirrored.filled.DirectionsRun
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Hiking
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ripple
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.qazaqtour.app.R
import com.qazaqtour.app.core.data.local.ActivitySummary
import com.qazaqtour.app.core.domain.model.CompletionWithTrail
import com.qazaqtour.app.core.domain.model.ReviewWithTrail
import com.qazaqtour.app.core.domain.model.StatsPeriod
import com.qazaqtour.app.core.domain.model.UserPhoto
import com.qazaqtour.app.core.domain.util.FormattedDuration
import com.qazaqtour.app.core.domain.util.FormattedValue
import com.qazaqtour.app.core.domain.util.UnitFormatter
import com.qazaqtour.app.core.domain.util.UnitType
import com.qazaqtour.app.core.ui.model.labelRes
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalFoundationApi::class, ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onNavigateToEditProfile: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToAchievements: () -> Unit,
    onNavigateToActivityDetail: (Long) -> Unit,
    onNavigateToTrailDetail: (String) -> Unit,
    onNavigateToListDetail: (String) -> Unit,
    onNavigateToTracker: () -> Unit,
    onNavigateToSaved: () -> Unit,
    onNavigateToOfflineTrails: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val profile by viewModel.profile.collectAsStateWithLifecycle()
    val unitSystem by viewModel.unitSystem.collectAsStateWithLifecycle()
    val stats by viewModel.stats.collectAsStateWithLifecycle()
    val activities by viewModel.activities.collectAsStateWithLifecycle()
    val lists by viewModel.lists.collectAsStateWithLifecycle()
    val offlineCount by viewModel.offlineTrailsCount.collectAsStateWithLifecycle()
    val completions by viewModel.completions.collectAsStateWithLifecycle()
    val reviews by viewModel.reviews.collectAsStateWithLifecycle()
    val photos by viewModel.photos.collectAsStateWithLifecycle()
    val achievements by viewModel.achievements.collectAsStateWithLifecycle()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var selectedTab by rememberSaveable { mutableIntStateOf(uiState.selectedTab) }
    var isBioExpanded by rememberSaveable { mutableStateOf(false) }

    val unitFormatter = remember(unitSystem) { UnitFormatter(unitSystem, Locale.getDefault()) }

    val unlockedCount = remember(achievements) { achievements.count { it.isUnlocked } }
    val defaultName = stringResource(R.string.profile_default_name)
    val isProfileIncomplete = remember(profile, defaultName) {
        profile.displayName.isBlank() || profile.displayName == defaultName || profile.avatarFile == null || profile.bio.isBlank()
    }
    val chunkedPhotos = remember(photos) { photos.chunked(3) }

    val statusBarHeight = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = statusBarHeight,
                bottom = LocalBottomBarPadding.current + 12.dp
            )
        ) {
            // 1. Header (SOS, Settings, Avatar, Name, Location, Bio, Edit Button)
            item(key = "header", contentType = "header") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Top action bar: SOS and Settings
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = onNavigateToHelp,
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            ),
                            border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(
                                brush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.error.copy(alpha = 0.5f))
                            )
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = stringResource(R.string.profile_sos_btn), fontWeight = FontWeight.Bold)
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            IconButton(onClick = onNavigateToSaved) {
                                Icon(
                                    imageVector = Icons.Default.Bookmark,
                                    contentDescription = stringResource(R.string.nav_favorites)
                                )
                            }

                            IconButton(onClick = onNavigateToSettings) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = stringResource(R.string.settings_title)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Avatar 88dp with edit pencil badge (unclipped, positioned at bottom-end like modern social apps)
                    Box(
                        modifier = Modifier
                            .size(94.dp)
                            // No clip here: it would cut the badge in the corner.
                            .clickable(
                                interactionSource = null,
                                indication = ripple(bounded = false, radius = 47.dp)
                            ) { onNavigateToEditProfile() },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .size(88.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            val avatarFile = remember(profile.avatarFile) {
                                profile.avatarFile?.let { File(File(context.filesDir, "avatars"), it) }?.takeIf { it.exists() }
                            }
                            if (avatarFile != null) {
                                AsyncImage(
                                    model = avatarFile,
                                    contentDescription = profile.displayName,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            } else {
                                val initial = profile.displayName.trim().firstOrNull()?.uppercase() ?: "T"
                                Text(
                                    text = initial,
                                    fontSize = 34.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }

                        // Pencil edit badge (drawn on top of avatar border, not clipped)
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            shadowElevation = 3.dp,
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.surface),
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .size(28.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = stringResource(R.string.profile_edit_btn),
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // User name
                    val displayNameText = if (profile.displayName.isNotBlank()) {
                        profile.displayName
                    } else {
                        stringResource(R.string.profile_default_name)
                    }
                    Text(
                        text = displayNameText,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // City and Member since
                    val calendar = remember(profile.createdAtMillis) {
                        Calendar.getInstance().apply { timeInMillis = profile.createdAtMillis }
                    }
                    val monthRes = when (calendar.get(Calendar.MONTH)) {
                        Calendar.JANUARY -> R.string.month_genitive_1
                        Calendar.FEBRUARY -> R.string.month_genitive_2
                        Calendar.MARCH -> R.string.month_genitive_3
                        Calendar.APRIL -> R.string.month_genitive_4
                        Calendar.MAY -> R.string.month_genitive_5
                        Calendar.JUNE -> R.string.month_genitive_6
                        Calendar.JULY -> R.string.month_genitive_7
                        Calendar.AUGUST -> R.string.month_genitive_8
                        Calendar.SEPTEMBER -> R.string.month_genitive_9
                        Calendar.OCTOBER -> R.string.month_genitive_10
                        Calendar.NOVEMBER -> R.string.month_genitive_11
                        else -> R.string.month_genitive_12
                    }
                    val monthName = stringResource(monthRes)
                    val year = calendar.get(Calendar.YEAR)
                    val memberSinceText = stringResource(R.string.profile_member_since, "$monthName $year")
                    val locationAndJoinedText = if (profile.city.isNotBlank()) {
                        "📍 ${profile.city} · $memberSinceText"
                    } else {
                        memberSinceText
                    }
                    Text(
                        text = locationAndJoinedText,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    // Bio
                    if (profile.bio.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = profile.bio,
                            fontSize = 14.sp,
                            maxLines = if (isBioExpanded) Int.MAX_VALUE else 3,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.clickable { isBioExpanded = !isBioExpanded }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Edit profile button
                    OutlinedButton(
                        onClick = onNavigateToEditProfile,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.profile_edit_btn),
                            maxLines = 1,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // 2. Complete Profile Card (if incomplete and not dismissed)
            if (isProfileIncomplete && !uiState.isFillCardDismissed) {
                item(key = "fill_profile_card", contentType = "fill_profile_card") {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                        ),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(R.string.profile_complete_card_title),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = stringResource(R.string.profile_complete_card_desc),
                                    fontSize = 12.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = onNavigateToEditProfile,
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                    modifier = Modifier.heightIn(min = 32.dp)
                                ) {
                                    Text(text = stringResource(R.string.profile_edit_btn), fontSize = 12.sp)
                                }
                            }

                            IconButton(
                                onClick = { viewModel.dismissFillCard() },
                                modifier = Modifier.align(Alignment.Top)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = stringResource(R.string.common_cancel),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // 3. Period selector chips
            item(key = "period_selector", contentType = "period_selector") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = uiState.selectedPeriod == StatsPeriod.ALL_TIME,
                        onClick = { viewModel.selectPeriod(StatsPeriod.ALL_TIME) },
                        label = { Text(text = stringResource(R.string.profile_stats_all_time)) }
                    )
                    FilterChip(
                        selected = uiState.selectedPeriod == StatsPeriod.THIS_YEAR,
                        onClick = { viewModel.selectPeriod(StatsPeriod.THIS_YEAR) },
                        label = { Text(text = stringResource(R.string.profile_stats_this_year)) }
                    )
                    FilterChip(
                        selected = uiState.selectedPeriod == StatsPeriod.THIS_MONTH,
                        onClick = { viewModel.selectPeriod(StatsPeriod.THIS_MONTH) },
                        label = { Text(text = stringResource(R.string.profile_stats_this_month)) }
                    )
                }
            }

            // 4. Stats Grid 2x3
            item(key = "stats_grid", contentType = "stats_grid") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val distFormatted = unitFormatter.formatDistance(stats.totalDistanceKm)
                    val elevFormatted = unitFormatter.formatElevationGain(stats.totalElevationGainMeters)
                    val durationFormatted = unitFormatter.formatDuration(stats.totalMovingTimeSeconds)
                    val longestFormatted = unitFormatter.formatDistance(stats.longestActivityKm)
                    val maxAltFormatted = stats.maxAltitudeMeters?.let { unitFormatter.formatElevation(it) }

                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatCard(
                            label = stringResource(R.string.profile_stat_distance),
                            value = distFormatted.toDisplayString(),
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        )
                        StatCard(
                            label = stringResource(R.string.profile_stat_elevation),
                            value = elevFormatted.toDisplayString(),
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            label = stringResource(R.string.profile_stat_time),
                            value = durationFormatted.toDisplayString(),
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StatCard(
                            label = stringResource(R.string.profile_stat_activities),
                            value = "${stats.activitiesCount}",
                            modifier = Modifier.weight(1f).fillMaxHeight()
                        )
                        StatCard(
                            label = stringResource(R.string.profile_stat_longest),
                            value = longestFormatted.toDisplayString(),
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            label = stringResource(R.string.profile_stat_max_altitude),
                            value = maxAltFormatted?.toDisplayString() ?: "—",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // 5. Achievements preview row
            item(key = "achievements_preview", contentType = "achievements_preview") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, bottom = 8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.profile_achievements_summary, unlockedCount, 16),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        TextButton(onClick = onNavigateToAchievements) {
                            Text(text = stringResource(R.string.profile_achievements_all))
                        }
                    }

                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val previewItems = achievements.take(6)
                        items(previewItems, key = { it.id }, contentType = { "previewItems" }) { item ->
                            Card(
                                onClick = onNavigateToAchievements,
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (item.isUnlocked) {
                                        MountainGreenPrimary.copy(alpha = 0.12f)
                                    } else {
                                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                                    }
                                ),
                                modifier = Modifier.width(130.dp)
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = null,
                                        tint = if (item.isUnlocked) MountainGreenPrimary else MaterialTheme.colorScheme.outline,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = stringResource(com.qazaqtour.app.core.domain.util.AchievementEngine.titleResFor(item.id)),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    val targetInt = item.target.toInt()
                                    val currentInt = item.current.toInt().coerceAtMost(targetInt)
                                    Text(
                                        text = "$currentInt/$targetInt",
                                        fontSize = 11.sp,
                                        color = TextMuted
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 6. Sticky Header: Tabs
            stickyHeader(key = "profile_tabs", contentType = "profile_tabs") {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 2.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    ScrollableTabRow(
                        selectedTabIndex = selectedTab,
                        edgePadding = 16.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Tab(
                            selected = selectedTab == 0,
                            onClick = {
                                selectedTab = 0
                                viewModel.selectTab(0)
                            },
                            text = { Text(text = stringResource(R.string.profile_tab_activities, activities.size)) }
                        )
                        Tab(
                            selected = selectedTab == 1,
                            onClick = {
                                selectedTab = 1
                                viewModel.selectTab(1)
                            },
                            text = { Text(text = stringResource(R.string.profile_tab_lists, lists.size)) }
                        )
                        Tab(
                            selected = selectedTab == 2,
                            onClick = {
                                selectedTab = 2
                                viewModel.selectTab(2)
                            },
                            text = { Text(text = stringResource(R.string.profile_tab_completed, completions.size)) }
                        )
                        Tab(
                            selected = selectedTab == 3,
                            onClick = {
                                selectedTab = 3
                                viewModel.selectTab(3)
                            },
                            text = { Text(text = stringResource(R.string.profile_tab_reviews, reviews.size)) }
                        )
                        Tab(
                            selected = selectedTab == 4,
                            onClick = {
                                selectedTab = 4
                                viewModel.selectTab(4)
                            },
                            text = { Text(text = stringResource(R.string.profile_tab_photos, photos.size)) }
                        )
                    }
                }
            }

            // 7. Tab Contents
            when (selectedTab) {
                // Tab 0: Activities
                0 -> {
                    item(key = "activities_filters", contentType = "activities_filters") {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            // Filter row
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                FilterChip(
                                    selected = uiState.activityTypeFilter == null,
                                    onClick = { viewModel.setActivityFilter(null) },
                                    label = { Text(text = stringResource(R.string.activity_filter_all)) }
                                )
                                FilterChip(
                                    selected = uiState.activityTypeFilter == "HIKE",
                                    onClick = { viewModel.setActivityFilter("HIKE") },
                                    label = { Text(text = stringResource(R.string.activity_type_hike)) }
                                )
                                FilterChip(
                                    selected = uiState.activityTypeFilter == "WALK",
                                    onClick = { viewModel.setActivityFilter("WALK") },
                                    label = { Text(text = stringResource(R.string.activity_type_walk)) }
                                )
                                FilterChip(
                                    selected = uiState.activityTypeFilter == "RUN",
                                    onClick = { viewModel.setActivityFilter("RUN") },
                                    label = { Text(text = stringResource(R.string.activity_type_run)) }
                                )
                                FilterChip(
                                    selected = uiState.activityTypeFilter == "BIKE",
                                    onClick = { viewModel.setActivityFilter("BIKE") },
                                    label = { Text(text = stringResource(R.string.activity_type_bike)) }
                                )
                            }
                        }
                    }

                    if (activities.isEmpty()) {
                        item(key = "activities_empty", contentType = "activities_empty") {
                            EmptyTabState(
                                icon = "🥾",
                                message = stringResource(R.string.profile_activities_empty),
                                actionLabel = stringResource(R.string.profile_activities_go_tracker),
                                onAction = onNavigateToTracker
                            )
                        }
                    } else {
                        items(activities, key = { it.id }, contentType = { "activities" }) { summary ->
                            ActivitySummaryCard(
                                summary = summary,
                                unitFormatter = unitFormatter,
                                onClick = { onNavigateToActivityDetail(summary.id) },
                                onDelete = {
                                    viewModel.deleteActivity(summary.id)
                                    scope.launch {
                                        val result = snackbarHostState.showSnackbar(
                                            message = context.getString(R.string.activity_deleted_snackbar),
                                            actionLabel = context.getString(R.string.common_undo),
                                            duration = SnackbarDuration.Short
                                        )
                                        if (result == SnackbarResult.ActionPerformed) {
                                            viewModel.restoreActivity(summary.id)
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Tab 1: Lists
                1 -> {
                    item(key = "tab_lists_content", contentType = "tab_lists_content") {
                        Box(modifier = Modifier.padding(16.dp)) {
                            TrailListsContent(
                                lists = lists,
                                offlineCount = offlineCount,
                                onNavigateToList = onNavigateToListDetail,
                                onNavigateToOfflineTrails = onNavigateToOfflineTrails,
                                onCreateList = viewModel::createList
                            )
                        }
                    }
                }

                // Tab 2: Completed
                2 -> {
                    if (completions.isEmpty()) {
                        item(key = "completed_empty", contentType = "completed_empty") {
                            EmptyTabState(
                                icon = "🏔️",
                                message = stringResource(R.string.profile_completed_empty)
                            )
                        }
                    } else {
                        items(completions, key = { it.completion.id }, contentType = { "completion" }) { item ->
                            val trail = item.trail
                            val dateFormat = remember { SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()) }
                            val dateString = dateFormat.format(Date(item.completion.completedAtMillis))

                            Card(
                                onClick = {
                                    if (trail != null) onNavigateToTrailDetail(trail.id)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 6.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = trail?.name ?: stringResource(R.string.trail_unavailable),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = stringResource(R.string.trail_completed_date, dateString),
                                            fontSize = 12.sp,
                                            color = TextMuted
                                        )
                                    }

                                    IconButton(onClick = { viewModel.unmarkCompletion(item.completion.id) }) {
                                        Icon(
                                            imageVector = Icons.Default.Delete,
                                            contentDescription = stringResource(R.string.trail_remove_completion),
                                            tint = MaterialTheme.colorScheme.error,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Tab 3: Reviews
                3 -> {
                    if (reviews.isEmpty()) {
                        item(key = "reviews_empty", contentType = "reviews_empty") {
                            EmptyTabState(
                                icon = "✍️",
                                message = stringResource(R.string.profile_reviews_empty)
                            )
                        }
                    } else {
                        items(reviews, key = { it.review.id }, contentType = { "review" }) { item ->
                            val review = item.review
                            val trail = item.trail
                            val dateFormat = remember { SimpleDateFormat("dd.MM.yyyy", Locale.getDefault()) }

                            Card(
                                onClick = {
                                    if (trail != null) onNavigateToTrailDetail(trail.id)
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 6.dp),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = trail?.name ?: stringResource(R.string.trail_unavailable),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            modifier = Modifier.weight(1f)
                                        )
                                        IconButton(
                                            onClick = {
                                                viewModel.deleteReview(review.id)
                                                scope.launch {
                                                    val res = snackbarHostState.showSnackbar(
                                                        message = context.getString(R.string.review_deleted_snackbar),
                                                        actionLabel = context.getString(R.string.common_undo),
                                                        duration = SnackbarDuration.Short
                                                    )
                                                    if (res == SnackbarResult.ActionPerformed) {
                                                        viewModel.restoreReview(review.id)
                                                    }
                                                }
                                            }
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = stringResource(R.string.review_delete),
                                                tint = MaterialTheme.colorScheme.error,
                                                modifier = Modifier.size(18.dp)
                                            )
                                        }
                                    }

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        repeat(5) { starIndex ->
                                            Icon(
                                                imageVector = Icons.Default.Star,
                                                contentDescription = null,
                                                tint = if (starIndex < review.rating) StarAmber else MaterialTheme.colorScheme.outlineVariant,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = dateFormat.format(Date(review.createdAtMillis)),
                                            fontSize = 12.sp,
                                            color = TextMuted
                                        )
                                    }

                                    if (review.text.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = review.text,
                                            fontSize = 13.sp,
                                            maxLines = 3,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Tab 4: Photos (Chunked by 3 for non-nested grid)
                4 -> {
                    if (photos.isEmpty()) {
                        item(key = "photos_empty", contentType = "photos_empty") {
                            EmptyTabState(
                                icon = "📷",
                                message = stringResource(R.string.profile_photos_empty)
                            )
                        }
                    } else {
                        items(chunkedPhotos, key = { row -> row.first().id }, contentType = { "photo_row" }) { rowPhotos ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowPhotos.forEach { photo ->
                                    val photoFile = File(File(context.filesDir, "photos"), photo.fileName)
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .aspectRatio(1f)
                                            .clip(RoundedCornerShape(8.dp))
                                            .clickable { viewModel.selectPhotoForViewer(photo) }
                                    ) {
                                        AsyncImage(
                                            model = photoFile,
                                            contentDescription = photo.caption,
                                            modifier = Modifier.fillMaxSize(),
                                            contentScale = ContentScale.Crop
                                        )
                                    }
                                }
                                // Fill remaining spaces if last row has < 3
                                repeat(3 - rowPhotos.size) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }

        // Keeps status bar icons readable over scrolled content.
        val protection = MaterialTheme.colorScheme.background
        Box(
            Modifier
                .fillMaxWidth()
                .height(statusBarHeight * 1.2f)
                .background(
                    Brush.verticalGradient(listOf(protection, protection.copy(alpha = 0.8f), Color.Transparent))
                )
        )

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = LocalBottomBarPadding.current)
        )
    }

    // Photo viewer dialog
    uiState.selectedPhotoForViewer?.let { photo ->
        val photoFile = File(File(context.filesDir, "photos"), photo.fileName)
        Dialog(
            onDismissRequest = { viewModel.selectPhotoForViewer(null) },
            properties = DialogProperties(usePlatformDefaultWidth = false, decorFitsSystemWindows = false)
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Color.Black
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncImage(
                        model = photoFile,
                        contentDescription = photo.caption,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )

                    // Close and Delete actions
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .safeDrawingPadding()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { viewModel.selectPhotoForViewer(null) }) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = null, tint = Color.White)
                        }

                        IconButton(
                            onClick = {
                                viewModel.deletePhoto(photo.id)
                                viewModel.selectPhotoForViewer(null)
                                scope.launch {
                                    val res = snackbarHostState.showSnackbar(
                                        message = context.getString(R.string.photo_deleted_snackbar),
                                        actionLabel = context.getString(R.string.common_undo),
                                        duration = SnackbarDuration.Short
                                    )
                                    if (res == SnackbarResult.ActionPerformed) {
                                        viewModel.restorePhoto(photo.id)
                                    }
                                }
                            }
                        ) {
                            Icon(imageVector = Icons.Default.Delete, contentDescription = null, tint = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    ElevatedCard(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                maxLines = 2,
                textAlign = TextAlign.Center,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ActivitySummaryCard(
    summary: ActivitySummary,
    unitFormatter: UnitFormatter,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val typeIcon: ImageVector = when (summary.activityType) {
        "WALK" -> Icons.AutoMirrored.Filled.DirectionsWalk
        "RUN" -> Icons.AutoMirrored.Filled.DirectionsRun
        "BIKE" -> Icons.AutoMirrored.Filled.DirectionsBike
        else -> Icons.Default.Hiking
    }

    val distFormatted = unitFormatter.formatDistance(summary.distanceKm)
    val elevFormatted = unitFormatter.formatElevationGain(summary.elevationGainMeters)
    val durationFormatted = unitFormatter.formatDuration(summary.movingTimeSeconds ?: summary.durationSeconds)

    val distStr = distFormatted.toDisplayString()
    val elevStr = elevFormatted.toDisplayString()
    val durStr = durationFormatted.toDisplayString()

    val dateFormat = remember { SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()) }
    val startDateStr = dateFormat.format(Date(summary.startedAtMillis))

    Card(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = MountainGreenPrimary.copy(alpha = 0.15f),
                modifier = Modifier.size(42.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = typeIcon,
                        contentDescription = null,
                        tint = MountainGreenPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = summary.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$startDateStr • $distStr • $elevStr • $durStr",
                    fontSize = 12.sp,
                    color = TextMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = stringResource(R.string.activity_delete),
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.7f),
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun EmptyTabState(
    icon: String,
    message: String,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 40.dp, bottom = 20.dp, start = 20.dp, end = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = icon, fontSize = 42.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            fontSize = 14.sp,
            color = TextMuted,
            fontWeight = FontWeight.Medium
        )
        if (actionLabel != null && onAction != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Button(onClick = onAction) {
                Text(text = actionLabel)
            }
        }
    }
}

@Composable
fun FormattedValue.toDisplayString(): String {
    val unitRes = when (unitType) {
        UnitType.KM -> R.string.unit_km
        UnitType.M -> R.string.unit_m
        UnitType.MI -> R.string.unit_mi
        UnitType.FT -> R.string.unit_ft
        UnitType.KMH -> R.string.unit_kmh
        UnitType.MPH -> R.string.unit_mph
        UnitType.MIN_PER_KM -> R.string.unit_min_per_km
        UnitType.MIN_PER_MI -> R.string.unit_min_per_mi
        else -> R.string.unit_km
    }
    return "$formattedNumber ${stringResource(unitRes)}"
}

@Composable
fun FormattedDuration.toDisplayString(): String {
    return when (unitType) {
        UnitType.H_MIN -> stringResource(R.string.unit_format_duration_h_min, hours ?: 0, minutes)
        UnitType.MIN -> stringResource(R.string.unit_format_duration_min, minutes)
        UnitType.SEC -> stringResource(R.string.unit_format_duration_sec, seconds ?: 0)
        else -> stringResource(R.string.unit_format_duration_min, minutes)
    }
}
