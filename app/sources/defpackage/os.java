package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class os extends r3l {
    public final /* synthetic */ byte c;
    public final ofy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os(ofy ofyVar, byte b) {
        super(93, 94);
        this.c = b;
        ofyVar.getClass();
        switch (b) {
            case 1:
                super(102, 103);
                this.d = ofyVar;
                break;
            case 2:
                super(80, 81);
                this.d = ofyVar;
                break;
            case 3:
                super(81, 82);
                this.d = ofyVar;
                break;
            case 4:
                super(95, 96);
                this.d = ofyVar;
                break;
            case 5:
                super(96, 97);
                this.d = ofyVar;
                break;
            case 6:
                super(91, 92);
                this.d = ofyVar;
                break;
            case 7:
                super(82, 83);
                this.d = ofyVar;
                break;
            case 8:
                super(94, 95);
                this.d = ofyVar;
                break;
            case 9:
                super(83, 84);
                this.d = ofyVar;
                break;
            case 10:
                super(86, 87);
                this.d = ofyVar;
                break;
            case 11:
                super(90, 91);
                this.d = ofyVar;
                break;
            case 12:
                super(87, 88);
                this.d = ofyVar;
                break;
            default:
                this.d = ofyVar;
                break;
        }
    }

    public static void c(q0e q0eVar) {
        q0eVar.g("\n                    CREATE TABLE IF NOT EXISTS `table_reviews` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, \n                        `canonical_id` INTEGER, \n                        `canonical_trail_id` INTEGER NOT NULL, \n                        `created_at` TEXT NOT NULL, \n                        `updated_at` TEXT, \n                        `user_remote_id` INTEGER, \n                        `comment` TEXT, \n                        `comment_original` TEXT, \n                        `comment_locale` TEXT, \n                        `date` TEXT NOT NULL, \n                        `rating` INTEGER NOT NULL, \n                        `difficulty` INTEGER, \n                        `is_first_review` INTEGER NOT NULL, \n                        `trail_name` TEXT NOT NULL, \n                        `review_activity_type_name` TEXT, \n                        `review_activity_type_uid` TEXT, \n                        `associated_recording_remote_id` INTEGER, \n                        `associated_recording_slug` TEXT, \n                        `associated_recording_name` TEXT, \n                        `associated_recording_content_privacy` TEXT)\n                    ");
        q0eVar.g(ndx.c("\n                    CREATE UNIQUE INDEX IF NOT EXISTS `index_table_reviews_canonical_id` \n                    ON `table_reviews` (`canonical_id`)\n                "));
        q0eVar.g(ndx.c("\n                    CREATE INDEX IF NOT EXISTS `index_table_reviews_canonical_trail_id_user_remote_id` \n                    ON `table_reviews` (`canonical_trail_id`, `user_remote_id`)\n                "));
        q0eVar.g("\n                    CREATE TABLE IF NOT EXISTS `table_review_sync_state` (`review_local_id` INTEGER NOT NULL, \n                    `review_canonical_id` INTEGER,\n                    `is_marked_for_sync` INTEGER NOT NULL, \n                    `is_marked_for_deletion` INTEGER NOT NULL,\n                    PRIMARY KEY(`review_local_id`), \n                    FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE , \n                    FOREIGN KEY(`review_canonical_id`) REFERENCES `table_reviews`(`canonical_id`) ON UPDATE CASCADE ON DELETE CASCADE )\n                    ");
        q0eVar.g("\n                    CREATE TABLE IF NOT EXISTS `table_review_obstacles` (`review_local_id` INTEGER NOT NULL,\n                    `name` TEXT NOT NULL,\n                    `obstacle_uid` TEXT NOT NULL,\n                    PRIMARY KEY(`review_local_id`, `obstacle_uid`)\n                    FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )\n                    ");
        q0eVar.g("\n                    CREATE TABLE IF NOT EXISTS `table_review_replies` (\n                    `review_local_id` INTEGER NOT NULL,\n                    `reply_canonical_id` INTEGER NOT NULL,\n                    `comment` TEXT NOT NULL,\n                    `comment_original` TEXT NOT NULL, \n                    `comment_lang` TEXT NOT NULL,\n                    `created` TEXT NOT NULL,\n                    PRIMARY KEY(`review_local_id`, `reply_canonical_id`)\n                    FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )\n                    ");
    }

    @Override // defpackage.r3l
    public final void a(q0e q0eVar) {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        Object fctVar4;
        Object fctVar5;
        Object fctVar6;
        Object fctVar7;
        Object fctVar8;
        Object fctVar9;
        Object fctVar10;
        Object fctVar11;
        Object fctVar12;
        Object fctVar13;
        Object fctVar14;
        Object fctVar15;
        byte b = this.c;
        ofy ofyVar = this.d;
        switch (b) {
            case 0:
                q0eVar.getClass();
                try {
                    ect ectVar = gct.c;
                    q0eVar.g("ALTER TABLE line_segments ADD COLUMN is_free_draw INTEGER DEFAULT 0;");
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    tfj.k(ofyVar.a(), "AddIsFreeDrawColumnToLineSegmentsTable", "Failure with migration, unable to add new is_free_draw column to line_segments", thB, null, null, 24);
                }
                break;
            case 1:
                q0eVar.getClass();
                try {
                    ect ectVar3 = gct.c;
                    q0eVar.g("ALTER TABLE lines ADD COLUMN is_linked_to_next_segment INTEGER DEFAULT 0;");
                    fctVar2 = Unit.a;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar2 = new fct(th2);
                }
                Throwable thB2 = gct.b(fctVar2);
                if (thB2 != null) {
                    tfj.k(ofyVar.a(), "AddIsLinkedToNextSegmentColumnToLinesTable", "Failure with migration, unable to add new is_linked_to_next_segment column to lines", thB2, null, null, 24);
                }
                break;
            case 2:
                q0eVar.getClass();
                try {
                    ect ectVar5 = gct.c;
                    new xis(ofyVar).a(q0eVar);
                    q0eVar.g("ALTER TABLE userlists ADD COLUMN ownerId INTEGER NOT NULL DEFAULT 0;");
                    fctVar3 = Unit.a;
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                Throwable thB3 = gct.b(fctVar3);
                if (thB3 != null) {
                    tfj.k(ofyVar.a(), "AddOwnerIdColumnToUserListsTableMigration", "Problem migrating userlists table, running destructive migration", thB3, null, null, 24);
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `userlists` (\n    `_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `remote_id` INTEGER NOT NULL,\n    `created_at` TEXT,\n    `updated_at` TEXT,\n    `user_id` INTEGER NOT NULL,\n    `name` TEXT NOT NULL,\n    `description` TEXT,\n    `type` TEXT NOT NULL,\n    `needs_reorder` INTEGER NOT NULL,\n    `sort_order` INTEGER,\n    `privacy_level` TEXT NOT NULL,\n    `isCollaborative` INTEGER NOT NULL,\n    `isMarkedForSync` INTEGER NOT NULL,\n    `isMarkedForDeletion` INTEGER NOT NULL,\n    `ownerId` INTEGER NOT NULL DEFAULT 0\n)           ");
                } else {
                    try {
                        q0eVar.g("UPDATE sync_status_overall\nSET timestamp = 0\nWHERE type = 'lists';");
                        Unit unit = Unit.a;
                    } catch (Throwable unused) {
                        ect ectVar7 = gct.c;
                        return;
                    }
                }
                break;
            case 3:
                q0eVar.getClass();
                try {
                    ect ectVar8 = gct.c;
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN stateName TEXT");
                    q0eVar.g("ALTER TABLE SearchHistoryItem ADD COLUMN countryName TEXT");
                    fctVar4 = Unit.a;
                } catch (Throwable th4) {
                    ect ectVar9 = gct.c;
                    fctVar4 = new fct(th4);
                }
                Throwable thB4 = gct.b(fctVar4);
                if (thB4 != null) {
                    tfj.k(ofyVar.a(), "AddStateCountryColumnToSearchHistoryMigration", "Problem migrating SearchHistoryItem table", thB4, null, null, 24);
                }
                break;
            case 4:
                q0eVar.getClass();
                try {
                    ect ectVar10 = gct.c;
                    q0eVar.g(ndx.c("\n        CREATE TABLE IF NOT EXISTS `table_community_ratings` (\n        `local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n        `canonical_trail_id` INTEGER NOT NULL,\n        `created_at` TEXT NOT NULL,\n        `updated_at` TEXT,\n        `displayDifficulty` TEXT NOT NULL,\n        `averageDifficultyPercentage` REAL NOT NULL,\n        `easy_count` INTEGER NOT NULL,\n        `easy_percentage` REAL NOT NULL,\n        `moderate_count` INTEGER NOT NULL,\n        `moderate_percentage` REAL NOT NULL,\n        `hard_count` INTEGER NOT NULL,\n        `hard_percentage` REAL NOT NULL,\n        `strenuous_count` INTEGER NOT NULL,\n        `strenuous_percentage` REAL NOT NULL\n    );\n        "));
                    q0eVar.g(ndx.c("\n        CREATE UNIQUE INDEX IF NOT EXISTS `index_table_community_ratings_canonical_trail_id` \n        ON `table_community_ratings` (`canonical_trail_id`);\n        "));
                    fctVar5 = Unit.a;
                } catch (Throwable th5) {
                    ect ectVar11 = gct.c;
                    fctVar5 = new fct(th5);
                }
                Throwable thB5 = gct.b(fctVar5);
                if (thB5 != null) {
                    tfj.k(ofyVar.a(), "CommunityRatingMigration", "Failure migrating community ratings to Room.", thB5, null, null, 24);
                }
                break;
            case 5:
                q0eVar.getClass();
                try {
                    ect ectVar12 = gct.c;
                    q0eVar.g(ndx.c("\n                CREATE TABLE IF NOT EXISTS `ReviewDifficultyReason` (\n                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                `reviewLocalId` INTEGER NOT NULL,\n                `difficultyReasonUid` TEXT NOT NULL);\n            "));
                    q0eVar.g(ndx.c("\n                CREATE INDEX IF NOT EXISTS `index_ReviewDifficultyReason_reviewLocalId_difficultyReasonUid`\n                ON `ReviewDifficultyReason` (`reviewLocalId`, `difficultyReasonUid`);\n            "));
                    fctVar6 = Unit.a;
                } catch (Throwable th6) {
                    ect ectVar13 = gct.c;
                    fctVar6 = new fct(th6);
                }
                Throwable thB6 = gct.b(fctVar6);
                if (thB6 != null) {
                    tfj.k(ofyVar.a(), "DifficultyReasonMigration", "Failure creating difficulty reason table", thB6, null, null, 24);
                }
                break;
            case 6:
                q0eVar.getClass();
                try {
                    ect ectVar14 = gct.c;
                    c(q0eVar);
                    q0eVar.g("\n                        INSERT or REPLACE INTO `table_reviews` (\n                        `local_id`, `canonical_id`, `canonical_trail_id`, `created_at`, `updated_at`, \n                        `user_remote_id`, `comment`, `comment_original`, `comment_locale`, `date`,\n                        `rating`, `difficulty`, `is_first_review`, `trail_name`, \n                        `associated_recording_remote_id`, `associated_recording_content_privacy`)\n                        SELECT \n                        `_id`, `remote_id`, `trail_id`, `created_at`, `updated_at`,\n                        `user_id`, `comment`, `comment_original`, `comment_lang`, `date`, \n                        `rating`, `difficulty`, `is_first_review`, `trail_name`, \n                        `associated_recording_remote_id`, `associated_recording_content_privacy`\n                        FROM `reviews`\n                    ");
                    q0eVar.g("\n            UPDATE `table_reviews`\n            SET\n            `associated_recording_slug` =\n                (\n                    SELECT \n                    `slug`\n                    FROM maps\n                    WHERE maps.`remote_id` = table_reviews.`associated_recording_remote_id`\n                    AND maps.`slug` IS NOT NULL\n                )\n            WHERE EXISTS (SELECT * FROM maps WHERE maps.`remote_id` = table_reviews.`associated_recording_remote_id`)\n        ");
                    q0eVar.g("\n            UPDATE `table_reviews`\n            SET\n            `associated_recording_name` =\n                (\n                    SELECT \n                    `name`\n                    FROM maps\n                    WHERE maps.`remote_id` = table_reviews.`associated_recording_remote_id`\n                    AND maps.`name` IS NOT NULL\n                )\n            WHERE EXISTS (SELECT * FROM maps WHERE maps.`remote_id` = table_reviews.`associated_recording_remote_id`)\n        ");
                    q0eVar.g("\n            UPDATE `table_reviews`\n            SET\n            `review_activity_type_name` =\n                (\n                    SELECT \n                    `name`\n                    FROM trail_activities INNER JOIN reviews ON reviews.activity_id = trail_activities.id\n                    WHERE table_reviews.local_id = reviews._id\n                )\n        ");
                    q0eVar.g("\n            UPDATE `table_reviews`\n            SET\n            `review_activity_type_uid` =\n                (\n                    SELECT \n                    `uid`\n                    FROM trail_activities INNER JOIN reviews ON reviews.activity_id = trail_activities.id\n                    WHERE table_reviews.local_id = reviews._id\n                )\n        ");
                    q0eVar.g("\n                        INSERT or REPLACE INTO table_review_sync_state (\n                        `review_local_id`,\n                        `review_canonical_id`,\n                        `is_marked_for_sync`,\n                        `is_marked_for_deletion`)\n                        SELECT \n                        `_id`,\n                        `remote_id`,\n                        `isMarkedForSync`,\n                        `isMarkedForDeletion`\n                        FROM reviews\n                    ");
                    q0eVar.g("\n                        INSERT or REPLACE INTO `table_review_obstacles` (\n                        `review_local_id`,\n                        `name`,\n                        `obstacle_uid`)\n                        SELECT \n                        `reviewLocalId`,\n                        `name`,\n                        `uid`\n                        FROM ReviewObstacle INNER JOIN trail_attributes\n                        ON ReviewObstacle.`trailAttributeId` = trail_attributes.`_id`\n                    ");
                    q0eVar.g("DROP TABLE IF EXISTS `reviews`");
                    q0eVar.g("DROP TABLE IF EXISTS `ReviewObstacle`");
                    q0eVar.g("DROP TABLE IF EXISTS `ReviewReply`");
                    fctVar7 = Unit.a;
                } catch (Throwable th7) {
                    ect ectVar15 = gct.c;
                    fctVar7 = new fct(th7);
                }
                Throwable thB7 = gct.b(fctVar7);
                if (thB7 != null) {
                    tfj.k(ofyVar.a(), "ReviewRoomMigration", "Failure migrating reviews to Room.", thB7, null, null, 24);
                    try {
                        q0eVar.g("DROP TABLE IF EXISTS `reviews`");
                        q0eVar.g("DROP TABLE IF EXISTS `ReviewObstacle`");
                        q0eVar.g("DROP TABLE IF EXISTS `ReviewReply`");
                        c(q0eVar);
                        fctVar8 = Unit.a;
                    } catch (Throwable th8) {
                        ect ectVar16 = gct.c;
                        fctVar8 = new fct(th8);
                    }
                    Throwable thB8 = gct.b(fctVar8);
                    if (thB8 != null) {
                        tfj.k(ofyVar.a(), "ReviewRoomMigration", "Destructive migration failed!!!", thB8, null, null, 24);
                    }
                }
                break;
            case 7:
                q0eVar.getClass();
                try {
                    ect ectVar17 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN do_not_delete INTEGER DEFAULT 0");
                    fctVar9 = Unit.a;
                } catch (Throwable th9) {
                    ect ectVar18 = gct.c;
                    fctVar9 = new fct(th9);
                }
                Throwable thB9 = gct.b(fctVar9);
                if (thB9 != null) {
                    tfj.k(ofyVar.a(), "MapDoNotDeleteMigration", "Migration failure adding do_not_delete to table maps", thB9, null, null, 24);
                }
                break;
            case 8:
                q0eVar.getClass();
                try {
                    ect ectVar19 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN attribution STRING NULL");
                    fctVar10 = Unit.a;
                } catch (Throwable th10) {
                    ect ectVar20 = gct.c;
                    fctVar10 = new fct(th10);
                }
                Throwable thB10 = gct.b(fctVar10);
                if (thB10 != null) {
                    tfj.k(ofyVar.a(), "MapImportAttributionMigration", "Migration failure adding column attribution to table maps", thB10, null, null, 24);
                }
                break;
            case 9:
                q0eVar.getClass();
                try {
                    ect ectVar21 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN navigator_do_not_delete INTEGER DEFAULT 0");
                    fctVar11 = Unit.a;
                } catch (Throwable th11) {
                    ect ectVar22 = gct.c;
                    fctVar11 = new fct(th11);
                }
                Throwable thB11 = gct.b(fctVar11);
                if (thB11 != null) {
                    tfj.k(ofyVar.a(), "MapDoNotDeleteMigration", "Migration failure adding navigator_do_not_delete to table maps", thB11, null, null, 24);
                }
                break;
            case 10:
                q0eVar.getClass();
                try {
                    ect ectVar23 = gct.c;
                    q0eVar.g("ALTER TABLE maps ADD COLUMN rating_reason_uids INTEGER DEFAULT 0");
                    fctVar12 = Unit.a;
                } catch (Throwable th12) {
                    ect ectVar24 = gct.c;
                    fctVar12 = new fct(th12);
                }
                Throwable thB12 = gct.b(fctVar12);
                if (thB12 != null) {
                    tfj.k(ofyVar.a(), "MapRatingReasonUidsMigration", "Migration failure adding rating_reason_uids to table maps", thB12, null, null, 24);
                }
                break;
            case 11:
                q0eVar.getClass();
                try {
                    ect ectVar25 = gct.c;
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `ReviewRatingReason` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `ratingReasonUid` TEXT NOT NULL)");
                    q0eVar.g("CREATE INDEX IF NOT EXISTS `index_ReviewRatingReason_reviewLocalId_ratingReasonUid` ON `ReviewRatingReason` (`reviewLocalId`, `ratingReasonUid`)");
                    fctVar13 = Unit.a;
                } catch (Throwable th13) {
                    ect ectVar26 = gct.c;
                    fctVar13 = new fct(th13);
                }
                Throwable thB13 = gct.b(fctVar13);
                if (thB13 != null) {
                    tfj.k(ofyVar.a(), "ReviewConditionsMigration", "Migration failure adding table ReviewRatingReason", thB13, null, null, 24);
                }
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS `ReviewParkingCondition` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `parkingConditionUid` TEXT NOT NULL)");
                    q0eVar.g("CREATE INDEX IF NOT EXISTS `index_ReviewRatingReason_reviewLocalId_parkingConditionUid` ON `ReviewParkingCondition` (`reviewLocalId`, `parkingConditionUid`)");
                    fctVar14 = Unit.a;
                } catch (Throwable th14) {
                    ect ectVar27 = gct.c;
                    fctVar14 = new fct(th14);
                }
                Throwable thB14 = gct.b(fctVar14);
                if (thB14 != null) {
                    tfj.k(ofyVar.a(), "ReviewConditionsMigration", "Migration failure adding table ReviewParkingCondition", thB14, null, null, 24);
                }
                break;
            default:
                q0eVar.getClass();
                try {
                    ect ectVar28 = gct.c;
                    q0eVar.g("ALTER TABLE trails ADD COLUMN hide_summary INTEGER DEFAULT 0");
                    q0eVar.g("ALTER TABLE trails ADD COLUMN review_summary STRING NULL");
                    fctVar15 = Unit.a;
                } catch (Throwable th15) {
                    ect ectVar29 = gct.c;
                    fctVar15 = new fct(th15);
                }
                Throwable thB15 = gct.b(fctVar15);
                if (thB15 != null) {
                    tfj.k(ofyVar.a(), "ReviewSummaryMigration", "Migration failure adding review summary to table trails", thB15, null, null, 24);
                }
                break;
        }
    }
}
