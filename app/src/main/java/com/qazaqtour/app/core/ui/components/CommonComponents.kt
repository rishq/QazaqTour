package com.qazaqtour.app.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CellWifi
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.SignalCellularOff
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Wc
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Trail
import com.qazaqtour.app.core.ui.model.TrailPresentation
import com.qazaqtour.app.core.ui.model.labelRes
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted

@Composable
fun DifficultyBadge(difficulty: Difficulty, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    val (bgColor, textColor) = when (difficulty) {
        Difficulty.EASY -> colors.tertiaryContainer to colors.onTertiaryContainer
        Difficulty.MODERATE -> colors.secondaryContainer to colors.onSecondaryContainer
        Difficulty.HARD -> colors.errorContainer to colors.onErrorContainer
    }

    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = stringResource(difficulty.labelRes),
            color = textColor,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun InfrastructureRow(infra: ParkInfrastructure, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (infra.hasCellSignal) {
            Icon(Icons.Default.CellWifi, contentDescription = stringResource(R.string.trail_cell_yes), tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
        } else {
            Icon(Icons.Default.SignalCellularOff, contentDescription = stringResource(R.string.trail_cell_no), tint = Color(0xFFC62828), modifier = Modifier.size(18.dp))
        }

        if (infra.hasWaterSource) {
            Icon(Icons.Default.WaterDrop, contentDescription = stringResource(R.string.trail_water_yes), tint = Color(0xFF0288D1), modifier = Modifier.size(18.dp))
        }

        if (infra.hasRestrooms) {
            Icon(Icons.Default.Wc, contentDescription = stringResource(R.string.trail_restrooms_yes), tint = Color(0xFF795548), modifier = Modifier.size(18.dp))
        }

        if (infra.ecoFeeKzt > 0) {
            Text(
                text = stringResource(R.string.trail_ecofee_format, infra.ecoFeeKzt),
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )
        }
    }
}

@Composable
fun TrailCard(
    trail: Trail,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    avgRating: Double = 0.0,
    reviewCount: Int = 0
) {
    val context = LocalContext.current
    val p = remember(trail, avgRating, reviewCount) {
        TrailPresentation.toPresentation(context, trail, avgRating, reviewCount)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(26.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column {
            // Hero Photo Box with Category Pill and Title/Region
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(230.dp)
                    .clip(RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp))
                    .background(Color(0xFFE0E0E0))
            ) {
                if (!p.heroImageUrl.isNullOrBlank()) {
                    AsyncImage(
                        model = p.heroImageUrl,
                        contentDescription = p.name,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                // Dark gradient overlay at bottom
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.82f))
                            )
                        )
                )

                // Category pill top-left
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White.copy(alpha = 0.95f),
                    shadowElevation = 2.dp
                ) {
                    Text(
                        text = p.categoryText,
                        color = Color(0xFF1B5E20),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }

                // Title and Area subtitle at bottom-left
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                ) {
                    Text(
                        text = p.name,
                        color = Color.White,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 30.sp
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = p.areaSubtitle,
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }

            // Body content below hero
            Column(modifier = Modifier.padding(16.dp)) {
                // Description (2 lines with ellipsis)
                Text(
                    text = p.description,
                    fontSize = 14.sp,
                    color = TextMuted,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Chips Row: Rating Chip + Tag Chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (p.ratingText != null) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFFFF3D6)
                        ) {
                            Text(
                                text = p.ratingText,
                                color = Color(0xFF5D4037),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    for (tag in p.tags) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color(0xFFDDEBDD)
                        ) {
                            Text(
                                text = tag,
                                color = Color(0xFF1B5E20),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Bottom Row: Drive Time from City + Details Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = p.driveTimeText,
                        fontSize = 13.sp,
                        color = TextMuted,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = stringResource(R.string.trail_details_btn),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1B5E20)
                    )
                }
            }
        }
    }
}

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MountainGreenPrimary)
    }
}

@Composable
fun ErrorView(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = message, color = Color(0xFFC62828), fontSize = 14.sp)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedButton(onClick = onRetry) {
            Text(text = stringResource(R.string.common_retry))
        }
    }
}
