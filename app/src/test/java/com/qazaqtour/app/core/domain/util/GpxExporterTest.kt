package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.GeoPoint
import com.qazaqtour.app.core.domain.model.RecordedTrack
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

/**
 * Unit tests for GPX 1.1 file export formatting and XML sanitization.
 */
class GpxExporterTest {

    @Test
    fun `generateGpx should produce valid GPX 1_1 XML with metadata and track points`() {
        val points = listOf(
            GeoPoint(43.0520, 76.9820, 2511.0, 5.0f, 1700000000000L),
            GeoPoint(43.0530, 76.9830, 2525.0, 5.0f, 1700000060000L)
        )
        val track = RecordedTrack(
            id = 1,
            title = "Большое Алматинское Озеро",
            distanceKm = 1.2,
            elevationGainMeters = 14,
            durationSeconds = 60,
            startedAtMillis = 1700000000000L,
            geoPoints = points
        )

        val gpxXml = GpxExporter.generateGpx(track)

        assertTrue("Must contain XML declaration", gpxXml.contains("""<?xml version="1.0" encoding="UTF-8"?>"""))
        assertTrue("Must declare GPX 1.1 namespace", gpxXml.contains("""<gpx version="1.1""""))
        assertTrue("Must contain track title", gpxXml.contains("<name>Большое Алматинское Озеро</name>"))
        assertTrue("Must contain latitude attribute", gpxXml.contains("""lat="43.0520000""""))
        assertTrue("Must contain longitude attribute", gpxXml.contains("""lon="76.9820000""""))
        assertTrue("Must contain elevation tag", gpxXml.contains("<ele>2511.00</ele>"))
        assertTrue("Must contain ISO timestamp", gpxXml.contains("<time>"))
        assertTrue("Must properly close tags", gpxXml.contains("</trkseg>") && gpxXml.contains("</trk>") && gpxXml.contains("</gpx>"))
    }

    @Test
    fun `generateGpx should properly escape XML special characters in title`() {
        val track = RecordedTrack(
            id = 2,
            title = "Кольсай <Озеро 1 & 2> \"Тропа\" 'Эко'",
            distanceKm = 0.5,
            elevationGainMeters = 5,
            durationSeconds = 30,
            startedAtMillis = 1700000000000L,
            geoPoints = emptyList()
        )

        val gpxXml = GpxExporter.generateGpx(track)

        assertTrue("Must escape < and >", gpxXml.contains("&lt;Озеро 1 &amp; 2&gt;"))
        assertTrue("Must escape quotes", gpxXml.contains("&quot;Тропа&quot;"))
        assertTrue("Must escape apostrophes", gpxXml.contains("&apos;Эко&apos;"))
    }

    @Test
    fun `GeoPoint export uses per-point UTC timestamp and dot decimal separator`() {
        val gpx = GpxExporter().buildGpxFromGeoPoints(
            title = "A & B",
            startedAtMillis = 1_700_000_000_000L,
            points = listOf(
                GeoPoint(43.5, 76.25, 1000.25, 5f, 1_700_000_000_000L),
                GeoPoint(43.6, 76.5, 1001.5, 5f, 1_700_000_060_000L),
                GeoPoint(Double.NaN, 76.5, 1001.5, 5f, 1_700_000_120_000L)
            )
        )

        assertTrue(gpx.contains("<name>A &amp; B</name>"))
        assertTrue(gpx.contains("lat=\"43.5000000\""))
        assertTrue(gpx.contains("<ele>1000.25</ele>"))
        assertTrue(gpx.contains("2023-11-14T22:13:20Z"))
        assertTrue(gpx.contains("2023-11-14T22:14:20Z"))
        assertFalse(gpx.contains("NaN"))
    }
}
