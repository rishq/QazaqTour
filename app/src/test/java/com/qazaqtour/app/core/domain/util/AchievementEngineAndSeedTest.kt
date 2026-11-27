package com.qazaqtour.app.core.domain.util

import com.qazaqtour.app.core.domain.model.Region
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

/** Guards achievement completeness and the on-device seed/GPX assets. */
class AchievementEngineAndSeedTest {

    @Serializable
    private data class SeedTrail(val id: String, val gpxAssetPath: String, val imageUrls: List<String>)

    @Serializable
    private data class TrailI18nEntry(val name: String, val description: String)

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `achievement engine exposes 16 unique ids and evaluates each`() {
        assertEquals(16, AchievementEngine.ALL_IDS.size)
        assertEquals(16, AchievementEngine.ALL_IDS.toSet().size)
        val results = AchievementEngine.evaluate(
            AchievementSnapshot(
                activitiesCount = 10,
                totalDistanceKm = 1000.0,
                totalElevationGainMeters = 8848,
                uniqueTrailsCompleted = 5,
                completedRegions = Region.entries.toSet(),
                completedHardTrail = true,
                earlyBirdActivity = true,
                longestActivityKm = 20.0,
                maxAltitudeMeters = 3000.0,
                ecoReportsCount = 1,
                reviewsCount = 3,
                photosCount = 10
            )
        )
        assertEquals(16, results.size)
        assertTrue(results.all { it.isUnlocked })
    }

    @Test
    fun `seed catalog contains 12 trails with valid GPX assets and image hosts`() {
        val seedFile = File("src/main/assets/data/trails_seed.json")
        assertTrue(seedFile.exists())
        val trails = json.decodeFromString<List<SeedTrail>>(seedFile.readText(Charsets.UTF_8))
        assertEquals(12, trails.size)
        assertEquals(12, trails.map { it.id }.toSet().size)

        val i18nFile = File("src/main/assets/data/trails_i18n.json")
        assertTrue(i18nFile.exists())
        val i18n = json.decodeFromString<Map<String, Map<String, TrailI18nEntry>>>(
            i18nFile.readText(Charsets.UTF_8)
        )

        val gpxDir = File("src/main/assets/gpx")
        assertEquals(12, gpxDir.listFiles { f -> f.extension == "gpx" }?.size ?: 0)

        trails.forEach { trail ->
            val gpx = File("src/main/assets", trail.gpxAssetPath)
            assertTrue("Missing GPX for ${trail.id}: $gpx", gpx.exists())
            assertTrue("GPX must be valid XML for ${trail.id}", parseGpxPointCount(gpx) > 0)

            assertTrue("Missing i18n for ${trail.id}", i18n[trail.id]?.get("kk")?.name?.isNotBlank() == true)
            assertTrue("Missing i18n for ${trail.id}", i18n[trail.id]?.get("en")?.name?.isNotBlank() == true)
            assertTrue("Missing images for ${trail.id}", trail.imageUrls.isNotEmpty())
            assertTrue(
                "Unexpected image host for ${trail.id}",
                trail.imageUrls.all { url ->
                    url.startsWith("https://upload.wikimedia.org/") ||
                        url.startsWith("https://thumb.wikimedia.org/")
                }
            )
        }
    }

    private fun parseGpxPointCount(file: File): Int {
        val factory = DocumentBuilderFactory.newInstance()
        factory.isNamespaceAware = true
        val doc = factory.newDocumentBuilder().parse(file)
        val points = doc.getElementsByTagNameNS("http://www.topografix.com/GPX/1/1", "trkpt")
        for (i in 0 until points.length) {
            val node = points.item(i)
            val lat = node.attributes.getNamedItem("lat")?.nodeValue?.toDoubleOrNull()
            val lon = node.attributes.getNamedItem("lon")?.nodeValue?.toDoubleOrNull()
            assertTrue("Invalid coordinate in ${file.name}", lat != null && lon != null && lat.isFinite() && lon.isFinite())
        }
        return points.length
    }
}
