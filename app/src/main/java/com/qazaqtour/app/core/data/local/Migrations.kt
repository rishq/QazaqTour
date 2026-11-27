package com.qazaqtour.app.core.data.local

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        // 1. Alter recorded_tracks table
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `uuid` TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `userId` TEXT NOT NULL DEFAULT 'local'")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `activityType` TEXT NOT NULL DEFAULT 'HIKE'")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `trailId` TEXT DEFAULT NULL")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `movingTimeSeconds` INTEGER DEFAULT NULL")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `maxAltitudeMeters` REAL DEFAULT NULL")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `minAltitudeMeters` REAL DEFAULT NULL")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `notes` TEXT NOT NULL DEFAULT ''")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `rating` INTEGER DEFAULT NULL")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `updatedAtMillis` INTEGER NOT NULL DEFAULT 0")
        db.execSQL("ALTER TABLE `recorded_tracks` ADD COLUMN `deletedAtMillis` INTEGER DEFAULT NULL")

        // Backfill UUID and updatedAtMillis for existing tracks
        db.execSQL("UPDATE `recorded_tracks` SET `uuid` = lower(hex(randomblob(16))) WHERE `uuid` = '' OR `uuid` IS NULL")
        db.execSQL("UPDATE `recorded_tracks` SET `updatedAtMillis` = `startedAtMillis` WHERE `updatedAtMillis` = 0")

        // Indices on recorded_tracks
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_recorded_tracks_uuid` ON `recorded_tracks` (`uuid`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_recorded_tracks_startedAtMillis` ON `recorded_tracks` (`startedAtMillis`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_recorded_tracks_trailId` ON `recorded_tracks` (`trailId`)")

        // 2. Alter eco_reports table
        db.execSQL("ALTER TABLE `eco_reports` ADD COLUMN `userId` TEXT NOT NULL DEFAULT 'local'")

        // 3. Create user_profile table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `user_profile` (
                `userId` TEXT NOT NULL,
                `displayName` TEXT NOT NULL,
                `bio` TEXT NOT NULL DEFAULT '',
                `city` TEXT NOT NULL DEFAULT '',
                `avatarFile` TEXT DEFAULT NULL,
                `fitnessLevel` TEXT NOT NULL DEFAULT 'MODERATE',
                `createdAtMillis` INTEGER NOT NULL,
                `updatedAtMillis` INTEGER NOT NULL,
                PRIMARY KEY(`userId`)
            )
            """.trimIndent()
        )

        // 4. Create trail_lists table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `trail_lists` (
                `id` TEXT NOT NULL,
                `userId` TEXT NOT NULL DEFAULT 'local',
                `type` TEXT NOT NULL,
                `name` TEXT NOT NULL DEFAULT '',
                `createdAtMillis` INTEGER NOT NULL,
                `updatedAtMillis` INTEGER NOT NULL,
                `deletedAtMillis` INTEGER DEFAULT NULL,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )

        // 5. Create trail_list_items table with CASCADE delete from trail_lists
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `trail_list_items` (
                `listId` TEXT NOT NULL,
                `trailId` TEXT NOT NULL,
                `addedAtMillis` INTEGER NOT NULL,
                PRIMARY KEY(`listId`, `trailId`),
                FOREIGN KEY(`listId`) REFERENCES `trail_lists`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trail_list_items_trailId` ON `trail_list_items` (`trailId`)")

        // 6. Create trail_completions table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `trail_completions` (
                `id` TEXT NOT NULL,
                `userId` TEXT NOT NULL DEFAULT 'local',
                `trailId` TEXT NOT NULL,
                `completedAtMillis` INTEGER NOT NULL,
                `activityId` INTEGER DEFAULT NULL,
                `source` TEXT NOT NULL,
                `createdAtMillis` INTEGER NOT NULL,
                `updatedAtMillis` INTEGER NOT NULL,
                `deletedAtMillis` INTEGER DEFAULT NULL,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trail_completions_trailId` ON `trail_completions` (`trailId`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trail_completions_activityId` ON `trail_completions` (`activityId`)")

        // 7. Create trail_reviews table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `trail_reviews` (
                `id` TEXT NOT NULL,
                `userId` TEXT NOT NULL DEFAULT 'local',
                `trailId` TEXT NOT NULL,
                `authorName` TEXT NOT NULL,
                `rating` INTEGER NOT NULL,
                `text` TEXT NOT NULL DEFAULT '',
                `visitedAtMillis` INTEGER DEFAULT NULL,
                `createdAtMillis` INTEGER NOT NULL,
                `updatedAtMillis` INTEGER NOT NULL,
                `deletedAtMillis` INTEGER DEFAULT NULL,
                `isSeed` INTEGER NOT NULL DEFAULT 0,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_trail_reviews_trailId` ON `trail_reviews` (`trailId`)")

        // 8. Create user_photos table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `user_photos` (
                `id` TEXT NOT NULL,
                `userId` TEXT NOT NULL DEFAULT 'local',
                `fileName` TEXT NOT NULL,
                `trailId` TEXT DEFAULT NULL,
                `activityId` INTEGER DEFAULT NULL,
                `reviewId` TEXT DEFAULT NULL,
                `caption` TEXT NOT NULL DEFAULT '',
                `createdAtMillis` INTEGER NOT NULL,
                `takenAtMillis` INTEGER DEFAULT NULL,
                `deletedAtMillis` INTEGER DEFAULT NULL,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_user_photos_activityId` ON `user_photos` (`activityId`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_user_photos_reviewId` ON `user_photos` (`reviewId`)")
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_user_photos_trailId` ON `user_photos` (`trailId`)")

        // 9. Create unlocked_achievements table
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `unlocked_achievements` (
                `userId` TEXT NOT NULL DEFAULT 'local',
                `achievementId` TEXT NOT NULL,
                `unlockedAtMillis` INTEGER NOT NULL,
                PRIMARY KEY(`userId`, `achievementId`)
            )
            """.trimIndent()
        )
    }
}

/** Keeps old seeded rows out of the local user's review namespace. */
val MIGRATION_4_5 = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("UPDATE trail_reviews SET userId = 'seed' WHERE id LIKE 'seed-%' AND isSeed = 1")
    }
}
