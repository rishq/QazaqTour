package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ht10 extends r3l {
    public final ofy c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ht10(int i, int i2, ofy ofyVar) {
        super(i, i2);
        ofyVar.getClass();
        this.c = ofyVar;
    }

    @Override // defpackage.r3l
    public void a(q0e q0eVar) {
        Object fctVar;
        boolean z;
        Object fctVar2;
        Object fctVar3;
        Object fctVar4;
        Object fctVar5;
        Object fctVar6;
        Object fctVar7;
        q0eVar.getClass();
        ofy ofyVar = this.c;
        tfj tfjVarA = ofyVar.a();
        int i = this.a;
        byte b = this.b;
        tfj.b(tfjVarA, "UserDatabase", d6e.l("BaseMigration - onUpgrade - ", i, b, " to "), null, 12);
        y.a("AreasTable", "   upgrading table areas");
        if (i < 3) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS areas (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, name STRING, description STRING, type INTEGER, location_id INTEGER, bounds_id INTEGER, points_data STRING, perimeter INTEGER, area INTEGER, group_id INTEGER,map_id INTEGER, layer_uid TEXT, is_marked_for_modification INTEGER DEFAULT 0);");
            } catch (Exception e) {
                y.i("AreasTable", "AreasTable.onUpgrade exception", e);
            }
        }
        if (i > 3 && i < 12) {
            try {
                nie.F(q0eVar, "ALTER TABLE areas ADD layer_uid TEXT");
                nie.F(q0eVar, "ALTER TABLE areas ADD is_marked_for_modification INTEGER DEFAULT 0");
            } catch (Exception e2) {
                y.i("AreasTable", "AreasTable.onUpgrade exception", e2);
            }
        }
        y.a("BoundsTable", "   upgrading table bounds");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS bounds (_id INTEGER PRIMARY KEY, created_at TEXT, updated_at TEXT, latitude_top_left DOUBLE, latitude_top_left_sin_rad DOUBLE, latitude_top_left_cos_rad DOUBLE, longitude_top_left DOUBLE, longitude_top_left_sin_rad DOUBLE, longitude_top_left_cos_rad DOUBLE, latitude_bottom_right DOUBLE, latitude_bottom_right_sin_rad DOUBLE, latitude_bottom_right_cos_rad DOUBLE, longitude_bottom_right DOUBLE, longitude_bottom_right_sin_rad DOUBLE, longitude_bottom_right_cos_rad DOUBLE);");
            } catch (Exception e3) {
                y.i("BoundsTable", "BoundsTable.onUpgrade exception", e3);
            }
        }
        y.a("LineGeoStatsTable", "   upgrading table line_geo_stats");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS line_geo_stats (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, map_id INTEGER, distance_total DOUBLE, elevation_gain INTEGER, elevation_loss INTEGER, elevation_min INTEGER, elevation_max INTEGER, elevation_start INTEGER, elevation_end INTEGER, speed_max DOUBLE, speed_average DOUBLE, time_moving INTEGER, time_total INTEGER, time_start INTEGER, time_end INTEGER);");
            } catch (Exception e4) {
                y.i("LineGeoStatsTable", "LineGeoStatsTable.onUpgrade exception", e4);
            }
        }
        if (i < 36) {
            nie.F(q0eVar, "ALTER TABLE line_geo_stats ADD calories DOUBLE NULL");
        }
        if (i < 60) {
            nie.F(q0eVar, "ALTER TABLE line_geo_stats ADD elevation_gain_legacy INTEGER");
        }
        y.a("LineSegmentsTable", "   upgrading table line_segments");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS line_segments (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, map_id INTEGER, line_id INTEGER, type STRING, location_id INTEGER, bounds_id INTEGER, line_geo_stats_id INTEGER, polyline_id INTEGER);");
            } catch (Exception e5) {
                y.i("LineSegmentsTable", "LineSegmentsTable.onUpgrade exception", e5);
            }
        }
        if (i < 38) {
            nie.F(q0eVar, "ALTER TABLE line_segments ADD COLUMN cell_coverage TEXT");
        }
        if (i < 39) {
            nie.F(q0eVar, "ALTER TABLE line_segments ADD COLUMN sequence_num INTEGER NULL");
        }
        if (i < 94) {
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
        }
        y.a("LinesTable", "   upgrading table lines");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS lines (_id INTEGER PRIMARY KEY AUTOINCREMENT, remote_id INTEGER, created_at TEXT, updated_at TEXT, map_id INTEGER, type STRING, name STRING, description STRING, rating INTEGER, location_id INTEGER, bounds_id INTEGER, line_geo_stats_id INTEGER, activity_id INTEGER, trail_id INTEGER, is_linked_to_next_segment INTEGER DEFAULT 0);");
            } catch (Exception e6) {
                y.i("LinesTable", "LinesTable.onUpgrade exception", e6);
            }
        }
        if (i < 17) {
            nie.F(q0eVar, "ALTER TABLE lines ADD COLUMN sequenceNum INTEGER NULL");
        }
        if (i < 23) {
            nie.F(q0eVar, "ALTER TABLE lines ADD COLUMN color STRING NULL");
        }
        y.a("LocationsTable", "   upgrading table locations");
        if (i <= 1) {
            nie.F(q0eVar, "ALTER TABLE locations ADD map_id INTEGER");
        }
        if (i <= 17) {
            nie.F(q0eVar, "ALTER TABLE locations ADD region_name TEXT");
            nie.F(q0eVar, "ALTER TABLE locations ADD country_name TEXT");
        }
        if (i <= 23) {
            nie.F(q0eVar, "ALTER TABLE locations ADD city_id NUMBER NULL");
        }
        y.a("MapMarkersTable", "   upgrading table map_markers");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS map_markers (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, name STRING, description STRING, type STRING, location_id INTEGER, photo_id INTEGER, map_id INTEGER, name_original STRING, name_lang STRING, description_original STRING, description_lang STRING, waypoint_category_id INTEGER, content_privacy STRING, is_global INTEGER);");
            } catch (Exception e7) {
                y.i("MapMarkersTable", "MapMarkersTable.onUpgrade exception", e7);
            }
        }
        if (i < 29) {
            nie.F(q0eVar, "ALTER TABLE map_markers ADD show_title INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE map_markers ADD isMarkedForSync INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE map_markers ADD isMarkedForDeletion INTEGER DEFAULT 0");
        }
        if (i < 36) {
            nie.F(q0eVar, "ALTER TABLE map_markers ADD sort_order INTEGER DEFAULT 0");
        }
        if (i <= 42) {
            nie.F(q0eVar, "ALTER TABLE map_markers ADD COLUMN name_source STRING NULL");
            nie.F(q0eVar, "ALTER TABLE map_markers ADD COLUMN description_source STRING NULL");
        }
        if (i <= 66 && b >= 67) {
            String strM = nat.M("map_markers", "name_original");
            String strM2 = nat.M("map_markers", "name_lang");
            String strM3 = nat.M("map_markers", "description_original");
            String strM4 = nat.M("map_markers", "description_lang");
            try {
                q0eVar.g(strM);
                q0eVar.g(strM2);
                q0eVar.g(strM3);
                q0eVar.g(strM4);
                q0eVar.g("UPDATE map_markers SET name_original = CASE WHEN name_source IS NULL THEN name ELSE name_source END");
                q0eVar.g("UPDATE map_markers SET description_original = CASE WHEN description_source IS NULL THEN description ELSE description_source END");
            } catch (SQLiteException e8) {
                y.i("MapMarkersTable", "SQL error, being ignored", e8);
            }
        }
        y.a("MapPhotosTable", "   upgrading table map_photos");
        if (i < 6) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS map_photos (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, title STRING, description STRING, location_id INTEGER, user_id INTEGER,map_id INTEGER,remote_outer_id INTEGER,local_path TEXT,like_count INTEGER,upload_attempt_count INTEGER DEFAULT 0);");
            } catch (Exception e9) {
                y.i("MapPhotosTable", "MapPhotosTable.onUpgrade exception", e9);
            }
        }
        if (i > 1 && i < 11) {
            nie.F(q0eVar, "ALTER TABLE map_photos ADD upload_attempt_count INTEGER DEFAULT 0");
        }
        if (i < 50) {
            nie.F(q0eVar, "ALTER TABLE map_photos ADD isMarkedForDeletion INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE map_photos ADD isMarkedForSync INTEGER DEFAULT 0");
        }
        y.a("MapsTable", "   upgrading table maps");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS maps (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, type STRING, slug STRING, name STRING, description STRING, user_id INTEGER, location_id INTEGER, bounds_id INTEGER, trail_id INTEGER, is_marked_for_deletion INTEGER DEFAULT 0, is_marked_for_modification INTEGER DEFAULT 0, original_map_remote_id INTEGER DEFAULT 0, is_private INTEGER DEFAULT 0, description_source STRING NULL, photo_count INTEGER NOT NULL DEFAULT 0, privacy_level STRING, profile_photo_id INTEGER NOT NULL DEFAULT 0, do_not_delete INTEGER DEFAULT 0, navigator_do_not_delete INTEGER DEFAULT 0);");
            } catch (Exception e10) {
                y.i("MapsTable", "MapsTable.onUpgrade exception", e10);
            }
        } else if (i < 7) {
            nie.F(q0eVar, "ALTER TABLE maps ADD is_marked_for_deletion INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE maps ADD is_marked_for_modification INTEGER DEFAULT 0");
        }
        if (i > 1 && i < 12) {
            nie.F(q0eVar, "ALTER TABLE maps ADD original_map_remote_id INTEGER DEFAULT 0");
        }
        if (i < 22) {
            nie.F(q0eVar, "ALTER TABLE maps ADD is_private INTEGER DEFAULT 0");
        }
        if (i <= 30) {
            nie.F(q0eVar, "ALTER TABLE maps ADD detail_level INTEGER DEFAULT 0");
        }
        if (i <= 35) {
            nie.F(q0eVar, "ALTER TABLE maps ADD splits_json TEXT");
        }
        if (i <= 39) {
            nie.F(q0eVar, "ALTER TABLE maps ADD rating INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE maps ADD activity_id INTEGER NULL");
        }
        if (i <= 40) {
            nie.F(q0eVar, "ALTER TABLE maps ADD review_comment TEXT");
        }
        if (i <= 41) {
            nie.F(q0eVar, "ALTER TABLE maps ADD description_source STRING");
        }
        if (i <= 42) {
            nie.F(q0eVar, "ALTER TABLE maps ADD data_uid TEXT NOT NULL DEFAULT('PLACEHOLDER')");
        }
        if (i <= 47) {
            nie.F(q0eVar, "ALTER TABLE maps ADD summary_stats_json TEXT");
        }
        if (i <= 53) {
            nie.F(q0eVar, "ALTER TABLE maps ADD photo_count INTEGER NOT NULL DEFAULT 0");
        }
        if (i <= 58) {
            nie.F(q0eVar, "ALTER TABLE maps ADD privacy_level STRING");
        }
        if (i <= 64 && b >= 65) {
            nie.F(q0eVar, "ALTER TABLE maps ADD profile_photo_id INTEGER NOT NULL DEFAULT 0");
        }
        if (i <= 71 && b >= 72) {
            new f1t(ofyVar).a(q0eVar);
        }
        if (i <= 82 && b >= 83) {
            try {
                ect ectVar3 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN do_not_delete INTEGER DEFAULT 0");
                fctVar7 = Unit.a;
            } catch (Throwable th2) {
                ect ectVar4 = gct.c;
                fctVar7 = new fct(th2);
            }
            Throwable thB2 = gct.b(fctVar7);
            if (thB2 != null) {
                tfj.k(ofyVar.a(), "MapDoNotDeleteMigration", "Migration failure adding do_not_delete to table maps", thB2, null, null, 24);
            }
        }
        if (i <= 83 && b >= 84) {
            try {
                ect ectVar5 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN navigator_do_not_delete INTEGER DEFAULT 0");
                fctVar6 = Unit.a;
            } catch (Throwable th3) {
                ect ectVar6 = gct.c;
                fctVar6 = new fct(th3);
            }
            Throwable thB3 = gct.b(fctVar6);
            if (thB3 != null) {
                tfj.k(ofyVar.a(), "MapDoNotDeleteMigration", "Migration failure adding navigator_do_not_delete to table maps", thB3, null, null, 24);
            }
        }
        if (i <= 85 && b >= 86) {
            try {
                ect ectVar7 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN rating_reason_uids INTEGER DEFAULT 0");
                fctVar5 = Unit.a;
            } catch (Throwable th4) {
                ect ectVar8 = gct.c;
                fctVar5 = new fct(th4);
            }
            Throwable thB4 = gct.b(fctVar5);
            if (thB4 != null) {
                tfj.k(ofyVar.a(), "MapRatingReasonUidsMigration", "Migration failure adding rating_reason_uids to table maps", thB4, null, null, 24);
            }
        }
        if (i <= 88 && b >= 89) {
            try {
                ect ectVar9 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN difficulty INTEGER DEFAULT 0");
                fctVar4 = Unit.a;
            } catch (Throwable th5) {
                ect ectVar10 = gct.c;
                fctVar4 = new fct(th5);
            }
            Throwable thB5 = gct.b(fctVar4);
            if (thB5 != null) {
                tfj.k(ofyVar.a(), "MapDifficultyMigration", "Migration failure adding column difficulty to table maps", thB5, null, null, 24);
            }
        }
        if (i <= 89 && b >= 90) {
            try {
                ect ectVar11 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN parking_condition_uids STRING NULL");
                fctVar3 = Unit.a;
            } catch (Throwable th6) {
                ect ectVar12 = gct.c;
                fctVar3 = new fct(th6);
            }
            Throwable thB6 = gct.b(fctVar3);
            if (thB6 != null) {
                tfj.k(ofyVar.a(), "MapParkingConditionUidMigration", "Migration failure adding column parking_condition_uids to table maps", thB6, null, null, 24);
            }
        }
        if (i <= 94 && b >= 95) {
            try {
                ect ectVar13 = gct.c;
                q0eVar.g("ALTER TABLE maps ADD COLUMN attribution STRING NULL");
                fctVar2 = Unit.a;
            } catch (Throwable th7) {
                ect ectVar14 = gct.c;
                fctVar2 = new fct(th7);
            }
            Throwable thB7 = gct.b(fctVar2);
            if (thB7 != null) {
                tfj.k(ofyVar.a(), "MapImportAttributionMigration", "Migration failure adding column attribution to table maps", thB7, null, null, 24);
            }
        }
        y.a("PolylinesTable", "   upgrading table polylines");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS polylines (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, points_data STRING, elevation_data STRING, ndimensional_data STRING, map_id INTEGER);");
            } catch (Exception e11) {
                y.i("PolylinesTable", "PolylinesTable.onUpgrade exception", e11);
            }
        }
        boolean z2 = this.d;
        y.a("ReviewsTable", "   upgrading table reviews");
        if (z2) {
            y.a("ReviewsTable", "Not running legacy migration for reviews, this table is already room-managed and has been created with its latest schema version.");
        } else {
            if (i < 10) {
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS reviews (_id INTEGER PRIMARY KEY, remote_id INTEGER, created_at TEXT, updated_at TEXT, trail_id INTEGER, user_id INTEGER, comment TEXT, date TEXT, rating INTEGER, activity_id INTEGER, length STRING, duration STRING, conditions INTEGER, weather INTEGER, difficulty INTEGER, visitor_usage INTEGER, comment_original STRING, is_first_review INTEGER NOT NULL DEFAULT 0, trail_name STRING, comment_lang STRING);");
                } catch (Exception e12) {
                    y.i("ReviewsTable", "ReviewsTable.onUpgrade exception", e12);
                }
            }
            if (i <= 14) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN isMarkedForSync INTEGER NOT NULL DEFAULT 0");
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN isMarkedForDeletion INTEGER NOT NULL DEFAULT 0");
            }
            if (i <= 41) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN associated_recording_remote_id INTEGER NULL");
            }
            if (i <= 42) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN comment_source TEXT NULL");
            }
            if (i <= 51) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN is_first_review INTEGER NOT NULL DEFAULT 0");
            }
            if (i <= 54) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN trail_name TEXT NULL");
            }
            if (i <= 67 && b >= 68) {
                String strM5 = nat.M("reviews", "comment_original");
                String strM6 = nat.M("reviews", "comment_lang");
                try {
                    q0eVar.g(strM5);
                    q0eVar.g(strM6);
                    q0eVar.g("UPDATE reviews SET comment_original = CASE WHEN comment_source IS NULL THEN comment ELSE comment_source END");
                } catch (SQLiteException e13) {
                    y.i("ReviewsTable", "SQL error, being ignored", e13);
                }
            }
            if (i <= 72 && b >= 73) {
                nie.F(q0eVar, "ALTER TABLE reviews ADD COLUMN associated_recording_content_privacy TEXT NULL");
            }
        }
        y.a("SyncStatusIndividualTable", "   upgrading table sync_status_individual");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS sync_status_individual (_id INTEGER PRIMARY KEY, type STRING NOT NULL, elapsed_realtime INTEGER NOT NULL, item_ref_id INTEGER NOT NULL);");
                q0eVar.g("CREATE UNIQUE INDEX if not exists idx_sync_stat_indiv_type_item on sync_status_individual(type, item_ref_id)");
            } catch (Exception e14) {
                y.i("SyncStatusIndividualTable", "SyncStatusIndividualTable.onUpgrade exception", e14);
            }
        }
        y.a("SyncStatusOverallTable", "   upgrading table sync_status_overall");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS sync_status_overall (_id INTEGER PRIMARY KEY, user_id INTEGER NOT NULL, type STRING NOT NULL, timestamp INTEGER NOT NULL);");
                q0eVar.g("CREATE UNIQUE INDEX if not exists idx_sync_stat_over_uid_type on sync_status_overall(user_id, type)");
            } catch (Exception e15) {
                y.i("SyncStatusOverallTable", "SyncStatusOverallTable.onUpgrade exception", e15);
            }
        }
        y.a("TileLayerDownloadsTable", "   upgrading table tile_layer_downloads");
        if (i < 3) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS tile_layer_downloads (_id INTEGER PRIMARY KEY, area_remote_id INTEGER, status INTEGER, error_code INTEGER);");
            } catch (Exception e16) {
                y.i("TileLayerDownloadsTable", "TileLayerDownloadsTable.onUpgrade exception", e16);
            }
        }
        if (i == 2) {
            try {
                y.a("TileLayerDownloadsTable", "TileLayerDownload alterMapId: replacing map localId by remoteId");
                q0eVar.g("UPDATE tile_layer_downloads SET map_id=(SELECT maps.remote_id FROM maps WHERE maps._id=tile_layer_downloads.map_id)");
            } catch (Exception e17) {
                y.i("TileLayerDownloadsTable", "TileLayerDownloadsTable.onUpgrade exception", e17);
            }
        }
        if (i > 3 && i < 12) {
            try {
                ghj.S(q0eVar);
                nie.F(q0eVar, "ALTER TABLE tile_layer_downloads ADD area_remote_id INTEGER");
                q0eVar.g("DELETE FROM tile_layer_downloads");
                q0eVar.g("DELETE FROM tile_layer_downloads");
                q0eVar.g("CREATE TEMPORARY TABLE tile_layer_downloads_copy(_id INTEGER PRIMARY KEY, area_remote_id INTEGER, status INTEGER, error_code INTEGER);");
                q0eVar.g("INSERT INTO tile_layer_downloads_copy SELECT _id, area_remote_id, status, error_code FROM tile_layer_downloads");
                q0eVar.g("DROP TABLE tile_layer_downloads");
                q0eVar.g("CREATE TABLE IF NOT EXISTS tile_layer_downloads (_id INTEGER PRIMARY KEY, area_remote_id INTEGER, status INTEGER, error_code INTEGER);");
                q0eVar.g("INSERT INTO tile_layer_downloads SELECT _id, area_remote_id, status, error_code FROM tile_layer_downloads_copy");
                q0eVar.g("DROP TABLE tile_layer_downloads_copy");
            } catch (Exception e18) {
                y.i("TileLayerDownloadsTable", "TileLayerDownloadsTable.onUpgrade exception", e18);
            }
        }
        y.a("TiMapsTable", "   upgrading table ti_maps");
        if (i < 3) {
            try {
                Cursor cursorR = q0eVar.r("PRAGMA table_info('ti_maps')", null);
                int columnIndex = cursorR.getColumnIndex("name");
                while (true) {
                    if (!cursorR.moveToNext()) {
                        z = false;
                        break;
                    } else if ("verified_map_id".equalsIgnoreCase(cursorR.getString(columnIndex))) {
                        z = true;
                        break;
                    }
                }
                if (!cursorR.isClosed()) {
                    cursorR.close();
                }
                if (!z) {
                    nie.F(q0eVar, "ALTER TABLE ti_maps ADD verified_map_id INTEGER");
                }
            } catch (Exception e19) {
                y.i("TiMapsTable", "TiMapsTable.onUpgrade exception", e19);
            }
        }
        y.a("TrackPointsTable", "   upgrading table trackpoints");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS trackpoints (_id INTEGER PRIMARY KEY, map_id INTEGER NOT NULL, track_id INTEGER NOT NULL, segment_id INTEGER NOT NULL, lat INTEGER, lng INTEGER, time INTEGER, systemtime INTEGER, elevation FLOAT, accuracy FLOAT, speed FLOAT, bearing FLOAT );");
                q0eVar.g("CREATE INDEX idx_trkpts_mapid on trackpoints(map_id)");
                q0eVar.g("CREATE INDEX idx_trkpts_trkid on trackpoints(track_id)");
                q0eVar.g("CREATE INDEX idx_trkpts_trksegid on trackpoints(track_id, segment_id)");
            } catch (Exception e20) {
                y.i("TrackPointsTable", "TrackPointsTable.onUpgrade exception", e20);
            }
        }
        if (i < 37) {
            nie.F(q0eVar, "ALTER TABLE trackpoints ADD COLUMN connectivity TEXT");
        }
        y.a("TrailCheckinsTable", "   upgrading table trail_checkins");
        if (i < 2) {
            try {
                nie.F(q0eVar, "CREATE TABLE IF NOT EXISTS trail_checkins (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, trail_id INTEGER, user_id INTEGER);");
            } catch (Exception e21) {
                y.i("TrailCheckinsTable", "TrailCheckinsTable.onUpgrade exception", e21);
            }
        }
        if (i < 16) {
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN device_id TEXT NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN latitude NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN longitude NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN accuracy NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN carrier TEXT NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN service NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN internet NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN wifi NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN isMarkedForSync INTEGER NOT NULL DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE trail_checkins ADD COLUMN isMarkedForDeletion INTEGER NOT NULL DEFAULT 0");
        }
        if (i < 19) {
            nie.F(q0eVar, "UPDATE trail_checkins SET isMarkedForSync = 1");
        }
        boolean z3 = this.d;
        y.a("TrailPhotosTable", "   upgrading table trail_photos");
        if (z3) {
            y.a("TrailPhotosTable", "Not running legacy migration for trail_photos, this table is already room-managed and has been created with its latest schema version.");
        } else {
            if (i < 6) {
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS trail_photos (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, title STRING, description STRING, location_id INTEGER, user_id INTEGER,trail_id INTEGER,local_path TEXT,like_count INTEGER,upload_attempt_count INTEGER DEFAULT 0);");
                } catch (Exception e22) {
                    y.i("TrailPhotosTable", "TrailPhotosTable.onUpgrade exception", e22);
                }
            }
            if (i > 1 && i < 11) {
                try {
                    nie.F(q0eVar, "ALTER TABLE trail_photos ADD upload_attempt_count INTEGER DEFAULT 0");
                } catch (Exception e23) {
                    y.i("TrailPhotosTable", "TrailPhotosTable.onUpgrade exception", e23);
                }
            }
            if (i < 20) {
                try {
                    nie.F(q0eVar, "ALTER TABLE trail_photos ADD isMarkedForDeletion INTEGER DEFAULT 0");
                    nie.F(q0eVar, "ALTER TABLE trail_photos ADD isMarkedForSync INTEGER DEFAULT 0");
                } catch (Exception e24) {
                    y.i("TrailPhotosTable", "TrailPhotosTable.onUpgrade - Failed to add sync column", e24);
                }
            }
            if (i <= 68 && b >= 69) {
                try {
                    y.a("TrailPhotosTable", "migrating trail photos to ROOM trail_photos");
                    q0eVar.g("CREATE TABLE IF NOT EXISTS trail_photo_lookup_table (trail_local_id INTEGER NOT NULL, photo_local_id INTEGER NOT NULL, PRIMARY KEY (trail_local_id, photo_local_id));");
                    q0eVar.g("ALTER TABLE trail_photos RENAME TO trail_photos_migration");
                    q0eVar.g("CREATE TABLE trail_photos (id INTEGER PRIMARY KEY NOT NULL, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, title TEXT, description TEXT, location_id INTEGER DEFAULT 0, user_local_id INTEGER DEFAULT 0, local_path TEXT, like_count INTEGER DEFAULT 0, upload_attempt_count INTEGER DEFAULT 0, is_marked_for_sync INTEGER DEFAULT 0, is_marked_for_deletion INTEGER DEFAULT 0);");
                    q0eVar.g("INSERT INTO trail_photos (id, remote_id, created_at, updated_at, title, description, location_id, user_local_id, local_path, like_count, upload_attempt_count, is_marked_for_deletion, is_marked_for_sync) SELECT _id, remote_id, created_at, updated_at, title, description, location_id, user_id, local_path, like_count, upload_attempt_count, isMarkedForDeletion, isMarkedForSync FROM trail_photos_migration WHERE trail_photos_migration.trail_id IS NOT NULL;");
                    q0eVar.g("DROP TABLE IF EXISTS trail_photos_migration");
                } catch (Exception e25) {
                    y.b("TrailPhotosTable", "TrailPhotosTable.onUpgrade - Failed to migrate to Room", e25);
                    q0eVar.g("CREATE TABLE IF NOT EXISTS trail_photo_lookup_table (trail_local_id INTEGER NOT NULL, photo_local_id INTEGER NOT NULL, PRIMARY KEY (trail_local_id, photo_local_id));");
                    q0eVar.g("DROP TABLE IF EXISTS trail_photos");
                    q0eVar.g("DROP TABLE IF EXISTS trail_photos_migration");
                    q0eVar.g("CREATE TABLE trail_photos (id INTEGER PRIMARY KEY NOT NULL, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, title TEXT, description TEXT, location_id INTEGER DEFAULT 0, user_local_id INTEGER DEFAULT 0, local_path TEXT, like_count INTEGER DEFAULT 0, upload_attempt_count INTEGER DEFAULT 0, is_marked_for_sync INTEGER DEFAULT 0, is_marked_for_deletion INTEGER DEFAULT 0);");
                }
            }
        }
        y.a("TrailsTable", "   upgrading table trails");
        int i2 = 1;
        if (i > 1) {
            if (i < 4) {
                try {
                    nie.F(q0eVar, "ALTER TABLE trails ADD slug TEXT");
                } catch (Exception unused) {
                }
            }
            i2 = 1;
        }
        if (i > i2 && i < 10) {
            try {
                nie.F(q0eVar, "UPDATE trails SET json_comp=NULL");
            } catch (Exception e26) {
                y.b("TrailsTable", "Error upgrading trail table", e26);
            }
        }
        if (i <= 23) {
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_TYPE STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_COUNTRY_ID INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_STATE_ID INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_CITY_ID INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_AREA_ID INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_AREA_NAME STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_SLUG STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_MAP_URL STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_POPULARITY NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_TRAIL_COUNT INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_REVIEW_COUNT INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_PHOTO_COUNT INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_TRACK_COUNT INTEGER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_LATITUDE NUMBER NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN PARK_AREA_LONGITUDE NUMBER NULL");
        }
        if (i <= 29) {
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN trail_details STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN weather STRING NULL");
        }
        if (i <= 30) {
            nie.F(q0eVar, "ALTER TABLE trails ADD detail_level INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN trail_counts STRING NULL");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN ratings_breakdown STRING NULL");
        }
        if (i <= 43) {
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN default_map_remote_id INTEGER NULL");
        }
        if (i <= 45) {
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN retrieved_at STRING NULL");
        }
        if (i <= 87 && b >= 88) {
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN hide_summary INTEGER DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE trails ADD COLUMN review_summary STRING NULL");
        }
        y.a("UserLikesTable", "   upgrading table likes");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS likes (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, type STRING, resource_remote_id INTEGER, user_id INTEGER);");
            } catch (Exception e27) {
                y.i("UserLikesTable", "UserLikesTable.onUpgrade exception", e27);
            }
        }
        boolean z4 = this.d;
        y.a("UserListsTable", "   upgrading table userlists");
        if (z4) {
            y.a("UserListsTable", "Not running legacy migration for userlists, this table is already room-managed and has been created with its latest schema version.");
        } else {
            if (i < 2) {
                try {
                    q0eVar.g("CREATE TABLE IF NOT EXISTS userlists (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, user_id INTEGER NOT NULL, name STRING NOT NULL, description STRING, type STRING NOT NULL,privacy STRING NOT NULL,privacy_level STRING, isCollaborative INTEGER NOT NULL DEFAULT 0);");
                } catch (Exception e28) {
                    y.i("UserListsTable", "UserListsTable.onUpgrade exception", e28);
                }
            } else if (i <= 7) {
                try {
                    q0eVar.g("DROP INDEX IF EXISTS idx_userlists_uid_name");
                } catch (Exception e29) {
                    y.i("UserListsTable", "UserListsTable.onUpgrade exception", e29);
                }
            }
            if (i <= 14) {
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN isMarkedForSync INTEGER NOT NULL DEFAULT 0");
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN isMarkedForDeletion INTEGER NOT NULL DEFAULT 0");
            }
            if (i <= 26) {
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN needs_reorder INTEGER NOT NULL DEFAULT 0");
            }
            if (i <= 27) {
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN sort_order INTEGER NULL DEFAULT 0");
            }
            if (i <= 55) {
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN privacy STRING");
            }
            if (i <= 58) {
                nie.F(q0eVar, "ALTER TABLE userlists ADD COLUMN privacy_level STRING");
            }
            if (i <= 70 && b >= 71) {
                new j1t(ofyVar).a(q0eVar);
            }
            if (i <= 78 && b >= 79) {
                new ns(ofyVar).a(q0eVar);
            }
        }
        y.a("UserListItemsTable", "   upgrading table userlistitems");
        if (i < 2) {
            try {
                q0eVar.g("CREATE TABLE IF NOT EXISTS userlistitems (_id INTEGER PRIMARY KEY, remote_id INTEGER NOT NULL, created_at TEXT, updated_at TEXT, list_id INTEGER NOT NULL, item_ref_id STRING NOT NULL, type STRING NOT NULL);");
                q0eVar.g("CREATE UNIQUE INDEX idx_userlistitems_lid_itemrefid_type on userlistitems(list_id, item_ref_id, type)");
            } catch (Exception e30) {
                y.i("UserListItemsTable", "UserListItemsTable.onUpgrade exception", e30);
            }
        }
        if (i < 14) {
            nie.F(q0eVar, "ALTER TABLE userlistitems ADD COLUMN trail_remote_id INTEGER NULL");
        }
        if (i <= 14) {
            nie.F(q0eVar, "ALTER TABLE userlistitems ADD COLUMN isMarkedForSync INTEGER NOT NULL DEFAULT 0");
            nie.F(q0eVar, "ALTER TABLE userlistitems ADD COLUMN isMarkedForDeletion INTEGER NOT NULL DEFAULT 0");
        }
        if (i <= 25) {
            nie.F(q0eVar, "ALTER TABLE userlistitems ADD COLUMN sort_order INTEGER NOT NULL DEFAULT 0");
        }
        egj.V(q0eVar, i, b, ofyVar);
        if (i <= 31) {
            nie.F(q0eVar, "CREATE TABLE IF NOT EXISTS countries_metadata (_id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, iso_code TEXT UNIQUE)");
        }
        if (i < 33) {
            nie.F(q0eVar, "ALTER TABLE trail_attributes ADD COLUMN active NUMBER DEFAULT(1)");
        }
        if (i < 51) {
            nie.F(q0eVar, "ALTER TABLE trail_attributes ADD COLUMN sort_order NUMBER DEFAULT(0)");
        }
        if (i <= 99 && b >= 100) {
            new jb8((byte) 28).a(q0eVar);
        }
        if (i <= 45) {
            nie.F(q0eVar, "ALTER TABLE trail_geo_stats ADD duration_minutes INTEGER NULL");
        }
    }
}
