package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.RecordedTrack
import com.qazaqtour.app.core.domain.model.RoutePoint
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Locale

/**
 * Exports recorded hikes into standard GPX 1.1 format for compatibility with
 * Garmin, Strava, and offline outdoor GPS devices.
 */
class GpxExporter {

    fun generateGpx(track: RecordedTrack): String {
        return buildGpx(track.title, track.startedAtMillis, track.geoPoints.map { GpxPoint(it.latitude, it.longitude, it.altitudeMeters, it.timestampMillis) })
    }

    fun buildGpxXml(title: String, points: List<RoutePoint>, startedAtMillis: Long = System.currentTimeMillis()): String {
        return buildGpx(title, startedAtMillis, points.map { GpxPoint(it.lat, it.lon, it.ele, null) })
    }

    fun buildGpxFromGeoPoints(title: String, points: List<GeoPoint>, startedAtMillis: Long = System.currentTimeMillis()): String {
        return buildGpx(title, startedAtMillis, points.map { GpxPoint(it.latitude, it.longitude, it.altitudeMeters, it.timestampMillis) })
    }

    private fun buildGpx(title: String, startedAtMillis: Long, points: List<GpxPoint>): String {
        val isoFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).withZone(ZoneOffset.UTC)

        val builder = StringBuilder()
        builder.appendLine("""<?xml version="1.0" encoding="UTF-8"?>""")
        builder.appendLine("""<gpx version="1.1" creator="QazaqTour Android App" xmlns="http://www.topografix.com/GPX/1/1">""")
        builder.appendLine("""  <metadata>""")
        builder.appendLine("""    <name>${escapeXml(title)}</name>""")
        builder.appendLine("""    <time>${isoFormat.format(Instant.ofEpochMilli(startedAtMillis))}</time>""")
        builder.appendLine("""  </metadata>""")
        builder.appendLine("""  <trk>""")
        builder.appendLine("""    <name>${escapeXml(title)}</name>""")
        builder.appendLine("""    <trkseg>""")

        for (pt in points) {
            if (!pt.latitude.isFinite() || !pt.longitude.isFinite() || !pt.elevation.isFinite()) continue
            builder.append("      <trkpt lat=\"")
                .append(String.format(Locale.US, "%.7f", pt.latitude))
                .append("\" lon=\"")
                .append(String.format(Locale.US, "%.7f", pt.longitude))
                .append("\"><ele>")
                .append(String.format(Locale.US, "%.2f", pt.elevation))
                .append("</ele>")
            pt.timestampMillis?.takeIf { it > 0L }?.let { timestamp ->
                builder.append("<time>").append(isoFormat.format(Instant.ofEpochMilli(timestamp))).append("</time>")
            }
            builder.appendLine("</trkpt>")
        }

        builder.appendLine("""    </trkseg>""")
        builder.appendLine("""  </trk>""")
        builder.appendLine("""</gpx>""")
        return builder.toString()
    }

    private fun escapeXml(input: String): String {
        return input
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;")
    }

    companion object {
        private val defaultInstance = GpxExporter()
        fun generateGpx(track: RecordedTrack): String = defaultInstance.generateGpx(track)
    }

    private data class GpxPoint(val latitude: Double, val longitude: Double, val elevation: Double, val timestampMillis: Long?)
}
