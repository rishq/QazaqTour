package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ib8 extends r3l {
    public final /* synthetic */ byte c;
    public final cp2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib8(byte b) {
        super(10, 11);
        this.c = b;
        switch (b) {
            case 1:
                super(1, 2);
                this.d = new ka8();
                break;
            case 2:
                super(21, 22);
                this.d = new ka8();
                break;
            case 3:
                super(39, 40);
                this.d = new ka8();
                break;
            case 4:
                super(3, 4);
                this.d = new ka8();
                break;
            case 5:
                super(5, 6);
                this.d = new ka8();
                break;
            case 6:
                super(7, 8);
                this.d = new ka8();
                break;
            case 7:
                super(2, 3);
                this.d = new mr5();
                break;
            default:
                this.d = new ka8();
                break;
        }
    }

    @Override // defpackage.r3l
    public final void b(ofu ofuVar) {
        byte b = this.c;
        cp2 cp2Var = this.d;
        switch (b) {
            case 0:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `poiType` TEXT NOT NULL, `popularity` REAL, `hasProfilePhoto` INTEGER NOT NULL DEFAULT true, `category` TEXT, `descriptionText` TEXT, `descriptionAttribution` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL)", ofuVar, "INSERT INTO `_new_table_poi` (`_rowId`,`canonical_poi_id`,`name`,`poiType`,`popularity`,`hasProfilePhoto`,`category`,`descriptionText`,`descriptionAttribution`,`latitude`,`longitude`,`altitude`) SELECT `_rowId`,`canonical_poi_id`,`name`,`poiType`,`popularity`,`hasProfilePhoto`,`category`,`descriptionText`,`descriptionAttribution`,`latitude`,`longitude`,`altitude` FROM `table_poi`");
                p2j.K(ofuVar, "DROP TABLE `table_poi`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_poi` RENAME TO `table_poi`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_canonical_poi_id` ON `table_poi` (`canonical_poi_id`)");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 1:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_park_alert` (`_parkAlertId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `parkId` INTEGER NOT NULL, `title` TEXT, `description` TEXT, `type` TEXT, `expirationId` INTEGER)", ofuVar, "INSERT INTO `_new_table_park_alert` (`_parkAlertId`,`parkId`,`title`,`description`,`type`,`expirationId`) SELECT `alertId`,`_canonicalParkId`,`title`,`description`,`type`,`expirationId` FROM `table_park_alert`");
                p2j.K(ofuVar, "DROP TABLE `table_park_alert`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_park_alert` RENAME TO `table_park_alert`");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_parkfee_to_parklink` (`_parkFeeId` INTEGER NOT NULL, `_parkLinkId` INTEGER NOT NULL, PRIMARY KEY(`_parkLinkId`, `_parkFeeId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_parkfee_to_parklink` (`_parkFeeId`,`_parkLinkId`) SELECT `_parkFeeId`,`_parkLinkId` FROM `table_join_parkfee_to_parklink`");
                p2j.K(ofuVar, "DROP TABLE `table_join_parkfee_to_parklink`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_parkfee_to_parklink` RENAME TO `table_join_parkfee_to_parklink`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_parkfee_to_parklink__parkFeeId__parkLinkId` ON `table_join_parkfee_to_parklink` (`_parkFeeId`, `_parkLinkId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_park_to_trail` (`_canonicalParkId` INTEGER NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalParkId`, `_canonicalTrailId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_park_to_trail` (`_canonicalParkId`,`_canonicalTrailId`) SELECT `_canonicalParkId`,`_canonicalTrailId` FROM `table_join_park_to_trail`");
                p2j.K(ofuVar, "DROP TABLE `table_join_park_to_trail`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_park_to_trail` RENAME TO `table_join_park_to_trail`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_park_to_trail__canonicalTrailId__canonicalParkId` ON `table_join_park_to_trail` (`_canonicalTrailId`, `_canonicalParkId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_park_to_trailpopular` (`_canonicalParkId` INTEGER NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalParkId`, `_canonicalTrailId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_park_to_trailpopular` (`_canonicalParkId`,`_canonicalTrailId`) SELECT `_canonicalParkId`,`_canonicalTrailId` FROM `table_join_park_to_trailpopular`");
                p2j.K(ofuVar, "DROP TABLE `table_join_park_to_trailpopular`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_park_to_trailpopular` RENAME TO `table_join_park_to_trailpopular`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_park_to_trailpopular__canonicalTrailId__canonicalParkId` ON `table_join_park_to_trailpopular` (`_canonicalTrailId`, `_canonicalParkId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_park_to_photo` (`_canonicalParkId` INTEGER NOT NULL, `_photoId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalParkId`, `_photoId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_park_to_photo` (`_canonicalParkId`,`_photoId`) SELECT `_canonicalParkId`,`_photoId` FROM `table_join_park_to_photo`");
                p2j.K(ofuVar, "DROP TABLE `table_join_park_to_photo`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_park_to_photo` RENAME TO `table_join_park_to_photo`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_park_to_photo__photoId__canonicalParkId` ON `table_join_park_to_photo` (`_photoId`, `_canonicalParkId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_trail_to_photo` (`_canonicalTrailId` INTEGER NOT NULL, `_photoId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalTrailId`, `_photoId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_trail_to_photo` (`_canonicalTrailId`,`_photoId`) SELECT `_canonicalTrailId`,`_photoId` FROM `table_join_trail_to_photo`");
                p2j.K(ofuVar, "DROP TABLE `table_join_trail_to_photo`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_trail_to_photo` RENAME TO `table_join_trail_to_photo`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_to_photo__photoId__canonicalTrailId` ON `table_join_trail_to_photo` (`_photoId`, `_canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_join_reviews_to_trails` (`_canonicalTrailId` INTEGER NOT NULL, `_reviewId` INTEGER NOT NULL, `expirationId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalTrailId`, `_reviewId`))");
                p2j.K(ofuVar, "INSERT INTO `_new_table_join_reviews_to_trails` (`_canonicalTrailId`,`_reviewId`,`expirationId`) SELECT `_canonicalTrailId`,`_reviewId`,`expirationId` FROM `table_join_reviews_to_trails`");
                p2j.K(ofuVar, "DROP TABLE `table_join_reviews_to_trails`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_join_reviews_to_trails` RENAME TO `table_join_reviews_to_trails`");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_reviews_to_trails__reviewId__canonicalTrailId` ON `table_join_reviews_to_trails` (`_reviewId`, `_canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_rating_breakdown` (`_trailRatingBreakdownId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `popularity` INTEGER NOT NULL, `numStars1` INTEGER NOT NULL, `numStars2` INTEGER NOT NULL, `numStars3` INTEGER NOT NULL, `numStars4` INTEGER NOT NULL, `numStars5` INTEGER NOT NULL)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_trail_rating_breakdown` (`_trailRatingBreakdownId`,`popularity`,`numStars1`,`numStars2`,`numStars3`,`numStars4`,`numStars5`) SELECT `_trailRatingBreakdownId`,`popularity`,`numStars1`,`numStars2`,`numStars3`,`numStars4`,`numStars5` FROM `table_trail_rating_breakdown`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_rating_breakdown`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_rating_breakdown` RENAME TO `table_trail_rating_breakdown`");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 2:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_observation` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_id` INTEGER, `image_file_name` TEXT NOT NULL, `datetime_millis` INTEGER, `trail_id` INTEGER, `name` TEXT, `rating` INTEGER, `difficulty` INTEGER, `distance_meters` REAL, `latitude` REAL, `longitude` REAL, `elevation` REAL)", ofuVar, "INSERT INTO `_new_table_observation` (`local_id`,`canonical_id`,`image_file_name`,`datetime_millis`,`trail_id`,`name`,`rating`,`difficulty`,`distance_meters`,`latitude`,`longitude`,`elevation`) SELECT `local_id`,`canonical_id`,`imageFilePath`,`datetime_millis`,`trail_id`,`name`,`rating`,`difficulty`,`distance_meters`,`latitude`,`longitude`,`elevation` FROM `table_observation`");
                p2j.K(ofuVar, "DROP TABLE `table_observation`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_observation` RENAME TO `table_observation`");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_observation_canonical_id` ON `table_observation` (`canonical_id`)");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 3:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_area` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `type` TEXT, `coordinateId` INTEGER NOT NULL DEFAULT 0, `addressId` INTEGER, `areaName` TEXT, `slug` TEXT, `mapUrl` TEXT, `popularity` REAL, `trailCount` INTEGER, `reviewCount` INTEGER, `photoCount` INTEGER, `trackCount` INTEGER, `canonicalId` INTEGER NOT NULL DEFAULT 0)", ofuVar, "INSERT INTO `_new_table_trail_area` (`_rowId`,`canonicalTrailId`,`type`,`coordinateId`,`addressId`,`areaName`,`slug`,`mapUrl`,`popularity`,`trailCount`,`reviewCount`,`photoCount`,`trackCount`) SELECT `_areaId`,`canonicalTrailId`,`type`,`coordinateId`,`addressId`,`areaName`,`slug`,`mapUrl`,`popularity`,`trailCount`,`reviewCount`,`photoCount`,`trackCount` FROM `table_trail_area`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_area`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_area` RENAME TO `table_trail_area`");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 4:
                h18.q(ofuVar, ofuVar, "ALTER TABLE `table_photo` ADD COLUMN `canonicalPhotoId` INTEGER DEFAULT NULL", ofuVar, "ALTER TABLE `table_trail_rating_breakdown` ADD COLUMN `canonicalTrailId` INTEGER NOT NULL DEFAULT 0");
                p2j.K(ofuVar, "ALTER TABLE `table_trail_stats_geo` ADD COLUMN `averageTimeToComplete` TEXT NOT NULL DEFAULT ''");
                p2j.K(ofuVar, "ALTER TABLE `table_trail_stats_geo` ADD COLUMN `averageTimeToCompleteUnit` TEXT NOT NULL DEFAULT ''");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_address` (`_addressId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `coordinateId` INTEGER NOT NULL, `cityId` INTEGER, `cityName` TEXT, `countryId` TEXT, `countryName` TEXT, `regionId` TEXT, `regionName` TEXT, `postalCode` TEXT, `addr1` TEXT, `addr2` TEXT)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_address` (`_addressId`,`coordinateId`,`cityId`,`cityName`,`countryId`,`countryName`,`regionId`,`regionName`,`postalCode`,`addr1`,`addr2`) SELECT `_addressId`,`coordinateId`,`cityId`,`cityName`,`countryId`,`countryName`,`regionId`,`regionName`,`postalCode`,`addr1`,`addr2` FROM `table_address`");
                p2j.K(ofuVar, "DROP TABLE `table_address`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_address` RENAME TO `table_address`");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_metadata` (`_metadataId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `detailLevel` INTEGER NOT NULL, `createdAt` TEXT NOT NULL DEFAULT '', `retrievedAt` TEXT NOT NULL DEFAULT '', `updatedAt` TEXT NOT NULL DEFAULT '', `status` TEXT NOT NULL DEFAULT '', `hideSummary` INTEGER NOT NULL DEFAULT false)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_trail_metadata` (`_metadataId`,`canonicalTrailId`,`detailLevel`,`createdAt`,`retrievedAt`,`updatedAt`) SELECT `_metadataId`,`canonicalTrailId`,`detailLevel`,`createdAt`,`retrievedAt`,`updatedAt` FROM `table_trail_metadata`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_metadata`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_metadata` RENAME TO `table_trail_metadata`");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail_stats_activity` (`_statsActivityId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `activityId` INTEGER NOT NULL DEFAULT -1, `canonicalTrailId` INTEGER NOT NULL, `difficulty` INTEGER NOT NULL, `durationInMinutes` REAL NOT NULL, `seasonStartMonth` INTEGER NOT NULL, `seasonEndMonth` INTEGER NOT NULL, `rating` REAL NOT NULL, `visitorUsage` INTEGER NOT NULL)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_trail_stats_activity` (`_statsActivityId`,`canonicalTrailId`,`difficulty`,`durationInMinutes`,`seasonStartMonth`,`seasonEndMonth`,`rating`,`visitorUsage`) SELECT `_statsActivityId`,`canonicalTrailId`,`difficulty`,`durationInMinutes`,`seasonStartMonth`,`seasonEndMonth`,`rating`,`visitorUsage` FROM `table_trail_stats_activity`");
                p2j.K(ofuVar, "DROP TABLE `table_trail_stats_activity`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail_stats_activity` RENAME TO `table_trail_stats_activity`");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_trail` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, `expirationId` INTEGER, `coordinateId` INTEGER, `profilePhotoId` INTEGER, `mapId` INTEGER, `algoliaObjectId` TEXT, `algoliaQueryId` TEXT, `name` TEXT, `overview` TEXT, `description` TEXT, `rating` TEXT, `difficulty` TEXT, `length` TEXT, `slug` TEXT, `routeTypeIdentifier` TEXT)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_trail` (`_rowId`,`_canonicalTrailId`,`expirationId`,`coordinateId`,`profilePhotoId`,`mapId`,`algoliaObjectId`,`algoliaQueryId`,`name`,`overview`,`description`,`rating`,`difficulty`,`length`,`slug`,`routeTypeIdentifier`) SELECT `_rowId`,`_canonicalTrailId`,`expirationId`,`coordinateId`,`profilePhotoId`,`mapId`,`algoliaObjectId`,`algoliaQueryId`,`name`,`overview`,`description`,`rating`,`difficulty`,`length`,`slug`,`routeTypeIdentifier` FROM `table_trail`");
                p2j.K(ofuVar, "DROP TABLE `table_trail`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_trail` RENAME TO `table_trail`");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 5:
                h18.q(ofuVar, ofuVar, "DROP TABLE `table_park_alert`", ofuVar, "DROP TABLE `table_park_fee`");
                p2j.K(ofuVar, "DROP TABLE `table_park_guides`");
                p2j.K(ofuVar, "DROP TABLE `table_park_link`");
                p2j.K(ofuVar, "DROP TABLE `table_park_titles`");
                p2j.K(ofuVar, "DROP TABLE `table_join_parkfee_to_parklink`");
                p2j.K(ofuVar, "DROP TABLE `table_join_park_to_photo`");
                p2j.K(ofuVar, "ALTER TABLE `table_park` ADD COLUMN `schemaVersion` INTEGER NOT NULL DEFAULT 1");
                p2j.K(ofuVar, "ALTER TABLE `table_park` ADD COLUMN `parkPageContentJsonString` TEXT DEFAULT NULL");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_alerts_page` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `expirationId` INTEGER, `schemaVersion` INTEGER NOT NULL, `parkAlertsPageContentJsonString` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_visitor_info_page` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `expirationId` INTEGER, `resourceType` TEXT, `schemaVersion` INTEGER NOT NULL, `parkVisitorInfoContentJsonString` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_gallery_photos` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `canonicalPhotoId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_top_sight_photos` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `canonicalTopSightId` INTEGER NOT NULL, `topSightName` TEXT NOT NULL, `canonicalPhotoId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_expiration` (`_expirationId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timeCreatedMsFromUnixEpoch` INTEGER, `timeUpdatedMsFromUnixEpoch` INTEGER, `expiryInSeconds` INTEGER)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_expiration` (`_expirationId`,`timeCreatedMsFromUnixEpoch`,`expiryInSeconds`) SELECT `_expirationId`,`timeCreated`,`expiryInSeconds` FROM `table_expiration`");
                p2j.K(ofuVar, "DROP TABLE `table_expiration`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_expiration` RENAME TO `table_expiration`");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_park` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `_canonicalParkId` INTEGER NOT NULL, `slug` TEXT, `expirationId` INTEGER, `schemaVersion` INTEGER NOT NULL DEFAULT 1, `parkPageContentJsonString` TEXT)");
                p2j.K(ofuVar, "INSERT INTO `_new_table_park` (`_rowId`,`_canonicalParkId`,`slug`,`expirationId`) SELECT `_rowId`,`_canonicalParkId`,`slug`,`expirationId` FROM `table_park`");
                p2j.K(ofuVar, "DROP TABLE `table_park`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_park` RENAME TO `table_park`");
                ((ka8) cp2Var).d(ofuVar);
                break;
            case 6:
                ofuVar.getClass();
                p2j.K(ofuVar, "DROP TABLE `table_join_park_to_trailpopular`");
                ((ka8) cp2Var).d(ofuVar);
                break;
            default:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `_new_table_condition_report` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestampMillis` INTEGER, `geoServiceId` INTEGER, `source` TEXT, `sourceId` INTEGER, `userId` INTEGER, `mapRemoteId` INTEGER, `trailId` INTEGER, `expiresAtMillis` INTEGER, `reportedByType` TEXT)", ofuVar, "INSERT INTO `_new_table_condition_report` (`_rowId`,`uid`,`latitude`,`longitude`,`timestampMillis`) SELECT `_rowId`,`uid`,`latitude`,`longitude`,`timestampMillis` FROM `table_condition_report`");
                p2j.K(ofuVar, "DROP TABLE `table_condition_report`");
                p2j.K(ofuVar, "ALTER TABLE `_new_table_condition_report` RENAME TO `table_condition_report`");
                ((mr5) cp2Var).d(ofuVar);
                break;
        }
    }
}
