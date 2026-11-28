package com.qazaqtour.app.feature.achievements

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Height
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.util.AchievementEngine
import com.qazaqtour.app.core.domain.util.AchievementProgress
import com.qazaqtour.app.core.ui.theme.LevelBronze
import com.qazaqtour.app.core.ui.theme.LevelGold
import com.qazaqtour.app.core.ui.theme.LevelSilver
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AchievementsScreen(
    viewModel: AchievementsViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val achievements by viewModel.achievements.collectAsStateWithLifecycle()
    val unlockedCount = achievements.count { it.isUnlocked }
    val totalCount = achievements.size.coerceAtLeast(16)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.achievements_title),
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.common_back)
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp, top = 16.dp,
                bottom = innerPadding.calculateBottomPadding() + 16.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            // Header summary item spanning both columns
            item(key = "summary", contentType = "summary", span = { GridItemSpan(2) }) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.achievements_summary, unlockedCount, totalCount),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MountainGreenPrimary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        LinearProgressIndicator(
                            progress = { (unlockedCount.toFloat() / totalCount).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp),
                            color = MountainGreenPrimary,
                            trackColor = MountainGreenPrimary.copy(alpha = 0.15f)
                        )
                    }
                }
            }

            // Achievement Cards
            items(achievements, key = { it.id }, contentType = { "achievements" }) { item ->
                AchievementGridCard(item = item)
            }
        }
    }
}

@Composable
private fun AchievementGridCard(
    item: AchievementProgress,
    modifier: Modifier = Modifier
) {
    val isUnlocked = item.isUnlocked
    val icon = achievementIcon(item.id)
    val iconTint = achievementTint(item.id, isUnlocked)
    val dateFormat = remember { SimpleDateFormat("dd.MM.yy", Locale.getDefault()) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .alpha(if (isUnlocked) 1f else 0.65f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) {
                MaterialTheme.colorScheme.surface
            } else {
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isUnlocked) 2.dp else 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Icon in circle badge
            Surface(
                shape = CircleShape,
                color = iconTint.copy(alpha = if (isUnlocked) 0.15f else 0.1f),
                modifier = Modifier.size(52.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Title
            Text(
                text = stringResource(AchievementEngine.titleResFor(item.id)),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Description
            Text(
                text = stringResource(AchievementEngine.descResFor(item.id)),
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
                textAlign = TextAlign.Center,
                minLines = 2,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 16.sp,
                fontSize = 11.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Progress or Unlocked date
            if (isUnlocked) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MountainGreenPrimary.copy(alpha = 0.12f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = MountainGreenPrimary,
                            modifier = Modifier.size(14.dp)
                        )
                        if (item.unlockedAtMillis != null) {
                            val dateStr = dateFormat.format(Date(item.unlockedAtMillis))
                            Spacer(modifier = Modifier.size(4.dp))
                            Text(
                                text = dateStr,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MountainGreenPrimary
                            )
                        }
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val progressRatio = (item.current / item.target).toFloat().coerceIn(0f, 1f)
                    LinearProgressIndicator(
                        progress = { progressRatio },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp),
                        color = MountainGreenPrimary,
                        trackColor = Color.LightGray.copy(alpha = 0.4f)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${minOf(item.current.toInt(), item.target.toInt())} / ${item.target.toInt()}",
                        fontSize = 10.sp,
                        color = TextMuted,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

private fun achievementIcon(id: String): ImageVector = when (id) {
    "first_steps" -> Icons.AutoMirrored.Filled.DirectionsWalk
    "distance_50", "distance_200", "distance_1000" -> Icons.Default.Route
    "elevation_1000" -> Icons.Default.Terrain
    "elevation_8848" -> Icons.Default.Landscape
    "trails_5" -> Icons.Default.Flag
    "regions_3" -> Icons.Default.Explore
    "regions_all" -> Icons.Default.Public
    "hard_trail" -> Icons.Default.Whatshot
    "early_bird" -> Icons.Default.WbSunny
    "long_day" -> Icons.Default.Timer
    "high_altitude" -> Icons.Default.Height
    "eco_guardian" -> Icons.Default.Eco
    "reviewer" -> Icons.Default.RateReview
    "photographer" -> Icons.Default.PhotoCamera
    else -> Icons.Default.EmojiEvents
}

@Composable
private fun achievementTint(id: String, isUnlocked: Boolean): Color {
    if (!isUnlocked) return Color.Gray
    return when (id) {
        "distance_50", "elevation_1000" -> LevelBronze
        "distance_200", "trails_5", "regions_3" -> LevelSilver
        "distance_1000", "elevation_8848", "regions_all" -> LevelGold
        else -> MountainGreenPrimary
    }
}
