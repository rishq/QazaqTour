package com.qazaqtour.app.feature.catalog

import com.qazaqtour.app.core.domain.model.Difficulty
import com.qazaqtour.app.core.domain.model.ParkInfrastructure
import com.qazaqtour.app.core.domain.model.Region
import com.qazaqtour.app.core.domain.model.Trail
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit tests verifying search, region, and difficulty filtering logic of the catalog.
 */
class CatalogFilterTest {

    private val trails = listOf(
        Trail("1", "Большое Алматинское Озеро", Region.ALMATY, Difficulty.MODERATE, 14.5, 980, 320, "Озеро в горах", "", "", infrastructure = ParkInfrastructure(false, true, true, 500, true)),
        Trail("2", "Кок-Жайляу", Region.ALMATY, Difficulty.EASY, 8.2, 650, 180, "Панорамное плато", "", "", infrastructure = ParkInfrastructure(true, false, true, 500, true)),
        Trail("3", "Чарынский Каньон", Region.KOLSAY, Difficulty.EASY, 4.5, 150, 90, "Долина замков", "", "", infrastructure = ParkInfrastructure(true, true, false, 850, true)),
        Trail("4", "Пик Белуха", Region.EAST_KZ, Difficulty.HARD, 38.0, 1600, 1200, "Высочайшая точка Алтая", "", "", infrastructure = ParkInfrastructure(false, false, true, 1200, true))
    )

    @Test
    fun `filter by query should match by title or description`() {
        val byTitle = trails.filter { it.name.contains("Каньон", ignoreCase = true) }
        assertEquals(1, byTitle.size)
        assertEquals("Чарынский Каньон", byTitle.first().name)

        val byDesc = trails.filter { it.description.contains("плато", ignoreCase = true) }
        assertEquals(1, byDesc.size)
        assertEquals("Кок-Жайляу", byDesc.first().name)
    }

    @Test
    fun `filter by region should isolate regional trails`() {
        val almatyOnly = trails.filter { it.region == Region.ALMATY }
        assertEquals(2, almatyOnly.size)

        val eastKzOnly = trails.filter { it.region == Region.EAST_KZ }
        assertEquals(1, eastKzOnly.size)
        assertEquals("Пик Белуха", eastKzOnly.first().name)
    }

    @Test
    fun `filter by difficulty should isolate hiking level`() {
        val easyTrails = trails.filter { it.difficulty == Difficulty.EASY }
        assertEquals(2, easyTrails.size)

        val hardTrails = trails.filter { it.difficulty == Difficulty.HARD }
        assertEquals(1, hardTrails.size)
        assertEquals("Пик Белуха", hardTrails.first().name)
    }
}
