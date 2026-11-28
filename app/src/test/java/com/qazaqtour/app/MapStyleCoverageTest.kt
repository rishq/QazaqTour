package com.qazaqtour.app

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.tan

/**
 * The offline map ships a partial vector tile pack, so a style that asks for a zoom level the
 * pack does not cover renders an empty map until the user zooms out far enough to hit a level
 * that is covered. That is exactly how the map used to open blank, so this locks the contract:
 * every zoom the map can start at must resolve to tiles that exist around the default centre.
 */
class MapStyleCoverageTest {

    @Serializable
    private data class StyleSource(
        val type: String,
        val minzoom: Int = 0,
        val maxzoom: Int = 22
    )

    @Serializable
    private data class Style(val sources: Map<String, StyleSource>)

    private val json = Json { ignoreUnknownKeys = true }

    // Default camera target in MapScreen/MapViewModel and the zooms the map opens at
    // (no fix, user fix, after a permission grant, view model default).
    private val defaultLat = 43.1333
    private val defaultLon = 76.9455
    private val openingZooms = listOf(11.5, 12.0, 13.0, 15.0)

    // A typical portrait phone viewport, so the check covers what is on screen, not one tile.
    private val viewportWidthPx = 1080
    private val viewportHeightPx = 2000
    private val tileSizePx = 256.0

    @Test
    fun `offline styles only ask for tiles the pack actually ships`() {
        for (styleName in listOf("demo-style.json", "demo-style-dark.json")) {
            val styleFile = File("src/main/assets/map/$styleName")
            assertTrue("$styleName should exist", styleFile.exists())
            val source = json.decodeFromString<Style>(styleFile.readText())
                .sources.values
                .first { it.type == "vector" }

            for (cameraZoom in openingZooms) {
                val tileZoom = min(floor(cameraZoom).toInt(), source.maxzoom)
                val tiles = requiredTiles(cameraZoom, tileZoom)
                for ((x, y) in tiles) {
                    val tile = File("src/main/assets/map/vector/$tileZoom/$x/$y.pbf")
                    assertTrue(
                        "$styleName opens at zoom $cameraZoom, which renders tile zoom $tileZoom and " +
                            "needs ${tile.path.replace('\\', '/')} — the pack does not ship it",
                        tile.exists()
                    )
                }
            }
        }
    }

    private fun requiredTiles(cameraZoom: Double, tileZoom: Int): List<Pair<Int, Int>> {
        val worldTiles = 1 shl tileZoom
        val centerX = (defaultLon + 180.0) / 360.0 * worldTiles
        val latRad = Math.toRadians(defaultLat)
        val centerY = (1.0 - ln(tan(latRad) + 1.0 / cos(latRad)) / PI) / 2.0 * worldTiles
        val halfWidthTiles = (viewportWidthPx / 2.0) / (tileSizePx * 2.0.pow(cameraZoom)) * worldTiles
        val halfHeightTiles = (viewportHeightPx / 2.0) / (tileSizePx * 2.0.pow(cameraZoom)) * worldTiles

        val xRange = (centerX - halfWidthTiles).toInt()..(centerX + halfWidthTiles).toInt()
        val yRange = (centerY - halfHeightTiles).toInt()..(centerY + halfHeightTiles).toInt()
        return xRange.flatMap { x -> yRange.map { y -> x to y } }
    }
}
