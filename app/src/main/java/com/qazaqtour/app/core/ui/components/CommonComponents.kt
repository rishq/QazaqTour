package com.qazaqtour.app.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CellWifi
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DownloadDone
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Money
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Trail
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
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(trail.region.labelRes),
                    fontSize = 12.sp,
                    color = MountainGreenPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                DifficultyBadge(difficulty = trail.difficulty)
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = trail.name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Landscape, contentDescription = null, modifier = Modifier.size(16.dp), tint = TextMuted)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = formatDistanceKm(trail.distanceKm), fontSize = 13.sp, color = TextMuted)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = formatElevationGain(trail.elevationGainMeters), fontSize = 13.sp, color = TextMuted)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Timer, contentDescription = null, modifier = Modifier.size(16.dp), tint = TextMuted)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = stringResource(R.string.unit_format_duration_h_min, trail.durationMinutes / 60, trail.durationMinutes % 60), fontSize = 13.sp, color = TextMuted)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            InfrastructureRow(infra = trail.infrastructure)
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
