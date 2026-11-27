package com.qazaqtour.app.core.data.local

import androidx.room.testing.MigrationTestHelper
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import java.io.IOException

@RunWith(AndroidJUnit4::class)
class MigrationTest {

    private val testDb = "migration-test"

    @get:Rule
    val helper: MigrationTestHelper = MigrationTestHelper(
        InstrumentationRegistry.getInstrumentation(),
        QazaqTourDatabase::class.java.canonicalName,
        FrameworkSQLiteOpenHelperFactory()
    )

    @Test
    @Throws(IOException::class)
    fun migrate3To4_preservesRecordedTracksAndEcoReportsData() {
        // Create database in version 3 with test data
        var db = helper.createDatabase(testDb, 3).apply {
            execSQL(
                """
                INSERT INTO recorded_tracks (id, title, distanceKm, elevationGainMeters, durationSeconds, startedAtMillis, pointsJson)
                VALUES (1, 'Kok-Zhailau Hike', 8.5, 650, 7200, 1700000000000, '[]')
                """.trimIndent()
            )
            execSQL(
                """
                INSERT INTO eco_reports (id, latitude, longitude, category, note, timestampMillis)
                VALUES (1, 43.1234, 76.5678, 'LITTER', 'Litter on trail', 1700000001000)
                """.trimIndent()
            )
            close()
        }

        // Run migration 3 -> 4 and validate schema
        db = helper.runMigrationsAndValidate(testDb, 4, true, MIGRATION_3_4)

        // Verify recorded_tracks data and migrated columns
        val trackCursor = db.query("SELECT id, title, distanceKm, elevationGainMeters, durationSeconds, startedAtMillis, uuid, userId, activityType, updatedAtMillis FROM recorded_tracks WHERE id = 1")
        assertTrue("Migrated track row must exist", trackCursor.moveToFirst())
        assertEquals(1L, trackCursor.getLong(0))
        assertEquals("Kok-Zhailau Hike", trackCursor.getString(1))
        assertEquals(8.5, trackCursor.getDouble(2), 0.001)
        assertEquals(650, trackCursor.getInt(3))
        assertEquals(7200L, trackCursor.getLong(4))
        assertEquals(1700000000000L, trackCursor.getLong(5))

        val generatedUuid = trackCursor.getString(6)
        assertNotNull("Generated UUID must not be null", generatedUuid)
        assertTrue("Generated UUID must not be empty", generatedUuid.isNotEmpty())

        assertEquals("local", trackCursor.getString(7))
        assertEquals("HIKE", trackCursor.getString(8))
        assertEquals(1700000000000L, trackCursor.getLong(9))
        trackCursor.close()

        // Verify eco_reports data and migrated userId column
        val ecoCursor = db.query("SELECT id, latitude, longitude, category, note, timestampMillis, userId FROM eco_reports WHERE id = 1")
        assertTrue("Migrated eco report row must exist", ecoCursor.moveToFirst())
        assertEquals(1L, ecoCursor.getLong(0))
        assertEquals(43.1234, ecoCursor.getDouble(1), 0.0001)
        assertEquals(76.5678, ecoCursor.getDouble(2), 0.0001)
        assertEquals("LITTER", ecoCursor.getString(3))
        assertEquals("Litter on trail", ecoCursor.getString(4))
        assertEquals(1700000001000L, ecoCursor.getLong(5))
        assertEquals("local", ecoCursor.getString(6))
        ecoCursor.close()

        // Verify new tables are queryable
        val profileCursor = db.query("SELECT COUNT(*) FROM user_profile")
        assertTrue(profileCursor.moveToFirst())
        profileCursor.close()

        val listsCursor = db.query("SELECT COUNT(*) FROM trail_lists")
        assertTrue(listsCursor.moveToFirst())
        listsCursor.close()

        val completionsCursor = db.query("SELECT COUNT(*) FROM trail_completions")
        assertTrue(completionsCursor.moveToFirst())
        completionsCursor.close()

        val reviewsCursor = db.query("SELECT COUNT(*) FROM trail_reviews")
        assertTrue(reviewsCursor.moveToFirst())
        reviewsCursor.close()

        val photosCursor = db.query("SELECT COUNT(*) FROM user_photos")
        assertTrue(photosCursor.moveToFirst())
        photosCursor.close()

        val achievementsCursor = db.query("SELECT COUNT(*) FROM unlocked_achievements")
        assertTrue(achievementsCursor.moveToFirst())
        achievementsCursor.close()

        db.close()
    }

    @Test
    @Throws(IOException::class)
    fun migrate4To5_movesSeedReviewsOutOfLocalNamespace() {
        var db = helper.createDatabase(testDb, 4).apply {
            execSQL(
                """
                INSERT INTO trail_reviews
                    (id, userId, trailId, authorName, rating, text, createdAtMillis, updatedAtMillis, isSeed)
                VALUES ('seed-1', 'local', 'trail', 'Seed Author', 5, 'seed', 1, 1, 1)
                """.trimIndent()
            )
            execSQL(
                """
                INSERT INTO trail_reviews
                    (id, userId, trailId, authorName, rating, text, createdAtMillis, updatedAtMillis, isSeed)
                VALUES ('user-1', 'local', 'trail', 'User', 4, 'mine', 1, 1, 0)
                """.trimIndent()
            )
            close()
        }

        db = helper.runMigrationsAndValidate(testDb, 5, true, MIGRATION_4_5)
        val seedCursor = db.query("SELECT userId FROM trail_reviews WHERE id = 'seed-1'")
        assertTrue(seedCursor.moveToFirst())
        assertEquals("seed", seedCursor.getString(0))
        seedCursor.close()

        val userCursor = db.query("SELECT userId FROM trail_reviews WHERE id = 'user-1'")
        assertTrue(userCursor.moveToFirst())
        assertEquals("local", userCursor.getString(0))
        userCursor.close()
        db.close()
    }
}
