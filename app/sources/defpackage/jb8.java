package defpackage;

import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jb8 extends r3l {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb8(byte b) {
        super(10, 11);
        this.c = b;
        switch (b) {
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                super(99, 100);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.r3l
    public void a(q0e q0eVar) {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        Object fctVar4;
        switch (this.c) {
            case 23:
                q0eVar.getClass();
                q0eVar.g("ALTER TABLE MAP_LAYER_DOWNLOAD ADD COLUMN mapboxStyleId TEXT");
                swe.q0.getClass();
                for (Map.Entry entry : rwe.b.entrySet()) {
                    q0eVar.h("UPDATE MAP_LAYER_DOWNLOAD SET mapboxStyleId = ? WHERE LAYER_UID = ?", new String[]{(String) entry.getValue(), (String) entry.getKey()});
                }
                break;
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            default:
                super.a(q0eVar);
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                q0eVar.getClass();
                try {
                    ect ectVar = gct.c;
                    y.a("MigrationConvertLifelineToLiveShare", "begin lifelines migration");
                    q0eVar.g("CREATE TABLE lifelinesNew('id' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,'dataUid' TEXT NOT NULL,'remoteId' INTEGER NULL,'mapRemoteId' INTEGER NULL,'startTime' TEXT NOT NULL,'endTime' TEXT NULL,'timeMarkedSafe' TEXT NULL,'activityUid' TEXT NOT NULL,'sessionUrl' TEXT NULL);");
                    y.a("MigrationConvertLifelineToLiveShare", "begin lifelines migration insert");
                    q0eVar.g("INSERT INTO lifelinesNew(id, dataUid, remoteId, mapRemoteId, startTime, endTime, timeMarkedSafe, activityUid) SELECT id, dataUid, remoteId, mapRemoteId, startTime, endTime, timeMarkedSafe, activityUid FROM lifelines;");
                    y.a("MigrationConvertLifelineToLiveShare", "end lifelines migration insert");
                    q0eVar.g("DROP TABLE lifelines;");
                    y.a("MigrationConvertLifelineToLiveShare", "end lifelines migration drop");
                    q0eVar.g("ALTER TABLE 'lifelinesNew' RENAME TO 'lifelines';");
                    q0eVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_lifelines_remoteId` ON `lifelines` (`remoteId`);");
                    y.a("MigrationConvertLifelineToLiveShare", "end lifelines migration");
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    y.b("MigrationConvertLifelineToLiveShare", "Failed to migrate existing lifelines; destructive migration", thB);
                    q0eVar.g("DROP TABLE IF EXISTS lifelines;");
                    q0eVar.g("DROP TABLE IF EXISTS lifelinesNew;");
                    q0eVar.g("CREATE TABLE lifelines('id' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,'dataUid' TEXT NOT NULL,'remoteId' INTEGER NULL,'mapRemoteId' INTEGER NULL,'startTime' TEXT NOT NULL,'endTime' TEXT NULL,'timeMarkedSafe' TEXT NULL,'activityUid' TEXT NOT NULL,'sessionUrl' TEXT NULL);");
                    q0eVar.g("CREATE UNIQUE INDEX IF NOT EXISTS `index_lifelines_remoteId` ON `lifelines` (`remoteId`);");
                    y.a("MigrationConvertLifelineToLiveShare", "end lifelines destructive migration");
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                q0eVar.getClass();
                try {
                    ect ectVar3 = gct.c;
                    y.a("MigrationDropLifelineContactTables", "begin contact tables deletion");
                    q0eVar.g("DROP TABLE IF EXISTS lifeline_contacts;");
                    q0eVar.g("DROP TABLE IF EXISTS lifeline_messages;");
                    q0eVar.g("DROP TABLE IF EXISTS contacts;");
                    y.a("MigrationDropLifelineContactTables", "end contact tables deletion");
                    fctVar2 = Unit.a;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    y.b("MigrationDropLifelineContactTables", "Failed to drop old lifeline tables; leaving data in place", thB2);
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                q0eVar.getClass();
                try {
                    ect ectVar5 = gct.c;
                    q0eVar.g("DROP VIEW IF EXISTS `trail_x_attribute_name`");
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `new_trail_x_attributes` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `attribute_id` INTEGER NOT NULL,\n    `trail_canonical_id` INTEGER NOT NULL\n)");
                    q0eVar.g("CREATE UNIQUE INDEX idx_trail_x_attributes on `new_trail_x_attributes` (\n    `trail_canonical_id`,\n    `attribute_id`\n)");
                    q0eVar.g("INSERT OR IGNORE INTO `new_trail_x_attributes` (`attribute_id`, `trail_canonical_id`)\nSELECT \n    txa.`attribute_id`,\n    t.`remote_id` AS `trail_canonical_id`\nFROM `trail_x_attributes` AS txa\nINNER JOIN `trails` AS t ON t.`_id` == txa.`trail_id`\n");
                    q0eVar.g("INSERT OR IGNORE INTO `new_trail_x_attributes` (`attribute_id`, `trail_canonical_id`)\nSELECT\n    txa.`attribute_id`,\n    t.`remote_id` AS `trail_canonical_id`\nFROM `trail_x_attributes` AS txa\nINNER JOIN `trails` AS t ON t.`remote_id` == (txa.`trail_id` - 1000000000)");
                    q0eVar.g("DROP TABLE `trail_x_attributes`");
                    q0eVar.g("ALTER TABLE `new_trail_x_attributes` RENAME TO `trail_x_attributes`");
                    fctVar3 = Unit.a;
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 != null) {
                    y.b("TrailAttributesTransformMigration", "Unable to migrate trail_x_attributes to use canonical id", thB3);
                    try {
                        q0eVar.g("DROP TABLE `trail_x_attributes`");
                        q0eVar.g("DROP INDEX `idx_trail_x_attribute`");
                        q0eVar.g("CREATE TABLE IF NOT EXISTS `new_trail_x_attributes` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `attribute_id` INTEGER NOT NULL,\n    `trail_canonical_id` INTEGER NOT NULL\n)");
                        q0eVar.g("CREATE UNIQUE INDEX idx_trail_x_attributes on `new_trail_x_attributes` (\n    `trail_canonical_id`,\n    `attribute_id`\n)");
                        q0eVar.g("ALTER TABLE `new_trail_x_attributes` RENAME TO `trail_x_attributes`");
                        fctVar4 = Unit.a;
                    } catch (Throwable th4) {
                        ect ectVar7 = gct.c;
                        fctVar4 = new fct(th4);
                    }
                    Throwable thB4 = gct.b(fctVar4);
                    if (thB4 != null) {
                        y.b("TrailAttributesTransformMigration", "Destructive migration failed!!!", thB4);
                    }
                }
                break;
        }
    }

    @Override // defpackage.r3l
    public void b(ofu ofuVar) {
        switch (this.c) {
            case 0:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_alerts` (`canonicalTrailId` INTEGER NOT NULL, `alertId` INTEGER NOT NULL, `type` TEXT NOT NULL, `objectId` INTEGER, `creatorId` INTEGER, `status` TEXT NOT NULL, `title` TEXT NOT NULL, `shortName` TEXT NOT NULL, `content` TEXT NOT NULL, `alertType` TEXT NOT NULL, `applyToNewTrails` INTEGER, `applyToAreaPage` INTEGER, `startDate` TEXT, `endDate` TEXT, `recursAnnually` INTEGER, `updatedAt` TEXT, `lastUpdatedBy` INTEGER, `source` INTEGER, PRIMARY KEY(`canonicalTrailId`, `alertId`))");
                break;
            case 1:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_navigator_climb` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `index` TEXT NOT NULL, `canonical_map_id` INTEGER NOT NULL, `type` TEXT NOT NULL, `difficulty` TEXT NOT NULL, `total_distance_meters` REAL NOT NULL, `total_gain_meters` REAL NOT NULL, `start_percent` REAL NOT NULL, `end_percent` REAL NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_navigator_climb_canonical_map_id_index` ON `table_navigator_climb` (`canonical_map_id`, `index`)");
                break;
            case 2:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail` ADD COLUMN `nameWithoutTags` TEXT DEFAULT NULL");
                break;
            case 3:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail_extended_info` ADD COLUMN `accessibility` TEXT DEFAULT NULL");
                break;
            case 4:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations` (`canonicalTrailId` INTEGER NOT NULL, `dailyTotalActivities` INTEGER NOT NULL, `dailyRangeMin` REAL NOT NULL, `dailyRangeMax` REAL NOT NULL, `monthlyTotalActivities` INTEGER NOT NULL, `monthlyRangeMin` REAL NOT NULL, `monthlyRangeMax` REAL NOT NULL, `footer` TEXT NOT NULL, PRIMARY KEY(`canonicalTrailId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_busy_labels_token` (`_tokenId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `token` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_trail_visitations_busy_labels_token_token` ON `table_trail_visitations_busy_labels_token` (`token`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_trail_visitations_to_busy_labels_token` (`canonicalTrailId` INTEGER NOT NULL, `tokenId` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_visitations_to_busy_labels_token_tokenId_canonicalTrailId` ON `table_join_trail_visitations_to_busy_labels_token` (`tokenId`, `canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_daily_entries` (`canonicalTrailId` INTEGER NOT NULL, `dayOfWeek` INTEGER NOT NULL, `hourOfDay` INTEGER NOT NULL, `normalizedValue` REAL NOT NULL, `busyLabelIndex` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `dayOfWeek`, `hourOfDay`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_monthly_entries` (`canonicalTrailId` INTEGER NOT NULL, `month` INTEGER NOT NULL, `normalizedValue` REAL NOT NULL, `busyLabelIndex` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `month`))");
                break;
            case 5:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_parents` (`canonicalTrailId` INTEGER NOT NULL, `parentCanonicalTrailId` INTEGER NOT NULL, `name` TEXT NOT NULL, `slug` TEXT NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `parentCanonicalTrailId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_children` (`canonicalTrailId` INTEGER NOT NULL, `childCanonicalTrailId` INTEGER NOT NULL, `slug` TEXT NOT NULL, `verifiedMapId` INTEGER, `position` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `childCanonicalTrailId`))");
                break;
            case 6:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_route_directions` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_map_id` INTEGER NOT NULL, `direction` TEXT NOT NULL, `index` INTEGER NOT NULL, `lastFetchedTimeSeconds` INTEGER NOT NULL, `navigationDescription` TEXT, `distanceFromStart` REAL NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitudeHAE` REAL, `navigationType` TEXT, `poiCanonicalId` INTEGER)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_route_directions_canonical_map_id_direction_index` ON `table_route_directions` (`canonical_map_id`, `direction`, `index`)");
                break;
            case 7:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail_area` ADD COLUMN `areaDisplayName` TEXT DEFAULT NULL");
                break;
            case 8:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_bounds` (`park_canonical_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `radius` REAL NOT NULL, PRIMARY KEY(`park_canonical_id`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_welcome_to_park_views` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `viewed_on_millis` INTEGER NOT NULL)");
                break;
            case 9:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_trail_extended_info` ADD COLUMN `hasVisitations` INTEGER NOT NULL DEFAULT false");
                break;
            case 10:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_stats_geo` (`_statsGeoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `lengthInMeters` REAL NOT NULL, `elevationStartInMeters` REAL NOT NULL, `elevationMaxInMeters` REAL NOT NULL, `elevationGainInMeters` REAL NOT NULL, `durationInMinutes` REAL, `averageTimeToComplete` TEXT, `averageTimeToCompleteUnit` TEXT)", ofuVar, "INSERT INTO `_new_table_trail_stats_geo` (`_statsGeoId`,`canonicalTrailId`,`lengthInMeters`,`elevationStartInMeters`,`elevationMaxInMeters`,`elevationGainInMeters`,`durationInMinutes`,`averageTimeToComplete`,`averageTimeToCompleteUnit`) SELECT `_statsGeoId`,`canonicalTrailId`,`lengthInMeters`,`elevationStartInMeters`,`elevationMaxInMeters`,`elevationGainInMeters`,`durationInMinutes`,`averageTimeToComplete`,`averageTimeToCompleteUnit` FROM `table_trail_stats_geo`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_stats_geo`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_stats_geo` RENAME TO `table_trail_stats_geo`");
                break;
            case 11:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_park_bounds` ADD COLUMN `asset_name` TEXT DEFAULT NULL", ofuVar, "ALTER TABLE `table_welcome_to_park_views` ADD COLUMN `name` TEXT NOT NULL DEFAULT ''");
                p2j.K(ofuVar, "ALTER TABLE `table_welcome_to_park_views` ADD COLUMN `welcome_title` TEXT NOT NULL DEFAULT ''");
                p2j.K(ofuVar, "ALTER TABLE `table_welcome_to_park_views` ADD COLUMN `welcome_sub_title` TEXT NOT NULL DEFAULT ''");
                p2j.K(ofuVar, "ALTER TABLE `table_welcome_to_park_views` ADD COLUMN `asset_name` TEXT DEFAULT NULL");
                break;
            case 12:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_stamp` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `park_name` TEXT NOT NULL, `asset_name` TEXT NOT NULL, `visited` INTEGER NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_park_stamp_park_canonical_id` ON `table_park_stamp` (`park_canonical_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_stamp_activity` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `activity_map_id` INTEGER NOT NULL, FOREIGN KEY(`park_canonical_id`) REFERENCES `table_park_stamp`(`park_canonical_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                break;
            case 13:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_park_stamp` ADD COLUMN `share_asset_order` INTEGER DEFAULT NULL");
                break;
            case 14:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_permit` (`trail_id` INTEGER NOT NULL, `permit_json` TEXT NOT NULL, `json_version` INTEGER NOT NULL, `reminders_user_id` INTEGER NOT NULL, PRIMARY KEY(`trail_id`))");
                break;
            case 15:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, `expirationId` INTEGER, `coordinateId` INTEGER NOT NULL DEFAULT 0, `profilePhotoId` INTEGER, `mapId` INTEGER, `algoliaObjectId` TEXT, `algoliaQueryId` TEXT, `name` TEXT, `overview` TEXT, `description` TEXT, `rating` TEXT, `difficulty` TEXT, `length` TEXT, `slug` TEXT, `routeTypeIdentifier` TEXT)", ofuVar, "INSERT INTO `_new_table_trail` (`_rowId`,`_canonicalTrailId`,`expirationId`,`coordinateId`,`profilePhotoId`,`mapId`,`algoliaObjectId`,`algoliaQueryId`,`name`,`overview`,`description`,`rating`,`difficulty`,`length`,`slug`,`routeTypeIdentifier`) SELECT `_rowId`,`_canonicalTrailId`,`expirationId`,`coordinateId`,`profilePhotoId`,`mapId`,`algoliaObjectId`,`algoliaQueryId`,`name`,`overview`,`description`,`rating`,`difficulty`,`length`,`slug`,`routeTypeIdentifier` FROM `table_trail`");
                p2j.K(ofuVar, "DROP TABLE `table_trail`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail` RENAME TO `table_trail`");
                break;
            case 16:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `poiType` TEXT NOT NULL, `popularity` REAL, `category` TEXT, `descriptionText` TEXT, `descriptionAttribution` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL, `createdAt` TEXT, `profilePhotoAttribution` TEXT, `userId` INTEGER, `userName` TEXT)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_canonical_poi_id` ON `table_poi` (`canonical_poi_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_poi_trail_nearby` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `rating` REAL NOT NULL, `length` REAL NOT NULL, `difficulty` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_trail_nearby_canonical_trail_id` ON `table_poi_trail_nearby` (`canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_poi_to_review` (`canonical_poi_id` INTEGER NOT NULL, `canonical_review_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_poi_id`, `canonical_review_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_poi_to_poi_trail_nearby` (`canonical_poi_id` INTEGER NOT NULL, `canonical_trail_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_poi_id`, `canonical_trail_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`canonical_trail_id`) REFERENCES `table_poi_trail_nearby`(`canonical_trail_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_poi_to_poi_trail_nearby_canonical_poi_id_canonical_trail_id` ON `table_join_poi_to_poi_trail_nearby` (`canonical_poi_id`, `canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_trail_to_on_trail_poi` (`canonical_trail_id` INTEGER NOT NULL, `canonical_poi_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_trail_id`, `canonical_poi_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_to_on_trail_poi_canonical_trail_id_canonical_poi_id` ON `table_join_trail_to_on_trail_poi` (`canonical_trail_id`, `canonical_poi_id`)");
                break;
            case 17:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_poi` ADD COLUMN `hasProfilePhoto` INTEGER NOT NULL DEFAULT true");
                break;
            case 18:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_area_download_request` ADD COLUMN `workerId` TEXT NOT NULL DEFAULT ''");
                break;
            case 19:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_area_download_request` (`_rowId` INTEGER NOT NULL, `areaName` TEXT NOT NULL, `areaBoundaryGeometry` TEXT NOT NULL, `mapResolutionCategory` TEXT NOT NULL, `workerId` TEXT NOT NULL DEFAULT '', `layer` TEXT NOT NULL, `downloadStatus` TEXT NOT NULL, `attempts` INTEGER NOT NULL, `expirationTimestamp` INTEGER NOT NULL, PRIMARY KEY(`_rowId`))", ofuVar, "INSERT INTO `_new_table_area_download_request` (`_rowId`,`areaName`,`areaBoundaryGeometry`,`mapResolutionCategory`,`workerId`,`layer`,`downloadStatus`,`attempts`,`expirationTimestamp`) SELECT `_rowId`,`areaName`,`areaBoundaryGeometry`,`mapResolutionCategory`,`workerId`,`layer`,`downloadStatus`,`attempts`,`expirationTimestamp` FROM `table_area_download_request`");
                p2j.K(ofuVar, "DROP TABLE `table_area_download_request`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_area_download_request` RENAME TO `table_area_download_request`");
                break;
            case 20:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_smart_download` (`canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`))");
                break;
            case 21:
                ofuVar.getClass();
                p2j.K(ofuVar, "ALTER TABLE `table_smart_download` ADD COLUMN `lastAccessedTimestamp` INTEGER NOT NULL DEFAULT 0");
                break;
            case 22:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_log_property` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `key` TEXT NOT NULL, `value` TEXT, `subsystem` TEXT NOT NULL, `category` TEXT NOT NULL, `scope` TEXT NOT NULL, `sessionId` INTEGER, `processId` TEXT, `threadId` TEXT, `sourceInfo_file` TEXT NOT NULL, `sourceInfo_function` TEXT NOT NULL, `sourceInfo_line` INTEGER NOT NULL)", ofuVar, "INSERT INTO `_new_table_log_property` (`_rowId`,`timestamp`,`key`,`value`,`subsystem`,`category`,`scope`,`sessionId`,`processId`,`threadId`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line`) SELECT `_rowId`,`timestamp`,`key`,`value`,`subsystem`,`category`,`scope`,`sessionId`,`processId`,`threadId`,`sourceInfo_file`,`sourceInfo_function`,`sourceInfo_line` FROM `table_log_property`");
                p2j.K(ofuVar, "DROP TABLE `table_log_property`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_log_property` RENAME TO `table_log_property`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_log_property_scope_key` ON `table_log_property` (`scope`, `key`)");
                break;
            case 23:
            default:
                super.b(ofuVar);
                break;
            case 24:
                ofuVar.getClass();
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_map_to_condition_report` (`map_local_id` INTEGER NOT NULL, `condition_report_row_id` INTEGER NOT NULL, PRIMARY KEY(`map_local_id`, `condition_report_row_id`), FOREIGN KEY(`condition_report_row_id`) REFERENCES `table_condition_report`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_condition_report` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestampMillis` INTEGER, `geoServiceId` INTEGER, `source` TEXT, `sourceId` INTEGER, `userId` INTEGER, `mapRemoteId` INTEGER, `trailId` INTEGER, `expiresAtMillis` INTEGER, `reportedByType` TEXT)", ofuVar, "INSERT INTO `_new_table_condition_report` (`_rowId`,`uid`,`latitude`,`longitude`,`timestampMillis`,`geoServiceId`,`source`,`sourceId`,`userId`,`mapRemoteId`,`trailId`,`expiresAtMillis`,`reportedByType`) SELECT `_rowId`,`uid`,`latitude`,`longitude`,`timestampMillis`,`geoServiceId`,`source`,`sourceId`,`userId`,`mapRemoteId`,`trailId`,`expiresAtMillis`,`reportedByType` FROM `table_condition_report`");
                p2j.K(ofuVar, "DROP TABLE `table_condition_report`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_condition_report` RENAME TO `table_condition_report`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_condition_report_latitude_longitude` ON `table_condition_report` (`latitude`, `longitude`)");
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jb8(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }
}
