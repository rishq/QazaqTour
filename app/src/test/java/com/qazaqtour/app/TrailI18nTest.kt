package com.qazaqtour.app

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class TrailI18nTest {

    @Serializable
    private data class SeedTrail(
        val id: String,
        val name: String
    )

    @Serializable
    private data class TrailI18nData(
        val name: String,
        val description: String
    )

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `all 12 seed trails have complete kk and en localization`() {
        val seedFile = File("src/main/assets/data/trails_seed.json")
        assertTrue("trails_seed.json should exist", seedFile.exists())
        val seedTrails = json.decodeFromString<List<SeedTrail>>(seedFile.readText())
        assertEquals(12, seedTrails.size)

        val i18nFile = File("src/main/assets/data/trails_i18n.json")
        assertTrue("trails_i18n.json should exist", i18nFile.exists())
        val i18nMap = json.decodeFromString<Map<String, Map<String, TrailI18nData>>>(i18nFile.readText())

        for (trail in seedTrails) {
            val translations = i18nMap[trail.id]
            assertNotNull("Missing i18n entry for trail: ${trail.id}", translations)

            val kk = translations!!["kk"]
            assertNotNull("Missing kk translation for trail: ${trail.id}", kk)
            assertTrue("kk name should not be blank for ${trail.id}", kk!!.name.isNotBlank())
            assertTrue("kk description should not be blank for ${trail.id}", kk.description.isNotBlank())
            assertFalse("kk name should not be identical to ru for ${trail.id}", kk.name == trail.name)

            val en = translations["en"]
            assertNotNull("Missing en translation for trail: ${trail.id}", en)
            assertTrue("en name should not be blank for ${trail.id}", en!!.name.isNotBlank())
            assertTrue("en description should not be blank for ${trail.id}", en.description.isNotBlank())
            assertFalse("en name should not be identical to ru for ${trail.id}", en.name == trail.name)
        }
    }
}
