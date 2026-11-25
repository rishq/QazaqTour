package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.RecordedTrack
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Exports recorded hikes into standard GPX 1.1 format for compatibility with
 * Garmin, Strava, and offline outdoor GPS devices.
 */
object GpxExporter {

    fun generateGpx(track: RecordedTrack): String {
        val isoFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }

        val builder = StringBuilder()
        builder.appendLine("""<?xml version="1.0" encoding="UTF-8"?>""")
        builder.appendLine("""<gpx version="1.1" creator="QazaqTour Android App" xmlns="http://www.topografix.com/GPX/1/1">""")
        builder.appendLine("""  <metadata>""")
        builder.appendLine("""    <name>${escapeXml(track.title)}</name>""")
        builder.appendLine("""    <time>${isoFormat.format(Date(track.startedAtMillis))}</time>""")
        builder.appendLine("""  </metadata>""")
        builder.appendLine("""  <trk>""")
        builder.appendLine("""    <name>${escapeXml(track.title)}</name>""")
        builder.appendLine("""    <trkseg>""")

        for (pt in track.geoPoints) {
            builder.appendLine(
                """      <trkpt lat="${pt.latitude}" lon="${pt.longitude}">""" +
                    """<ele>${pt.altitudeMeters}</ele>""" +
                    """<time>${isoFormat.format(Date(pt.timestampMillis))}</time>""" +
                    """</trkpt>"""
            )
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
}
