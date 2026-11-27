package com.qazaqtour.app.feature.tracker

import android.content.Context
import com.qazaqtour.app.core.domain.model.GeoPoint
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

@Serializable
private data class TrackingSessionDto(val points: List<GeoPoint>, val paused: Boolean)

/** Durable session snapshot so a killed foreground service does not lose recorded fixes. */
internal object TrackingSessionStore {
    private val json = Json { ignoreUnknownKeys = true }
    private const val FILE_NAME = "tracking_session.json"

    private fun file(context: Context) = File(context.filesDir, FILE_NAME)

    fun save(context: Context, points: List<GeoPoint>, paused: Boolean) {
        runCatching {
            file(context).writeText(json.encodeToString(TrackingSessionDto(points, paused)), Charsets.UTF_8)
        }
    }

    fun load(context: Context): Pair<List<GeoPoint>, Boolean>? = runCatching {
        val f = file(context)
        if (!f.exists()) return null
        val dto = json.decodeFromString<TrackingSessionDto>(f.readText(Charsets.UTF_8))
        dto.points to dto.paused
    }.getOrNull()

    fun clear(context: Context) {
        runCatching { if (file(context).exists()) file(context).delete() }
    }
}
