package defpackage;

import android.database.SQLException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nr6 extends r3l {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nr6(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // defpackage.r3l
    public void a(q0e q0eVar) {
        switch (this.c) {
            case 0:
                q0eVar.getClass();
                q0eVar.g("CREATE TABLE IF NOT EXISTS `blocked_user_table` (`user_remote_id` INTEGER NOT NULL, `requires_sync` INTEGER NOT NULL, PRIMARY KEY(`user_remote_id`))");
                break;
            case 1:
                q0eVar.getClass();
                try {
                    ect ectVar = gct.c;
                    q0eVar.g(ndx.c("\n                CREATE TABLE IF NOT EXISTS trail_hero_images (\n                    `trail_remote_id` INTEGER NOT NULL,\n                    `hero_image_remote_id` INTEGER NOT NULL,\n                    PRIMARY KEY(`trail_remote_id`)\n                );\n                "));
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                    return;
                }
                break;
            case 2:
                q0eVar.getClass();
                try {
                    ect ectVar3 = gct.c;
                    q0eVar.g(ndx.c("\n                CREATE TABLE IF NOT EXISTS trail_gallery_sections_available (\n                    `trail_remote_id` INTEGER NOT NULL,\n                    `sights` INTEGER NOT NULL,\n                    `months` INTEGER NOT NULL,\n                    `latest` INTEGER NOT NULL,\n                    `tour` INTEGER NOT NULL,\n                    PRIMARY KEY(`trail_remote_id`)\n                );\n                "));
                    Unit unit2 = Unit.a;
                } catch (Throwable unused2) {
                    ect ectVar4 = gct.c;
                    return;
                }
                break;
            default:
                super.a(q0eVar);
                break;
        }
    }

    @Override // defpackage.r3l
    public void b(ofu ofuVar) {
        switch (this.c) {
            case 3:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_pois_last_fetched_time` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `lastFetchedTime` INTEGER NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_trail_pois_last_fetched_time_canonical_trail_id` ON `table_trail_pois_last_fetched_time` (`canonical_trail_id`)");
                return;
            case 4:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `poiType` TEXT NOT NULL, `popularity` REAL, `hasProfilePhoto` INTEGER NOT NULL DEFAULT true, `category` TEXT, `descriptionText` TEXT, `descriptionAttribution` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL)", ofuVar, "INSERT INTO `_new_table_poi` (`_rowId`,`canonical_poi_id`,`name`,`poiType`,`popularity`,`hasProfilePhoto`,`category`,`descriptionText`,`descriptionAttribution`,`latitude`,`longitude`,`altitude`) SELECT `_rowId`,`canonical_poi_id`,`name`,`poiType`,`popularity`,`hasProfilePhoto`,`category`,`descriptionText`,`descriptionAttribution`,`latitude`,`longitude`,`altitude` FROM `table_poi`");
                p2j.K(ofuVar, "DROP TABLE `table_poi`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_poi` RENAME TO `table_poi`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_canonical_poi_id` ON `table_poi` (`canonical_poi_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_poi_latitude` ON `table_poi` (`latitude`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_poi_longitude` ON `table_poi` (`longitude`)");
                return;
            case 5:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_poi` ADD COLUMN `poiTypeLabel` TEXT DEFAULT NULL");
                return;
            case 6:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_poi` ADD COLUMN `locationLabel` TEXT DEFAULT NULL");
                return;
            case 7:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_poi_trail_nearby` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `map_id` INTEGER NOT NULL DEFAULT 0, `name` TEXT NOT NULL, `rating` REAL NOT NULL, `length` REAL NOT NULL, `difficulty` REAL NOT NULL)", ofuVar, "INSERT INTO `_new_table_poi_trail_nearby` (`_rowId`,`canonical_trail_id`,`map_id`,`name`,`rating`,`length`,`difficulty`) SELECT `_rowId`,`canonical_trail_id`,`map_id`,`name`,`rating`,`length`,`difficulty` FROM `table_poi_trail_nearby`");
                p2j.K(ofuVar, "DROP TABLE `table_poi_trail_nearby`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_poi_trail_nearby` RENAME TO `table_poi_trail_nearby`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_trail_nearby_canonical_trail_id` ON `table_poi_trail_nearby` (`canonical_trail_id`)");
                return;
            case 8:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_area` (`areaId` INTEGER NOT NULL, `name` TEXT NOT NULL, `mapboxDownloadRegionKey` TEXT NOT NULL, PRIMARY KEY(`areaId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_area_to_trail` (`areaId` INTEGER NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`areaId`, `_canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_area_to_trail__canonicalTrailId_areaId` ON `table_join_area_to_trail` (`_canonicalTrailId`, `areaId`)");
                return;
            case 9:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_area` ADD COLUMN `areaBoundaryGeometry` TEXT NOT NULL DEFAULT ''", ofuVar, "ALTER TABLE `table_area` ADD COLUMN `mapResolutionCategory` TEXT NOT NULL DEFAULT 'Zoom0to16'");
                p2j.K(ofuVar, "ALTER TABLE `table_area` ADD COLUMN `layer` TEXT NOT NULL DEFAULT 'alltrailsv2_vector'");
                return;
            case 10:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_poi_display_hints` (`canonical_trail_id` INTEGER NOT NULL, `display_count` INTEGER, `pagination_message` TEXT, PRIMARY KEY(`canonical_trail_id`))");
                return;
            case 11:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_id` INTEGER, `imageFilePath` TEXT NOT NULL, `datetime_millis` INTEGER, `trail_id` INTEGER, `name` TEXT, `rating` INTEGER, `difficulty` INTEGER, `distance_meters` REAL, `latitude` REAL, `longitude` REAL, `elevation` REAL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_observation_canonical_id` ON `table_observation` (`canonical_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_suggestion` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `observation_local_id` INTEGER NOT NULL, `probability` REAL NOT NULL, `display_name` TEXT NOT NULL, `sub_title` TEXT, `text` TEXT, `citation` TEXT, `citation_source` TEXT, `family` TEXT, `genus` TEXT, FOREIGN KEY(`observation_local_id`) REFERENCES `table_observation`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_suggestion_image` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `observation_suggestion_local_id` INTEGER NOT NULL, `url` TEXT NOT NULL, `citation` TEXT NOT NULL, `citation_source` TEXT NOT NULL, FOREIGN KEY(`observation_suggestion_local_id`) REFERENCES `table_observation_suggestion`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                return;
            case 12:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_observation` ADD COLUMN `image_file_name_compressed` TEXT DEFAULT NULL");
                return;
            case 13:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_observation_suggestion` ADD COLUMN `title` TEXT DEFAULT NULL", ofuVar, "ALTER TABLE `table_observation_suggestion` ADD COLUMN `description` TEXT DEFAULT NULL");
                return;
            case 14:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_landmark_lens_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `subType` TEXT NOT NULL, `typeLabel` TEXT, `popularity` REAL, `hasProfilePhoto` INTEGER NOT NULL DEFAULT true, `category` TEXT, `locationLabel` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_canonical_landmark_lens_poi_id` ON `table_landmark_lens_poi` (`canonical_landmark_lens_poi_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_latitude` ON `table_landmark_lens_poi` (`latitude`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_longitude` ON `table_landmark_lens_poi` (`longitude`)");
                return;
            case 15:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_observation_suggestion_image` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `observation_suggestion_local_id` INTEGER NOT NULL, `url` TEXT NOT NULL, `citation` TEXT, `citation_source` TEXT, FOREIGN KEY(`observation_suggestion_local_id`) REFERENCES `table_observation_suggestion`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )", ofuVar, "INSERT INTO `_new_table_observation_suggestion_image` (`local_id`,`observation_suggestion_local_id`,`url`,`citation`,`citation_source`) SELECT `local_id`,`observation_suggestion_local_id`,`url`,`citation`,`citation_source` FROM `table_observation_suggestion_image`");
                p2j.K(ofuVar, "DROP TABLE `table_observation_suggestion_image`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_observation_suggestion_image` RENAME TO `table_observation_suggestion_image`");
                ufu ufuVarI1 = ofuVar.i1("PRAGMA foreign_key_check(`table_observation_suggestion_image`)");
                try {
                    if (ufuVarI1.g1()) {
                        throw new SQLException(v5g.a0(ufuVarI1));
                    }
                    Unit unit = Unit.a;
                    sm30.p(ufuVarI1, null);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        sm30.p(ufuVarI1, th);
                        throw th2;
                    }
                }
            case 16:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_observation_suggestion` ADD COLUMN `descriptionInRequestedLanguage` INTEGER DEFAULT NULL");
                return;
            case 17:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_observation` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_id` INTEGER, `image_file_name` TEXT NOT NULL, `image_file_name_compressed` TEXT, `datetime_millis` INTEGER, `trail_id` INTEGER, `name` TEXT, `rating` REAL, `difficulty` INTEGER, `distance_meters` REAL, `latitude` REAL, `longitude` REAL, `elevation` REAL)", ofuVar, "INSERT INTO `_new_table_observation` (`local_id`,`canonical_id`,`image_file_name`,`image_file_name_compressed`,`datetime_millis`,`trail_id`,`name`,`rating`,`difficulty`,`distance_meters`,`latitude`,`longitude`,`elevation`) SELECT `local_id`,`canonical_id`,`image_file_name`,`image_file_name_compressed`,`datetime_millis`,`trail_id`,`name`,`rating`,`difficulty`,`distance_meters`,`latitude`,`longitude`,`elevation` FROM `table_observation`");
                p2j.K(ofuVar, "DROP TABLE `table_observation`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_observation` RENAME TO `table_observation`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_observation_canonical_id` ON `table_observation` (`canonical_id`)");
                return;
            case 18:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_observation` ADD COLUMN `default_name` TEXT DEFAULT NULL", ofuVar, "CREATE TABLE IF NOT EXISTS `table_remote_key` (`id` INTEGER NOT NULL, `next_page` TEXT NOT NULL, `last_updated_millis` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                return;
            case 19:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_observation_suggestion` ADD COLUMN `canonical_suggestion_id` INTEGER DEFAULT NULL");
                return;
            case 20:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_trail` ADD COLUMN `algoliaObjectId` TEXT DEFAULT NULL", ofuVar, "ALTER TABLE `table_trail` ADD COLUMN `algoliaQueryId` TEXT DEFAULT NULL");
                p2j.K(ofuVar, "ALTER TABLE `table_trail` ADD COLUMN `routeTypeIdentifier` TEXT DEFAULT NULL");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_address_to_coordinate` (`_addressId` INTEGER NOT NULL, `_coordinateId` INTEGER NOT NULL, PRIMARY KEY(`_addressId`, `_coordinateId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_address_to_coordinate__addressId__coordinateId` ON `table_join_address_to_coordinate` (`_addressId`, `_coordinateId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_aspect_counts` (`_countsId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `completed` INTEGER NOT NULL, `photo` INTEGER NOT NULL, `review` INTEGER NOT NULL, `track` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_extended_info` (`_extendedInfoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `description` TEXT, `gettingThere` TEXT, `parkingFacilities` TEXT, `contactInfo` TEXT, `tips` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_metadata` (`_metadataId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `detailLevel` INTEGER NOT NULL, `createdAt` TEXT, `retrievedAt` TEXT, `updatedAt` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_stats_activity` (`_statsActivityId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `difficulty` INTEGER NOT NULL, `durationInMinutes` REAL NOT NULL, `seasonStartMonth` INTEGER NOT NULL, `seasonEndMonth` INTEGER NOT NULL, `rating` REAL NOT NULL, `visitorUsage` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_stats_geo` (`_statsGeoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `lengthInMeters` REAL NOT NULL, `elevationStartInMeters` REAL NOT NULL, `elevationMaxInMeters` REAL NOT NULL, `elevationGainInMeters` REAL NOT NULL, `durationInMinutes` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_rating_breakdown` (`_trailRatingBreakdownId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `popularity` REAL NOT NULL, `numStars1` INTEGER NOT NULL, `numStars2` INTEGER NOT NULL, `numStars3` INTEGER NOT NULL, `numStars4` INTEGER NOT NULL, `numStars5` INTEGER NOT NULL)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_trail_rating_breakdown` (`_trailRatingBreakdownId`,`popularity`,`numStars1`,`numStars2`,`numStars3`,`numStars4`,`numStars5`) SELECT `_trailRatingBreakdownId`,`popularity`,`numStars1`,`numStars2`,`numStars3`,`numStars4`,`numStars5` FROM `table_trail_rating_breakdown`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_rating_breakdown`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_rating_breakdown` RENAME TO `table_trail_rating_breakdown`");
                return;
            case 21:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail` ADD COLUMN `descriptionHtml` TEXT DEFAULT NULL");
                return;
            case 22:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_download` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `northeast_latitude` REAL, `northeast_longitude` REAL, `southwest_latitude` REAL, `southwest_longitude` REAL, `trigger` TEXT, `size_bytes` INTEGER, `download_completed_at` INTEGER)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_landmark_lens_download__rowId` ON `table_landmark_lens_download` (`_rowId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_download_name` ON `table_landmark_lens_download` (`name`)");
                return;
            case 23:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_stats` (`id` INTEGER NOT NULL, `sightings` INTEGER NOT NULL DEFAULT 0, `species` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))");
                return;
            case 24:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_dem_tile_download` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `zoom` REAL NOT NULL, `x` REAL NOT NULL, `y` REAL NOT NULL, `source` TEXT NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_dem_tile_download__rowId` ON `table_dem_tile_download` (`_rowId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_zoom` ON `table_dem_tile_download` (`zoom`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_x` ON `table_dem_tile_download` (`x`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_y` ON `table_dem_tile_download` (`y`)");
                return;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_join_dem_tile` (`download_id` INTEGER NOT NULL, `dem_tile_id` INTEGER NOT NULL, PRIMARY KEY(`download_id`, `dem_tile_id`), FOREIGN KEY(`download_id`) REFERENCES `table_landmark_lens_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`dem_tile_id`) REFERENCES `table_dem_tile_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )", ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_dem_tile_download_id` ON `table_landmark_lens_join_dem_tile` (`download_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_dem_tile_dem_tile_id` ON `table_landmark_lens_join_dem_tile` (`dem_tile_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_join_poi` (`download_id` INTEGER NOT NULL, `poi_id` INTEGER NOT NULL, PRIMARY KEY(`download_id`, `poi_id`), FOREIGN KEY(`download_id`) REFERENCES `table_landmark_lens_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`poi_id`) REFERENCES `table_landmark_lens_poi`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_poi_download_id` ON `table_landmark_lens_join_poi` (`download_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_poi_poi_id` ON `table_landmark_lens_join_poi` (`poi_id`)");
                return;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_observation` ADD COLUMN `created_at_millis` INTEGER DEFAULT NULL", ofuVar, "ALTER TABLE `table_observation` ADD COLUMN `status` TEXT DEFAULT NULL");
                return;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_landmark_lens_download` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `northeast_latitude` REAL NOT NULL, `northeast_longitude` REAL NOT NULL, `southwest_latitude` REAL NOT NULL, `southwest_longitude` REAL NOT NULL, `trigger` TEXT, `size_bytes` INTEGER, `download_completed_at` INTEGER)", ofuVar, "INSERT INTO `_new_table_landmark_lens_download` (`_rowId`,`name`,`northeast_latitude`,`northeast_longitude`,`southwest_latitude`,`southwest_longitude`,`trigger`,`size_bytes`,`download_completed_at`) SELECT `_rowId`,`name`,`northeast_latitude`,`northeast_longitude`,`southwest_latitude`,`southwest_longitude`,`trigger`,`size_bytes`,`download_completed_at` FROM `table_landmark_lens_download`");
                p2j.K(ofuVar, "DROP TABLE `table_landmark_lens_download`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_landmark_lens_download` RENAME TO `table_landmark_lens_download`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_landmark_lens_download__rowId` ON `table_landmark_lens_download` (`_rowId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_download_name` ON `table_landmark_lens_download` (`name`)");
                return;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail_extended_info` ADD COLUMN `lowCellService` INTEGER NOT NULL DEFAULT false");
                return;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_area` (`_areaId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `type` TEXT, `coordinateId` INTEGER NOT NULL DEFAULT 0, `addressId` INTEGER, `areaName` TEXT, `slug` TEXT, `mapUrl` TEXT, `popularity` REAL, `trailCount` INTEGER, `reviewCount` INTEGER, `photoCount` INTEGER, `trackCount` INTEGER)");
                return;
            default:
                super.b(ofuVar);
                return;
        }
    }
}
