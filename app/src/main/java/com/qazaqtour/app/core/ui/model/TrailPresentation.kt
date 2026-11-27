package com.qazaqtour.app.core.ui.model

import android.content.Context
import androidx.annotation.StringRes
import com.qazaqtour.app.R
import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import java.util.Locale
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

data class TrailCardPresentation(
    val id: String,
    val name: String,
    val areaSubtitle: String,
    val heroImageUrl: String?,
    val categoryText: String,
    val description: String,
    val ratingText: String?,
    val tags: List<String>,
    val driveTimeText: String,
    val isPointOfInterest: Boolean
)

object TrailPresentation {

    private const val ALMATY_LAT = 43.2389
    private const val ALMATY_LON = 76.8897
    private const val ASTANA_LAT = 51.1694
    private const val ASTANA_LON = 71.4491

    @StringRes
    fun getCategoryRes(trail: Trail): Int {
        val lowerId = trail.id.lowercase(Locale.ROOT)
        val lowerName = trail.name.lowercase(Locale.ROOT)

        return when {
            lowerId.contains("lake") || lowerId.contains("kaindy") || lowerId.contains("burabay") ||
                lowerId.contains("borov") || lowerId.contains("kolsay") || lowerId.contains("bao") ||
                lowerName.contains("lake") -> R.string.category_lakes

            lowerId.contains("canyon") || lowerId.contains("charyn") || lowerId.contains("aksu") ||
                lowerName.contains("canyon") -> R.string.category_canyons

            lowerId.contains("peak") || lowerId.contains("furmanov") || lowerId.contains("kok_zhailau") ||
                lowerId.contains("kok-zhailau") || lowerId.contains("belukha") || lowerId.contains("pass") ||
                lowerId.contains("mountain") || lowerName.contains("peak") -> R.string.category_mountains

            lowerId.contains("altyn") || lowerId.contains("emel") || lowerId.contains("bozzhyra") ||
                lowerId.contains("tract") || lowerName.contains("dune") || lowerId.contains("petroglyph") ||
                lowerName.contains("petroglyph") -> R.string.category_history

            else -> R.string.category_nature
        }
    }

    @StringRes
    fun getAreaSubtitleRes(region: Region): Int = when (region) {
        Region.ALMATY, Region.KOLSAY -> R.string.area_almaty_region
        Region.BURABAY -> R.string.area_akmola_region
        Region.MANGYSTAU -> R.string.area_mangystau_region
        Region.EAST_KZ -> R.string.area_east_kz_region
        Region.SOUTH_KZ -> R.string.area_turkestan_region
    }

    @StringRes
    fun getPrimaryTagRes(difficulty: Difficulty): Int = when (difficulty) {
        Difficulty.EASY -> R.string.tag_family
        Difficulty.MODERATE -> R.string.tag_trekking
        Difficulty.HARD -> R.string.tag_hard_hike
    }

    fun calculateDriveTime(
        context: Context,
        startLat: Double,
        startLon: Double
    ): String {
        val distToAlmaty = haversineKm(startLat, startLon, ALMATY_LAT, ALMATY_LON)
        val distToAstana = haversineKm(startLat, startLon, ASTANA_LAT, ASTANA_LON)

        val (nearestHubDistKm, cityName) = if (distToAstana < distToAlmaty) {
            distToAstana to context.getString(R.string.city_astana)
        } else {
            distToAlmaty to context.getString(R.string.city_almaty)
        }

        val estHours = (nearestHubDistKm * 1.35) / 65.0
        return when {
            estHours < 1.0 -> {
                val mins = (estHours * 60).roundToInt().coerceAtLeast(15)
                context.getString(R.string.trail_drive_time_minutes_from_city, mins, cityName)
            }
            estHours in 3.2..5.2 -> {
                context.getString(R.string.trail_drive_time_range_from_city, 4, 5, cityName)
            }
            else -> {
                val hours = estHours.roundToInt().coerceAtLeast(1)
                context.getString(R.string.trail_drive_time_hours_from_city, hours, cityName)
            }
        }
    }

    fun formatRating(avgRating: Double, reviewCount: Int): String? {
        if (reviewCount <= 0 || avgRating <= 0.0) return null
        val formatted = String.format(Locale.getDefault(), "%.1f", avgRating)
        return "★ $formatted · $reviewCount"
    }

    fun toPresentation(
        context: Context,
        trail: Trail,
        avgRating: Double = 0.0,
        reviewCount: Int = 0
    ): TrailCardPresentation {
        val catRes = getCategoryRes(trail)
        val categoryText = context.getString(catRes)
        val areaText = context.getString(getAreaSubtitleRes(trail.region))

        val primaryTag = context.getString(getPrimaryTagRes(trail.difficulty))
        val tags = if (primaryTag != categoryText) {
            listOf(primaryTag, categoryText)
        } else {
            listOf(primaryTag)
        }

        val driveTime = calculateDriveTime(context, trail.startLat, trail.startLon)
        val ratingText = formatRating(avgRating, reviewCount)

        return TrailCardPresentation(
            id = trail.id,
            name = trail.name,
            areaSubtitle = areaText,
            heroImageUrl = trail.imageUrls.firstOrNull(),
            categoryText = categoryText,
            description = trail.description,
            ratingText = ratingText,
            tags = tags,
            driveTimeText = "🚗 $driveTime",
            isPointOfInterest = trail.distanceKm <= 0.0
        )
    }

    fun haversineKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val rLat1 = Math.toRadians(lat1)
        val rLat2 = Math.toRadians(lat2)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(rLat1) * cos(rLat2) * sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return 6371.0 * c
    }
}
