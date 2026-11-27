package com.qazaqtour.app.core.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.qazaqtour.app.R
import com.qazaqtour.app.core.ui.theme.MountainGreenPrimary
import com.qazaqtour.app.core.ui.theme.TextMuted

/**
 * Lightweight elevation profile chart drawn with Compose Canvas.
 * Plots altitude (meters) over distance (km) for a given trail's profile.
 */
@Composable
fun ElevationProfileChart(
    elevationPoints: List<ElevationPoint>,
    modifier: Modifier = Modifier
) {
    if (elevationPoints.size < 2) return

    val minAlt = elevationPoints.minOf { it.altitudeMeters } - 50
    val maxAlt = elevationPoints.maxOf { it.altitudeMeters } + 50
    val maxDist = elevationPoints.maxOf { it.distanceKm }.coerceAtLeast(0.1)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = stringResource(R.string.trail_elevation_profile),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))

            Row {
                Text(
                    text = stringResource(R.string.unit_format_elevation_m, (minAlt + 50).toInt()),
                    fontSize = 10.sp,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.unit_format_elevation_m, (maxAlt - 50).toInt()),
                    fontSize = 10.sp,
                    color = TextMuted
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                val w = size.width
                val h = size.height
                val altRange = (maxAlt - minAlt).coerceAtLeast(1.0)

                val linePath = Path()
                val fillPath = Path()

                elevationPoints.forEachIndexed { index, point ->
                    val x = (point.distanceKm / maxDist * w).toFloat()
                    val y = (h - ((point.altitudeMeters - minAlt) / altRange * h)).toFloat()

                    if (index == 0) {
                        linePath.moveTo(x, y)
                        fillPath.moveTo(x, h)
                        fillPath.lineTo(x, y)
                    } else {
                        val prev = elevationPoints[index - 1]
                        val prevX = (prev.distanceKm / maxDist * w).toFloat()
                        val prevY = (h - ((prev.altitudeMeters - minAlt) / altRange * h)).toFloat()
                        val midX = (prevX + x) / 2f
                        linePath.cubicTo(midX, prevY, midX, y, x, y)
                        fillPath.cubicTo(midX, prevY, midX, y, x, y)
                    }
                }

                val lastX = (elevationPoints.last().distanceKm / maxDist * w).toFloat()
                fillPath.lineTo(lastX, h)
                fillPath.close()

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MountainGreenPrimary.copy(alpha = 0.3f),
                            MountainGreenPrimary.copy(alpha = 0.05f)
                        )
                    )
                )

                drawPath(
                    path = linePath,
                    color = MountainGreenPrimary,
                    style = Stroke(
                        width = 3f,
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )

                val startY = (h - ((elevationPoints.first().altitudeMeters - minAlt) / altRange * h)).toFloat()
                val endY = (h - ((elevationPoints.last().altitudeMeters - minAlt) / altRange * h)).toFloat()
                drawCircle(Color(0xFF2E7D32), 5f, Offset(0f, startY))
                drawCircle(Color(0xFFC62828), 5f, Offset(lastX, endY))
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row {
                Text(
                    text = stringResource(R.string.unit_format_distance_km, 0.0),
                    fontSize = 10.sp,
                    color = TextMuted
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.unit_format_distance_km, maxDist),
                    fontSize = 10.sp,
                    color = TextMuted
                )
            }
        }
    }
}

data class ElevationPoint(
    val distanceKm: Double,
    val altitudeMeters: Double
)

fun generateElevationProfile(
    distanceKm: Double,
    startAltitude: Double,
    elevationGainMeters: Int,
    pointCount: Int = 20
): List<ElevationPoint> {
    if (pointCount < 2) return emptyList()
    val points = mutableListOf<ElevationPoint>()
    val step = distanceKm / (pointCount - 1)

    for (i in 0 until pointCount) {
        val dist = step * i
        val progress = i.toDouble() / (pointCount - 1)
        val peakProgress = 0.65
        val altitude = if (progress <= peakProgress) {
            val ascendRatio = progress / peakProgress
            startAltitude + elevationGainMeters * ascendRatio +
                kotlin.math.sin(ascendRatio * Math.PI * 2) * elevationGainMeters * 0.08
        } else {
            val descendRatio = (progress - peakProgress) / (1.0 - peakProgress)
            val peakAlt = startAltitude + elevationGainMeters
            peakAlt - elevationGainMeters * 0.4 * descendRatio -
                kotlin.math.sin(descendRatio * Math.PI) * elevationGainMeters * 0.05
        }
        points.add(ElevationPoint(dist, altitude))
    }
    return points
}
