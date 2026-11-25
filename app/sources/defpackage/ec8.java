package defpackage;

import ch.qos.logback.core.joran.action.Action;
import com.alltrails.infra.db.database.content.DatabaseContent_Impl;
import com.alltrails.infra.db.database.liveshare.LiveShareDatabase_Impl;
import com.alltrails.infra.db.database.logging.DatabaseLogging_Impl;
import com.alltrails.infra.db.database.user.UserDatabase_Impl;
import com.alltrails.infra.db.database.usercontent.DatabaseUserContent_Impl;
import com.alltrails.infra.map.data.offline.DatabaseDownloadStatus_Impl;
import com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache_Impl;
import com.alltrails.infra.map.data.offline.legacy.MapboxDatabase_Impl;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.mapbox.common.HttpHeaders;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ec8 extends mkg {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ bvt e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(DatabaseContent_Impl databaseContent_Impl) {
        super(54, "b8b6052838c494ccbc8dc81f1b2f3d58", "5bbbeb5adf6b942f16f431a72e8dd562");
        this.e = databaseContent_Impl;
    }

    private final evt h(ofu ofuVar) {
        ofuVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("areaId", new o5y(1, 1, "areaId", "INTEGER", null, true));
        linkedHashMap.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap.put("mapboxDownloadRegionKey", new o5y(0, 1, "mapboxDownloadRegionKey", "TEXT", null, true));
        linkedHashMap.put("areaBoundaryGeometry", new o5y(0, 1, "areaBoundaryGeometry", "TEXT", "''", true));
        linkedHashMap.put("mapResolutionCategory", new o5y(0, 1, "mapResolutionCategory", "TEXT", "'Zoom0to16'", true));
        r5y r5yVar = new r5y("table_area", linkedHashMap, h18.n(linkedHashMap, "layer", new o5y(0, 1, "layer", "TEXT", "'alltrailsv2_vector'", true)), new LinkedHashSet());
        r5y r5yVarP = scj.P(ofuVar, "table_area");
        if (!r5yVar.equals(r5yVarP)) {
            return new evt((byte) 0, n830.f("table_area(com.alltrails.infra.db.database.content.table.area.EntityArea).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarP), false);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap2.put("canonical_landmark_lens_poi_id", new o5y(0, 1, "canonical_landmark_lens_poi_id", "INTEGER", null, true));
        linkedHashMap2.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap2.put("subType", new o5y(0, 1, "subType", "TEXT", null, true));
        linkedHashMap2.put("typeLabel", new o5y(0, 1, "typeLabel", "TEXT", null, false));
        linkedHashMap2.put("popularity", new o5y(0, 1, "popularity", "REAL", null, false));
        linkedHashMap2.put("hasProfilePhoto", new o5y(0, 1, "hasProfilePhoto", "INTEGER", "true", true));
        linkedHashMap2.put("category", new o5y(0, 1, "category", "TEXT", null, false));
        linkedHashMap2.put("locationLabel", new o5y(0, 1, "locationLabel", "TEXT", null, false));
        linkedHashMap2.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
        linkedHashMap2.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
        LinkedHashSet linkedHashSetN = h18.n(linkedHashMap2, "altitude", new o5y(0, 1, "altitude", "REAL", null, true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new q5y("index_table_landmark_lens_poi_canonical_landmark_lens_poi_id", true, a.c("canonical_landmark_lens_poi_id"), a.c("ASC")));
        linkedHashSet.add(new q5y("index_table_landmark_lens_poi_latitude", false, a.c("latitude"), a.c("ASC")));
        linkedHashSet.add(new q5y("index_table_landmark_lens_poi_longitude", false, a.c("longitude"), a.c("ASC")));
        r5y r5yVar2 = new r5y("table_landmark_lens_poi", linkedHashMap2, linkedHashSetN, linkedHashSet);
        r5y r5yVarP2 = scj.P(ofuVar, "table_landmark_lens_poi");
        if (!r5yVar2.equals(r5yVarP2)) {
            return new evt((byte) 0, n830.f("table_landmark_lens_poi(com.alltrails.infra.db.database.content.table.landmarklens.EntityLandmarkLensPoi).\n Expected:\n", r5yVar2, "\n Found:\n", r5yVarP2), false);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap3.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap3.put("northeast_latitude", new o5y(0, 1, "northeast_latitude", "REAL", null, true));
        linkedHashMap3.put("northeast_longitude", new o5y(0, 1, "northeast_longitude", "REAL", null, true));
        linkedHashMap3.put("southwest_latitude", new o5y(0, 1, "southwest_latitude", "REAL", null, true));
        linkedHashMap3.put("southwest_longitude", new o5y(0, 1, "southwest_longitude", "REAL", null, true));
        linkedHashMap3.put("trigger", new o5y(0, 1, "trigger", "TEXT", null, false));
        linkedHashMap3.put("size_bytes", new o5y(0, 1, "size_bytes", "INTEGER", null, false));
        LinkedHashSet linkedHashSetN2 = h18.n(linkedHashMap3, "download_completed_at", new o5y(0, 1, "download_completed_at", "INTEGER", null, false));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new q5y("index_table_landmark_lens_download__rowId", true, a.c("_rowId"), a.c("ASC")));
        linkedHashSet2.add(new q5y("index_table_landmark_lens_download_name", false, a.c("name"), a.c("ASC")));
        r5y r5yVar3 = new r5y("table_landmark_lens_download", linkedHashMap3, linkedHashSetN2, linkedHashSet2);
        r5y r5yVarP3 = scj.P(ofuVar, "table_landmark_lens_download");
        if (!r5yVar3.equals(r5yVarP3)) {
            return new evt((byte) 0, n830.f("table_landmark_lens_download(com.alltrails.infra.db.database.content.table.landmarklens.EntityLandmarkLensDownload).\n Expected:\n", r5yVar3, "\n Found:\n", r5yVarP3), false);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap4.put("zoom", new o5y(0, 1, "zoom", "REAL", null, true));
        linkedHashMap4.put("x", new o5y(0, 1, "x", "REAL", null, true));
        linkedHashMap4.put("y", new o5y(0, 1, "y", "REAL", null, true));
        LinkedHashSet linkedHashSetN3 = h18.n(linkedHashMap4, "source", new o5y(0, 1, "source", "TEXT", null, true));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new q5y("index_table_dem_tile_download__rowId", true, a.c("_rowId"), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_table_dem_tile_download_zoom", false, a.c("zoom"), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_table_dem_tile_download_x", false, a.c("x"), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_table_dem_tile_download_y", false, a.c("y"), a.c("ASC")));
        r5y r5yVar4 = new r5y("table_dem_tile_download", linkedHashMap4, linkedHashSetN3, linkedHashSet3);
        r5y r5yVarP4 = scj.P(ofuVar, "table_dem_tile_download");
        if (!r5yVar4.equals(r5yVarP4)) {
            return new evt((byte) 0, n830.f("table_dem_tile_download(com.alltrails.infra.db.database.content.table.landmarklens.EntityDEMTileDownload).\n Expected:\n", r5yVar4, "\n Found:\n", r5yVarP4), false);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("download_id", new o5y(1, 1, "download_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN4 = h18.n(linkedHashMap5, "dem_tile_id", new o5y(2, 1, "dem_tile_id", "INTEGER", null, true));
        linkedHashSetN4.add(new p5y("table_landmark_lens_download", "CASCADE", "NO ACTION", a.c("download_id"), a.c("_rowId")));
        linkedHashSetN4.add(new p5y("table_dem_tile_download", "CASCADE", "NO ACTION", a.c("dem_tile_id"), a.c("_rowId")));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new q5y("index_table_landmark_lens_join_dem_tile_download_id", false, a.c("download_id"), a.c("ASC")));
        linkedHashSet4.add(new q5y("index_table_landmark_lens_join_dem_tile_dem_tile_id", false, a.c("dem_tile_id"), a.c("ASC")));
        r5y r5yVar5 = new r5y("table_landmark_lens_join_dem_tile", linkedHashMap5, linkedHashSetN4, linkedHashSet4);
        r5y r5yVarP5 = scj.P(ofuVar, "table_landmark_lens_join_dem_tile");
        if (!r5yVar5.equals(r5yVarP5)) {
            return new evt((byte) 0, n830.f("table_landmark_lens_join_dem_tile(com.alltrails.infra.db.database.content.table.landmarklens.EntityLandmarkLensJoinDEMTile).\n Expected:\n", r5yVar5, "\n Found:\n", r5yVarP5), false);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("download_id", new o5y(1, 1, "download_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN5 = h18.n(linkedHashMap6, "poi_id", new o5y(2, 1, "poi_id", "INTEGER", null, true));
        linkedHashSetN5.add(new p5y("table_landmark_lens_download", "CASCADE", "NO ACTION", a.c("download_id"), a.c("_rowId")));
        linkedHashSetN5.add(new p5y("table_landmark_lens_poi", "CASCADE", "NO ACTION", a.c("poi_id"), a.c("_rowId")));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new q5y("index_table_landmark_lens_join_poi_download_id", false, a.c("download_id"), a.c("ASC")));
        linkedHashSet5.add(new q5y("index_table_landmark_lens_join_poi_poi_id", false, a.c("poi_id"), a.c("ASC")));
        r5y r5yVar6 = new r5y("table_landmark_lens_join_poi", linkedHashMap6, linkedHashSetN5, linkedHashSet5);
        r5y r5yVarP6 = scj.P(ofuVar, "table_landmark_lens_join_poi");
        if (!r5yVar6.equals(r5yVarP6)) {
            return new evt((byte) 0, n830.f("table_landmark_lens_join_poi(com.alltrails.infra.db.database.content.table.landmarklens.EntityLandmarkLensJoinPoi).\n Expected:\n", r5yVar6, "\n Found:\n", r5yVarP6), false);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap7.put("canonical_id", new o5y(0, 1, "canonical_id", "INTEGER", null, false));
        linkedHashMap7.put("default_name", new o5y(0, 1, "default_name", "TEXT", null, false));
        linkedHashMap7.put("image_file_name", new o5y(0, 1, "image_file_name", "TEXT", null, true));
        linkedHashMap7.put("image_file_name_compressed", new o5y(0, 1, "image_file_name_compressed", "TEXT", null, false));
        linkedHashMap7.put("datetime_millis", new o5y(0, 1, "datetime_millis", "INTEGER", null, false));
        linkedHashMap7.put("trail_id", new o5y(0, 1, "trail_id", "INTEGER", null, false));
        linkedHashMap7.put("name", new o5y(0, 1, "name", "TEXT", null, false));
        linkedHashMap7.put("rating", new o5y(0, 1, "rating", "REAL", null, false));
        linkedHashMap7.put("difficulty", new o5y(0, 1, "difficulty", "INTEGER", null, false));
        linkedHashMap7.put("distance_meters", new o5y(0, 1, "distance_meters", "REAL", null, false));
        linkedHashMap7.put("latitude", new o5y(0, 1, "latitude", "REAL", null, false));
        linkedHashMap7.put("longitude", new o5y(0, 1, "longitude", "REAL", null, false));
        linkedHashMap7.put("elevation", new o5y(0, 1, "elevation", "REAL", null, false));
        linkedHashMap7.put("created_at_millis", new o5y(0, 1, "created_at_millis", "INTEGER", null, false));
        LinkedHashSet linkedHashSetN6 = h18.n(linkedHashMap7, "status", new o5y(0, 1, "status", "TEXT", null, false));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new q5y("index_table_observation_canonical_id", true, a.c("canonical_id"), a.c("ASC")));
        r5y r5yVar7 = new r5y("table_observation", linkedHashMap7, linkedHashSetN6, linkedHashSet6);
        r5y r5yVarP7 = scj.P(ofuVar, "table_observation");
        if (!r5yVar7.equals(r5yVarP7)) {
            return new evt((byte) 0, n830.f("table_observation(com.alltrails.infra.db.database.content.table.observation.EntityObservation).\n Expected:\n", r5yVar7, "\n Found:\n", r5yVarP7), false);
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap8.put("canonical_suggestion_id", new o5y(0, 1, "canonical_suggestion_id", "INTEGER", null, false));
        linkedHashMap8.put("observation_local_id", new o5y(0, 1, "observation_local_id", "INTEGER", null, true));
        linkedHashMap8.put("probability", new o5y(0, 1, "probability", "REAL", null, true));
        linkedHashMap8.put("display_name", new o5y(0, 1, "display_name", "TEXT", null, true));
        linkedHashMap8.put("sub_title", new o5y(0, 1, "sub_title", "TEXT", null, false));
        linkedHashMap8.put(ContentType.Text.TYPE, new o5y(0, 1, ContentType.Text.TYPE, "TEXT", null, false));
        linkedHashMap8.put("citation", new o5y(0, 1, "citation", "TEXT", null, false));
        linkedHashMap8.put("citation_source", new o5y(0, 1, "citation_source", "TEXT", null, false));
        linkedHashMap8.put("family", new o5y(0, 1, "family", "TEXT", null, false));
        linkedHashMap8.put("genus", new o5y(0, 1, "genus", "TEXT", null, false));
        linkedHashMap8.put(LinkHeader.Parameters.Title, new o5y(0, 1, LinkHeader.Parameters.Title, "TEXT", null, false));
        linkedHashMap8.put("description", new o5y(0, 1, "description", "TEXT", null, false));
        LinkedHashSet linkedHashSetN7 = h18.n(linkedHashMap8, "descriptionInRequestedLanguage", new o5y(0, 1, "descriptionInRequestedLanguage", "INTEGER", null, false));
        linkedHashSetN7.add(new p5y("table_observation", "CASCADE", "CASCADE", a.c("observation_local_id"), a.c("local_id")));
        r5y r5yVar8 = new r5y("table_observation_suggestion", linkedHashMap8, linkedHashSetN7, new LinkedHashSet());
        r5y r5yVarP8 = scj.P(ofuVar, "table_observation_suggestion");
        if (!r5yVar8.equals(r5yVarP8)) {
            return new evt((byte) 0, n830.f("table_observation_suggestion(com.alltrails.infra.db.database.content.table.observation.EntityObservationSuggestion).\n Expected:\n", r5yVar8, "\n Found:\n", r5yVarP8), false);
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap9.put("observation_suggestion_local_id", new o5y(0, 1, "observation_suggestion_local_id", "INTEGER", null, true));
        linkedHashMap9.put(RtspHeaders.Values.URL, new o5y(0, 1, RtspHeaders.Values.URL, "TEXT", null, true));
        linkedHashMap9.put("citation", new o5y(0, 1, "citation", "TEXT", null, false));
        LinkedHashSet linkedHashSetN8 = h18.n(linkedHashMap9, "citation_source", new o5y(0, 1, "citation_source", "TEXT", null, false));
        linkedHashSetN8.add(new p5y("table_observation_suggestion", "CASCADE", "CASCADE", a.c("observation_suggestion_local_id"), a.c("local_id")));
        r5y r5yVar9 = new r5y("table_observation_suggestion_image", linkedHashMap9, linkedHashSetN8, new LinkedHashSet());
        r5y r5yVarP9 = scj.P(ofuVar, "table_observation_suggestion_image");
        if (!r5yVar9.equals(r5yVarP9)) {
            return new evt((byte) 0, n830.f("table_observation_suggestion_image(com.alltrails.infra.db.database.content.table.observation.EntityObservationSuggestionImage).\n Expected:\n", r5yVar9, "\n Found:\n", r5yVarP9), false);
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap10.put("sightings", new o5y(0, 1, "sightings", "INTEGER", "0", true));
        r5y r5yVar10 = new r5y("table_observation_stats", linkedHashMap10, h18.n(linkedHashMap10, "species", new o5y(0, 1, "species", "INTEGER", "0", true)), new LinkedHashSet());
        r5y r5yVarP10 = scj.P(ofuVar, "table_observation_stats");
        if (!r5yVar10.equals(r5yVarP10)) {
            return new evt((byte) 0, n830.f("table_observation_stats(com.alltrails.infra.db.database.content.table.observation.EntityObservationStats).\n Expected:\n", r5yVar10, "\n Found:\n", r5yVarP10), false);
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap11.put("_canonicalParkId", new o5y(0, 1, "_canonicalParkId", "INTEGER", null, true));
        linkedHashMap11.put("slug", new o5y(0, 1, "slug", "TEXT", null, false));
        linkedHashMap11.put("expirationId", new o5y(0, 1, "expirationId", "INTEGER", null, false));
        linkedHashMap11.put("schemaVersion", new o5y(0, 1, "schemaVersion", "INTEGER", "1", true));
        r5y r5yVar11 = new r5y("table_park", linkedHashMap11, h18.n(linkedHashMap11, "parkPageContentJsonString", new o5y(0, 1, "parkPageContentJsonString", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP11 = scj.P(ofuVar, "table_park");
        if (!r5yVar11.equals(r5yVarP11)) {
            return new evt((byte) 0, n830.f("table_park(com.alltrails.infra.db.database.content.table.park.EntityPark).\n Expected:\n", r5yVar11, "\n Found:\n", r5yVarP11), false);
        }
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap12.put("canonicalParkId", new o5y(0, 1, "canonicalParkId", "INTEGER", null, true));
        linkedHashMap12.put("expirationId", new o5y(0, 1, "expirationId", "INTEGER", null, false));
        linkedHashMap12.put("schemaVersion", new o5y(0, 1, "schemaVersion", "INTEGER", null, true));
        r5y r5yVar12 = new r5y("table_park_alerts_page", linkedHashMap12, h18.n(linkedHashMap12, "parkAlertsPageContentJsonString", new o5y(0, 1, "parkAlertsPageContentJsonString", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP12 = scj.P(ofuVar, "table_park_alerts_page");
        if (!r5yVar12.equals(r5yVarP12)) {
            return new evt((byte) 0, n830.f("table_park_alerts_page(com.alltrails.infra.db.database.content.table.park.EntityParkAlertsPage).\n Expected:\n", r5yVar12, "\n Found:\n", r5yVarP12), false);
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap13.put("canonicalParkId", new o5y(0, 1, "canonicalParkId", "INTEGER", null, true));
        linkedHashMap13.put("expirationId", new o5y(0, 1, "expirationId", "INTEGER", null, false));
        linkedHashMap13.put("resourceType", new o5y(0, 1, "resourceType", "TEXT", null, false));
        linkedHashMap13.put("schemaVersion", new o5y(0, 1, "schemaVersion", "INTEGER", null, true));
        r5y r5yVar13 = new r5y("table_park_visitor_info_page", linkedHashMap13, h18.n(linkedHashMap13, "parkVisitorInfoContentJsonString", new o5y(0, 1, "parkVisitorInfoContentJsonString", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP13 = scj.P(ofuVar, "table_park_visitor_info_page");
        if (!r5yVar13.equals(r5yVarP13)) {
            return new evt((byte) 0, n830.f("table_park_visitor_info_page(com.alltrails.infra.db.database.content.table.park.EntityParkVisitorInfoPage).\n Expected:\n", r5yVar13, "\n Found:\n", r5yVarP13), false);
        }
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap14.put("canonicalParkId", new o5y(0, 1, "canonicalParkId", "INTEGER", null, true));
        r5y r5yVar14 = new r5y("table_park_gallery_photos", linkedHashMap14, h18.n(linkedHashMap14, "canonicalPhotoId", new o5y(0, 1, "canonicalPhotoId", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP14 = scj.P(ofuVar, "table_park_gallery_photos");
        if (!r5yVar14.equals(r5yVarP14)) {
            return new evt((byte) 0, n830.f("table_park_gallery_photos(com.alltrails.infra.db.database.content.table.park.EntityParkGalleryPhoto).\n Expected:\n", r5yVar14, "\n Found:\n", r5yVarP14), false);
        }
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap15.put("canonicalParkId", new o5y(0, 1, "canonicalParkId", "INTEGER", null, true));
        linkedHashMap15.put("canonicalTopSightId", new o5y(0, 1, "canonicalTopSightId", "INTEGER", null, true));
        linkedHashMap15.put("topSightName", new o5y(0, 1, "topSightName", "TEXT", null, true));
        r5y r5yVar15 = new r5y("table_park_top_sight_photos", linkedHashMap15, h18.n(linkedHashMap15, "canonicalPhotoId", new o5y(0, 1, "canonicalPhotoId", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP15 = scj.P(ofuVar, "table_park_top_sight_photos");
        if (!r5yVar15.equals(r5yVarP15)) {
            return new evt((byte) 0, n830.f("table_park_top_sight_photos(com.alltrails.infra.db.database.content.table.park.EntityParkTopSightPhoto).\n Expected:\n", r5yVar15, "\n Found:\n", r5yVarP15), false);
        }
        LinkedHashMap linkedHashMap16 = new LinkedHashMap();
        linkedHashMap16.put("park_canonical_id", new o5y(1, 1, "park_canonical_id", "INTEGER", null, true));
        linkedHashMap16.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap16.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
        linkedHashMap16.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
        linkedHashMap16.put("radius", new o5y(0, 1, "radius", "REAL", null, true));
        r5y r5yVar16 = new r5y("table_park_bounds", linkedHashMap16, h18.n(linkedHashMap16, "asset_name", new o5y(0, 1, "asset_name", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP16 = scj.P(ofuVar, "table_park_bounds");
        if (!r5yVar16.equals(r5yVarP16)) {
            return new evt((byte) 0, n830.f("table_park_bounds(com.alltrails.infra.db.database.content.table.park.passport.EntityParkBounds).\n Expected:\n", r5yVar16, "\n Found:\n", r5yVarP16), false);
        }
        LinkedHashMap linkedHashMap17 = new LinkedHashMap();
        linkedHashMap17.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap17.put("park_canonical_id", new o5y(0, 1, "park_canonical_id", "INTEGER", null, true));
        linkedHashMap17.put("park_name", new o5y(0, 1, "park_name", "TEXT", null, true));
        linkedHashMap17.put("asset_name", new o5y(0, 1, "asset_name", "TEXT", null, true));
        linkedHashMap17.put("visited", new o5y(0, 1, "visited", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN9 = h18.n(linkedHashMap17, "share_asset_order", new o5y(0, 1, "share_asset_order", "INTEGER", null, false));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new q5y("index_table_park_stamp_park_canonical_id", true, a.c("park_canonical_id"), a.c("ASC")));
        r5y r5yVar17 = new r5y("table_park_stamp", linkedHashMap17, linkedHashSetN9, linkedHashSet7);
        r5y r5yVarP17 = scj.P(ofuVar, "table_park_stamp");
        if (!r5yVar17.equals(r5yVarP17)) {
            return new evt((byte) 0, n830.f("table_park_stamp(com.alltrails.infra.db.database.content.table.park.passport.EntityParkStamp).\n Expected:\n", r5yVar17, "\n Found:\n", r5yVarP17), false);
        }
        LinkedHashMap linkedHashMap18 = new LinkedHashMap();
        linkedHashMap18.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap18.put("park_canonical_id", new o5y(0, 1, "park_canonical_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN10 = h18.n(linkedHashMap18, "activity_map_id", new o5y(0, 1, "activity_map_id", "INTEGER", null, true));
        linkedHashSetN10.add(new p5y("table_park_stamp", "CASCADE", "CASCADE", a.c("park_canonical_id"), a.c("park_canonical_id")));
        r5y r5yVar18 = new r5y("table_park_stamp_activity", linkedHashMap18, linkedHashSetN10, new LinkedHashSet());
        r5y r5yVarP18 = scj.P(ofuVar, "table_park_stamp_activity");
        if (!r5yVar18.equals(r5yVarP18)) {
            return new evt((byte) 0, n830.f("table_park_stamp_activity(com.alltrails.infra.db.database.content.table.park.passport.EntityParkStampActivity).\n Expected:\n", r5yVar18, "\n Found:\n", r5yVarP18), false);
        }
        LinkedHashMap linkedHashMap19 = new LinkedHashMap();
        linkedHashMap19.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap19.put("park_canonical_id", new o5y(0, 1, "park_canonical_id", "INTEGER", null, true));
        linkedHashMap19.put("viewed_on_millis", new o5y(0, 1, "viewed_on_millis", "INTEGER", null, true));
        linkedHashMap19.put("name", new o5y(0, 1, "name", "TEXT", "''", true));
        linkedHashMap19.put("welcome_title", new o5y(0, 1, "welcome_title", "TEXT", "''", true));
        linkedHashMap19.put("welcome_sub_title", new o5y(0, 1, "welcome_sub_title", "TEXT", "''", true));
        r5y r5yVar19 = new r5y("table_welcome_to_park_views", linkedHashMap19, h18.n(linkedHashMap19, "asset_name", new o5y(0, 1, "asset_name", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP19 = scj.P(ofuVar, "table_welcome_to_park_views");
        if (!r5yVar19.equals(r5yVarP19)) {
            return new evt((byte) 0, n830.f("table_welcome_to_park_views(com.alltrails.infra.db.database.content.table.park.passport.EntityWelcomeToParkViews).\n Expected:\n", r5yVar19, "\n Found:\n", r5yVarP19), false);
        }
        LinkedHashMap linkedHashMap20 = new LinkedHashMap();
        linkedHashMap20.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap20.put("canonical_poi_id", new o5y(0, 1, "canonical_poi_id", "INTEGER", null, true));
        linkedHashMap20.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap20.put("poiType", new o5y(0, 1, "poiType", "TEXT", null, true));
        linkedHashMap20.put("poiTypeLabel", new o5y(0, 1, "poiTypeLabel", "TEXT", null, false));
        linkedHashMap20.put("popularity", new o5y(0, 1, "popularity", "REAL", null, false));
        linkedHashMap20.put("hasProfilePhoto", new o5y(0, 1, "hasProfilePhoto", "INTEGER", "true", true));
        linkedHashMap20.put("category", new o5y(0, 1, "category", "TEXT", null, false));
        linkedHashMap20.put("locationLabel", new o5y(0, 1, "locationLabel", "TEXT", null, false));
        linkedHashMap20.put("descriptionText", new o5y(0, 1, "descriptionText", "TEXT", null, false));
        linkedHashMap20.put("descriptionAttribution", new o5y(0, 1, "descriptionAttribution", "TEXT", null, false));
        linkedHashMap20.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
        linkedHashMap20.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
        LinkedHashSet linkedHashSetN11 = h18.n(linkedHashMap20, "altitude", new o5y(0, 1, "altitude", "REAL", null, false));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new q5y("index_table_poi_canonical_poi_id", true, a.c("canonical_poi_id"), a.c("ASC")));
        linkedHashSet8.add(new q5y("index_table_poi_latitude", false, a.c("latitude"), a.c("ASC")));
        linkedHashSet8.add(new q5y("index_table_poi_longitude", false, a.c("longitude"), a.c("ASC")));
        r5y r5yVar20 = new r5y("table_poi", linkedHashMap20, linkedHashSetN11, linkedHashSet8);
        r5y r5yVarP20 = scj.P(ofuVar, "table_poi");
        if (!r5yVar20.equals(r5yVarP20)) {
            return new evt((byte) 0, n830.f("table_poi(com.alltrails.infra.db.database.content.table.poi.EntityPoiData).\n Expected:\n", r5yVar20, "\n Found:\n", r5yVarP20), false);
        }
        LinkedHashMap linkedHashMap21 = new LinkedHashMap();
        linkedHashMap21.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap21.put("canonical_trail_id", new o5y(0, 1, "canonical_trail_id", "INTEGER", null, true));
        linkedHashMap21.put("map_id", new o5y(0, 1, "map_id", "INTEGER", "0", true));
        linkedHashMap21.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap21.put("rating", new o5y(0, 1, "rating", "REAL", null, true));
        linkedHashMap21.put("length", new o5y(0, 1, "length", "REAL", null, true));
        LinkedHashSet linkedHashSetN12 = h18.n(linkedHashMap21, "difficulty", new o5y(0, 1, "difficulty", "REAL", null, true));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new q5y("index_table_poi_trail_nearby_canonical_trail_id", true, a.c("canonical_trail_id"), a.c("ASC")));
        r5y r5yVar21 = new r5y("table_poi_trail_nearby", linkedHashMap21, linkedHashSetN12, linkedHashSet9);
        r5y r5yVarP21 = scj.P(ofuVar, "table_poi_trail_nearby");
        if (!r5yVar21.equals(r5yVarP21)) {
            return new evt((byte) 0, n830.f("table_poi_trail_nearby(com.alltrails.infra.db.database.content.table.poi.EntityPoiTrailNearby).\n Expected:\n", r5yVar21, "\n Found:\n", r5yVarP21), false);
        }
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        linkedHashMap22.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap22.put("canonical_map_id", new o5y(0, 1, "canonical_map_id", "INTEGER", null, true));
        linkedHashMap22.put("direction", new o5y(0, 1, "direction", "TEXT", null, true));
        linkedHashMap22.put("index", new o5y(0, 1, "index", "INTEGER", null, true));
        linkedHashMap22.put("lastFetchedTimeSeconds", new o5y(0, 1, "lastFetchedTimeSeconds", "INTEGER", null, true));
        linkedHashMap22.put("navigationDescription", new o5y(0, 1, "navigationDescription", "TEXT", null, false));
        linkedHashMap22.put("distanceFromStart", new o5y(0, 1, "distanceFromStart", "REAL", null, true));
        linkedHashMap22.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
        linkedHashMap22.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
        linkedHashMap22.put("altitudeHAE", new o5y(0, 1, "altitudeHAE", "REAL", null, false));
        linkedHashMap22.put("navigationType", new o5y(0, 1, "navigationType", "TEXT", null, false));
        LinkedHashSet linkedHashSetN13 = h18.n(linkedHashMap22, "poiCanonicalId", new o5y(0, 1, "poiCanonicalId", "INTEGER", null, false));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new q5y("index_table_route_directions_canonical_map_id_direction_index", true, iz4.j("canonical_map_id", "direction", "index"), iz4.j("ASC", "ASC", "ASC")));
        r5y r5yVar22 = new r5y("table_route_directions", linkedHashMap22, linkedHashSetN13, linkedHashSet10);
        r5y r5yVarP22 = scj.P(ofuVar, "table_route_directions");
        if (!r5yVar22.equals(r5yVarP22)) {
            return new evt((byte) 0, n830.f("table_route_directions(com.alltrails.infra.db.database.content.table.routedirections.EntityRouteDirections).\n Expected:\n", r5yVar22, "\n Found:\n", r5yVarP22), false);
        }
        LinkedHashMap linkedHashMap23 = new LinkedHashMap();
        linkedHashMap23.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap23.put("canonical_trail_id", new o5y(0, 1, "canonical_trail_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN14 = h18.n(linkedHashMap23, "lastFetchedTime", new o5y(0, 1, "lastFetchedTime", "INTEGER", null, true));
        LinkedHashSet linkedHashSet11 = new LinkedHashSet();
        linkedHashSet11.add(new q5y("index_table_trail_pois_last_fetched_time_canonical_trail_id", true, a.c("canonical_trail_id"), a.c("ASC")));
        r5y r5yVar23 = new r5y("table_trail_pois_last_fetched_time", linkedHashMap23, linkedHashSetN14, linkedHashSet11);
        r5y r5yVarP23 = scj.P(ofuVar, "table_trail_pois_last_fetched_time");
        if (!r5yVar23.equals(r5yVarP23)) {
            return new evt((byte) 0, n830.f("table_trail_pois_last_fetched_time(com.alltrails.infra.db.database.content.table.trail.EntityTrailPoisLastFetchedTime).\n Expected:\n", r5yVar23, "\n Found:\n", r5yVarP23), false);
        }
        LinkedHashMap linkedHashMap24 = new LinkedHashMap();
        linkedHashMap24.put("canonical_trail_id", new o5y(1, 1, "canonical_trail_id", "INTEGER", null, true));
        linkedHashMap24.put("display_count", new o5y(0, 1, "display_count", "INTEGER", null, false));
        r5y r5yVar24 = new r5y("table_trail_poi_display_hints", linkedHashMap24, h18.n(linkedHashMap24, "pagination_message", new o5y(0, 1, "pagination_message", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP24 = scj.P(ofuVar, "table_trail_poi_display_hints");
        if (!r5yVar24.equals(r5yVarP24)) {
            return new evt((byte) 0, n830.f("table_trail_poi_display_hints(com.alltrails.infra.db.database.content.table.trail.EntityTrailPoisDisplayHints).\n Expected:\n", r5yVar24, "\n Found:\n", r5yVarP24), false);
        }
        LinkedHashMap linkedHashMap25 = new LinkedHashMap();
        linkedHashMap25.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap25.put("next_page", new o5y(0, 1, "next_page", "TEXT", null, true));
        r5y r5yVar25 = new r5y("table_remote_key", linkedHashMap25, h18.n(linkedHashMap25, "last_updated_millis", new o5y(0, 1, "last_updated_millis", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP25 = scj.P(ofuVar, "table_remote_key");
        if (!r5yVar25.equals(r5yVarP25)) {
            return new evt((byte) 0, n830.f("table_remote_key(com.alltrails.infra.db.database.content.table.paging.EntityRemoteKey).\n Expected:\n", r5yVar25, "\n Found:\n", r5yVarP25), false);
        }
        LinkedHashMap linkedHashMap26 = new LinkedHashMap();
        linkedHashMap26.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap26.put("index", new o5y(0, 1, "index", "TEXT", null, true));
        linkedHashMap26.put("canonical_map_id", new o5y(0, 1, "canonical_map_id", "INTEGER", null, true));
        linkedHashMap26.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, true));
        linkedHashMap26.put("difficulty", new o5y(0, 1, "difficulty", "TEXT", null, true));
        linkedHashMap26.put("total_distance_meters", new o5y(0, 1, "total_distance_meters", "REAL", null, true));
        linkedHashMap26.put("total_gain_meters", new o5y(0, 1, "total_gain_meters", "REAL", null, true));
        linkedHashMap26.put("start_percent", new o5y(0, 1, "start_percent", "REAL", null, true));
        LinkedHashSet linkedHashSetN15 = h18.n(linkedHashMap26, "end_percent", new o5y(0, 1, "end_percent", "REAL", null, true));
        LinkedHashSet linkedHashSet12 = new LinkedHashSet();
        linkedHashSet12.add(new q5y("index_table_navigator_climb_canonical_map_id_index", true, iz4.j("canonical_map_id", "index"), iz4.j("ASC", "ASC")));
        r5y r5yVar26 = new r5y("table_navigator_climb", linkedHashMap26, linkedHashSetN15, linkedHashSet12);
        r5y r5yVarP26 = scj.P(ofuVar, "table_navigator_climb");
        if (!r5yVar26.equals(r5yVarP26)) {
            return new evt((byte) 0, n830.f("table_navigator_climb(com.alltrails.infra.db.database.content.table.climbs.EntityNavigatorClimb).\n Expected:\n", r5yVar26, "\n Found:\n", r5yVarP26), false);
        }
        LinkedHashMap linkedHashMap27 = new LinkedHashMap();
        linkedHashMap27.put("trail_id", new o5y(1, 1, "trail_id", "INTEGER", null, true));
        linkedHashMap27.put("permit_json", new o5y(0, 1, "permit_json", "TEXT", null, true));
        linkedHashMap27.put("json_version", new o5y(0, 1, "json_version", "INTEGER", null, true));
        r5y r5yVar27 = new r5y("table_trail_permit", linkedHashMap27, h18.n(linkedHashMap27, "reminders_user_id", new o5y(0, 1, "reminders_user_id", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP27 = scj.P(ofuVar, "table_trail_permit");
        if (!r5yVar27.equals(r5yVarP27)) {
            return new evt((byte) 0, n830.f("table_trail_permit(com.alltrails.infra.db.database.content.table.permits.EntityTrailPermit).\n Expected:\n", r5yVar27, "\n Found:\n", r5yVarP27), false);
        }
        LinkedHashMap linkedHashMap28 = new LinkedHashMap();
        linkedHashMap28.put("canonical_poi_id", new o5y(1, 1, "canonical_poi_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN16 = h18.n(linkedHashMap28, "canonical_review_id", new o5y(2, 1, "canonical_review_id", "INTEGER", null, true));
        linkedHashSetN16.add(new p5y("table_poi", "CASCADE", "CASCADE", a.c("canonical_poi_id"), a.c("canonical_poi_id")));
        r5y r5yVar28 = new r5y("table_join_poi_to_review", linkedHashMap28, linkedHashSetN16, new LinkedHashSet());
        r5y r5yVarP28 = scj.P(ofuVar, "table_join_poi_to_review");
        if (!r5yVar28.equals(r5yVarP28)) {
            return new evt((byte) 0, n830.f("table_join_poi_to_review(com.alltrails.infra.db.database.content.table.poiToReview.JoinPoiToReview).\n Expected:\n", r5yVar28, "\n Found:\n", r5yVarP28), false);
        }
        LinkedHashMap linkedHashMap29 = new LinkedHashMap();
        linkedHashMap29.put("canonical_poi_id", new o5y(1, 1, "canonical_poi_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN17 = h18.n(linkedHashMap29, "canonical_trail_id", new o5y(2, 1, "canonical_trail_id", "INTEGER", null, true));
        linkedHashSetN17.add(new p5y("table_poi", "CASCADE", "CASCADE", a.c("canonical_poi_id"), a.c("canonical_poi_id")));
        linkedHashSetN17.add(new p5y("table_poi_trail_nearby", "CASCADE", "CASCADE", a.c("canonical_trail_id"), a.c("canonical_trail_id")));
        LinkedHashSet linkedHashSet13 = new LinkedHashSet();
        linkedHashSet13.add(new q5y("index_table_join_poi_to_poi_trail_nearby_canonical_poi_id_canonical_trail_id", false, iz4.j("canonical_poi_id", "canonical_trail_id"), iz4.j("ASC", "ASC")));
        r5y r5yVar29 = new r5y("table_join_poi_to_poi_trail_nearby", linkedHashMap29, linkedHashSetN17, linkedHashSet13);
        r5y r5yVarP29 = scj.P(ofuVar, "table_join_poi_to_poi_trail_nearby");
        if (!r5yVar29.equals(r5yVarP29)) {
            return new evt((byte) 0, n830.f("table_join_poi_to_poi_trail_nearby(com.alltrails.infra.db.database.content.table.poiToTrailNearby.JoinPoiToPoiTrailNearby).\n Expected:\n", r5yVar29, "\n Found:\n", r5yVarP29), false);
        }
        LinkedHashMap linkedHashMap30 = new LinkedHashMap();
        linkedHashMap30.put("canonical_trail_id", new o5y(1, 1, "canonical_trail_id", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN18 = h18.n(linkedHashMap30, "canonical_poi_id", new o5y(2, 1, "canonical_poi_id", "INTEGER", null, true));
        linkedHashSetN18.add(new p5y("table_poi", "CASCADE", "CASCADE", a.c("canonical_poi_id"), a.c("canonical_poi_id")));
        LinkedHashSet linkedHashSet14 = new LinkedHashSet();
        linkedHashSet14.add(new q5y("index_table_join_trail_to_on_trail_poi_canonical_trail_id_canonical_poi_id", false, iz4.j("canonical_trail_id", "canonical_poi_id"), iz4.j("ASC", "ASC")));
        r5y r5yVar30 = new r5y("table_join_trail_to_on_trail_poi", linkedHashMap30, linkedHashSetN18, linkedHashSet14);
        r5y r5yVarP30 = scj.P(ofuVar, "table_join_trail_to_on_trail_poi");
        if (!r5yVar30.equals(r5yVarP30)) {
            return new evt((byte) 0, n830.f("table_join_trail_to_on_trail_poi(com.alltrails.infra.db.database.content.table.trailToPoi.JoinTrailToOnTrailPoi).\n Expected:\n", r5yVar30, "\n Found:\n", r5yVarP30), false);
        }
        LinkedHashMap linkedHashMap31 = new LinkedHashMap();
        linkedHashMap31.put("areaId", new o5y(1, 1, "areaId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN19 = h18.n(linkedHashMap31, "_canonicalTrailId", new o5y(2, 1, "_canonicalTrailId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet15 = new LinkedHashSet();
        linkedHashSet15.add(new q5y("index_table_join_area_to_trail__canonicalTrailId_areaId", false, iz4.j("_canonicalTrailId", "areaId"), iz4.j("ASC", "ASC")));
        r5y r5yVar31 = new r5y("table_join_area_to_trail", linkedHashMap31, linkedHashSetN19, linkedHashSet15);
        r5y r5yVarP31 = scj.P(ofuVar, "table_join_area_to_trail");
        if (!r5yVar31.equals(r5yVarP31)) {
            return new evt((byte) 0, n830.f("table_join_area_to_trail(com.alltrails.infra.db.database.content.DatabaseContent.AreaAndTrail.JoinAreaToTrail).\n Expected:\n", r5yVar31, "\n Found:\n", r5yVarP31), false);
        }
        LinkedHashMap linkedHashMap32 = new LinkedHashMap();
        linkedHashMap32.put("_addressId", new o5y(1, 1, "_addressId", "INTEGER", null, true));
        linkedHashMap32.put("coordinateId", new o5y(0, 1, "coordinateId", "INTEGER", null, true));
        linkedHashMap32.put("cityId", new o5y(0, 1, "cityId", "INTEGER", null, false));
        linkedHashMap32.put("cityName", new o5y(0, 1, "cityName", "TEXT", null, false));
        linkedHashMap32.put("countryId", new o5y(0, 1, "countryId", "TEXT", null, false));
        linkedHashMap32.put("countryName", new o5y(0, 1, "countryName", "TEXT", null, false));
        linkedHashMap32.put("regionId", new o5y(0, 1, "regionId", "TEXT", null, false));
        linkedHashMap32.put("regionName", new o5y(0, 1, "regionName", "TEXT", null, false));
        linkedHashMap32.put("postalCode", new o5y(0, 1, "postalCode", "TEXT", null, false));
        linkedHashMap32.put("addr1", new o5y(0, 1, "addr1", "TEXT", null, false));
        r5y r5yVar32 = new r5y("table_address", linkedHashMap32, h18.n(linkedHashMap32, "addr2", new o5y(0, 1, "addr2", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP32 = scj.P(ofuVar, "table_address");
        if (!r5yVar32.equals(r5yVarP32)) {
            return new evt((byte) 0, n830.f("table_address(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.EntityAddress).\n Expected:\n", r5yVar32, "\n Found:\n", r5yVarP32), false);
        }
        LinkedHashMap linkedHashMap33 = new LinkedHashMap();
        linkedHashMap33.put("_coordinateId", new o5y(1, 1, "_coordinateId", "INTEGER", null, true));
        linkedHashMap33.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
        r5y r5yVar33 = new r5y("table_coordinate", linkedHashMap33, h18.n(linkedHashMap33, "longitude", new o5y(0, 1, "longitude", "REAL", null, true)), new LinkedHashSet());
        r5y r5yVarP33 = scj.P(ofuVar, "table_coordinate");
        if (!r5yVar33.equals(r5yVarP33)) {
            return new evt((byte) 0, n830.f("table_coordinate(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.EntityCoordinate).\n Expected:\n", r5yVar33, "\n Found:\n", r5yVarP33), false);
        }
        LinkedHashMap linkedHashMap34 = new LinkedHashMap();
        linkedHashMap34.put("_expirationId", new o5y(1, 1, "_expirationId", "INTEGER", null, true));
        linkedHashMap34.put("timeCreatedMsFromUnixEpoch", new o5y(0, 1, "timeCreatedMsFromUnixEpoch", "INTEGER", null, false));
        linkedHashMap34.put("timeUpdatedMsFromUnixEpoch", new o5y(0, 1, "timeUpdatedMsFromUnixEpoch", "INTEGER", null, false));
        r5y r5yVar34 = new r5y("table_expiration", linkedHashMap34, h18.n(linkedHashMap34, "expiryInSeconds", new o5y(0, 1, "expiryInSeconds", "INTEGER", null, false)), new LinkedHashSet());
        r5y r5yVarP34 = scj.P(ofuVar, "table_expiration");
        if (!r5yVar34.equals(r5yVarP34)) {
            return new evt((byte) 0, n830.f("table_expiration(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.EntityExpiration).\n Expected:\n", r5yVar34, "\n Found:\n", r5yVarP34), false);
        }
        LinkedHashMap linkedHashMap35 = new LinkedHashMap();
        linkedHashMap35.put("_photoId", new o5y(1, 1, "_photoId", "INTEGER", null, true));
        linkedHashMap35.put("canonicalPhotoId", new o5y(0, 1, "canonicalPhotoId", "INTEGER", null, false));
        linkedHashMap35.put(LinkHeader.Parameters.Title, new o5y(0, 1, LinkHeader.Parameters.Title, "TEXT", null, true));
        linkedHashMap35.put("description", new o5y(0, 1, "description", "TEXT", null, true));
        r5y r5yVar35 = new r5y("table_photo", linkedHashMap35, h18.n(linkedHashMap35, "photoHash", new o5y(0, 1, "photoHash", "TEXT", null, true)), new LinkedHashSet());
        r5y r5yVarP35 = scj.P(ofuVar, "table_photo");
        if (!r5yVar35.equals(r5yVarP35)) {
            return new evt((byte) 0, n830.f("table_photo(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.EntityPhoto).\n Expected:\n", r5yVar35, "\n Found:\n", r5yVarP35), false);
        }
        LinkedHashMap linkedHashMap36 = new LinkedHashMap();
        linkedHashMap36.put("_addressId", new o5y(1, 1, "_addressId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN20 = h18.n(linkedHashMap36, "_coordinateId", new o5y(2, 1, "_coordinateId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet16 = new LinkedHashSet();
        linkedHashSet16.add(new q5y("index_table_join_address_to_coordinate__addressId__coordinateId", false, iz4.j("_addressId", "_coordinateId"), iz4.j("ASC", "ASC")));
        r5y r5yVar36 = new r5y("table_join_address_to_coordinate", linkedHashMap36, linkedHashSetN20, linkedHashSet16);
        r5y r5yVarP36 = scj.P(ofuVar, "table_join_address_to_coordinate");
        if (!r5yVar36.equals(r5yVarP36)) {
            return new evt((byte) 0, n830.f("table_join_address_to_coordinate(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.JoinAddressToCoordinate).\n Expected:\n", r5yVar36, "\n Found:\n", r5yVarP36), false);
        }
        LinkedHashMap linkedHashMap37 = new LinkedHashMap();
        linkedHashMap37.put("_canonicalParkId", new o5y(1, 1, "_canonicalParkId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN21 = h18.n(linkedHashMap37, "_canonicalTrailId", new o5y(2, 1, "_canonicalTrailId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet17 = new LinkedHashSet();
        linkedHashSet17.add(new q5y("index_table_join_park_to_trail__canonicalTrailId__canonicalParkId", false, iz4.j("_canonicalTrailId", "_canonicalParkId"), iz4.j("ASC", "ASC")));
        r5y r5yVar37 = new r5y("table_join_park_to_trail", linkedHashMap37, linkedHashSetN21, linkedHashSet17);
        r5y r5yVarP37 = scj.P(ofuVar, "table_join_park_to_trail");
        if (!r5yVar37.equals(r5yVarP37)) {
            return new evt((byte) 0, n830.f("table_join_park_to_trail(com.alltrails.infra.db.database.content.DatabaseContent.ParkAndTrail.JoinParkToTrail).\n Expected:\n", r5yVar37, "\n Found:\n", r5yVarP37), false);
        }
        LinkedHashMap linkedHashMap38 = new LinkedHashMap();
        linkedHashMap38.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap38.put("_canonicalTrailId", new o5y(0, 1, "_canonicalTrailId", "INTEGER", null, true));
        linkedHashMap38.put("expirationId", new o5y(0, 1, "expirationId", "INTEGER", null, false));
        linkedHashMap38.put("coordinateId", new o5y(0, 1, "coordinateId", "INTEGER", "0", true));
        linkedHashMap38.put("profilePhotoId", new o5y(0, 1, "profilePhotoId", "INTEGER", null, false));
        linkedHashMap38.put("mapId", new o5y(0, 1, "mapId", "INTEGER", null, false));
        linkedHashMap38.put("algoliaObjectId", new o5y(0, 1, "algoliaObjectId", "TEXT", null, false));
        linkedHashMap38.put("algoliaQueryId", new o5y(0, 1, "algoliaQueryId", "TEXT", null, false));
        linkedHashMap38.put("name", new o5y(0, 1, "name", "TEXT", null, false));
        linkedHashMap38.put("nameWithoutTags", new o5y(0, 1, "nameWithoutTags", "TEXT", null, false));
        linkedHashMap38.put("overview", new o5y(0, 1, "overview", "TEXT", null, false));
        linkedHashMap38.put("description", new o5y(0, 1, "description", "TEXT", null, false));
        linkedHashMap38.put("descriptionHtml", new o5y(0, 1, "descriptionHtml", "TEXT", null, false));
        linkedHashMap38.put("rating", new o5y(0, 1, "rating", "TEXT", null, false));
        linkedHashMap38.put("difficulty", new o5y(0, 1, "difficulty", "TEXT", null, false));
        linkedHashMap38.put("length", new o5y(0, 1, "length", "TEXT", null, false));
        linkedHashMap38.put("slug", new o5y(0, 1, "slug", "TEXT", null, false));
        r5y r5yVar38 = new r5y("table_trail", linkedHashMap38, h18.n(linkedHashMap38, "routeTypeIdentifier", new o5y(0, 1, "routeTypeIdentifier", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP38 = scj.P(ofuVar, "table_trail");
        if (!r5yVar38.equals(r5yVarP38)) {
            return new evt((byte) 0, n830.f("table_trail(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrail).\n Expected:\n", r5yVar38, "\n Found:\n", r5yVarP38), false);
        }
        LinkedHashMap linkedHashMap39 = new LinkedHashMap();
        linkedHashMap39.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap39.put("alertId", new o5y(2, 1, "alertId", "INTEGER", null, true));
        linkedHashMap39.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, true));
        linkedHashMap39.put("objectId", new o5y(0, 1, "objectId", "INTEGER", null, false));
        linkedHashMap39.put("creatorId", new o5y(0, 1, "creatorId", "INTEGER", null, false));
        linkedHashMap39.put("status", new o5y(0, 1, "status", "TEXT", null, true));
        linkedHashMap39.put(LinkHeader.Parameters.Title, new o5y(0, 1, LinkHeader.Parameters.Title, "TEXT", null, true));
        linkedHashMap39.put("shortName", new o5y(0, 1, "shortName", "TEXT", null, true));
        linkedHashMap39.put("content", new o5y(0, 1, "content", "TEXT", null, true));
        linkedHashMap39.put("alertType", new o5y(0, 1, "alertType", "TEXT", null, true));
        linkedHashMap39.put("applyToNewTrails", new o5y(0, 1, "applyToNewTrails", "INTEGER", null, false));
        linkedHashMap39.put("applyToAreaPage", new o5y(0, 1, "applyToAreaPage", "INTEGER", null, false));
        linkedHashMap39.put("startDate", new o5y(0, 1, "startDate", "TEXT", null, false));
        linkedHashMap39.put("endDate", new o5y(0, 1, "endDate", "TEXT", null, false));
        linkedHashMap39.put("recursAnnually", new o5y(0, 1, "recursAnnually", "INTEGER", null, false));
        linkedHashMap39.put("updatedAt", new o5y(0, 1, "updatedAt", "TEXT", null, false));
        linkedHashMap39.put("lastUpdatedBy", new o5y(0, 1, "lastUpdatedBy", "INTEGER", null, false));
        r5y r5yVar39 = new r5y("table_trail_alerts", linkedHashMap39, h18.n(linkedHashMap39, "source", new o5y(0, 1, "source", "INTEGER", null, false)), new LinkedHashSet());
        r5y r5yVarP39 = scj.P(ofuVar, "table_trail_alerts");
        if (!r5yVar39.equals(r5yVarP39)) {
            return new evt((byte) 0, n830.f("table_trail_alerts(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailAlert).\n Expected:\n", r5yVar39, "\n Found:\n", r5yVarP39), false);
        }
        LinkedHashMap linkedHashMap40 = new LinkedHashMap();
        linkedHashMap40.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
        linkedHashMap40.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap40.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, false));
        linkedHashMap40.put("coordinateId", new o5y(0, 1, "coordinateId", "INTEGER", "0", true));
        linkedHashMap40.put("addressId", new o5y(0, 1, "addressId", "INTEGER", null, false));
        linkedHashMap40.put("areaName", new o5y(0, 1, "areaName", "TEXT", null, false));
        linkedHashMap40.put("slug", new o5y(0, 1, "slug", "TEXT", null, false));
        linkedHashMap40.put("mapUrl", new o5y(0, 1, "mapUrl", "TEXT", null, false));
        linkedHashMap40.put("popularity", new o5y(0, 1, "popularity", "REAL", null, false));
        linkedHashMap40.put("trailCount", new o5y(0, 1, "trailCount", "INTEGER", null, false));
        linkedHashMap40.put("reviewCount", new o5y(0, 1, "reviewCount", "INTEGER", null, false));
        linkedHashMap40.put("photoCount", new o5y(0, 1, "photoCount", "INTEGER", null, false));
        linkedHashMap40.put("trackCount", new o5y(0, 1, "trackCount", "INTEGER", null, false));
        linkedHashMap40.put("canonicalId", new o5y(0, 1, "canonicalId", "INTEGER", "0", true));
        r5y r5yVar40 = new r5y("table_trail_area", linkedHashMap40, h18.n(linkedHashMap40, "areaDisplayName", new o5y(0, 1, "areaDisplayName", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP40 = scj.P(ofuVar, "table_trail_area");
        if (!r5yVar40.equals(r5yVarP40)) {
            return new evt((byte) 0, n830.f("table_trail_area(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailArea).\n Expected:\n", r5yVar40, "\n Found:\n", r5yVarP40), false);
        }
        LinkedHashMap linkedHashMap41 = new LinkedHashMap();
        linkedHashMap41.put("_countsId", new o5y(1, 1, "_countsId", "INTEGER", null, true));
        linkedHashMap41.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap41.put("completed", new o5y(0, 1, "completed", "INTEGER", null, true));
        linkedHashMap41.put(a8k.MAP_MARKER_TYPE, new o5y(0, 1, a8k.MAP_MARKER_TYPE, "INTEGER", null, true));
        linkedHashMap41.put("review", new o5y(0, 1, "review", "INTEGER", null, true));
        r5y r5yVar41 = new r5y("table_trail_aspect_counts", linkedHashMap41, h18.n(linkedHashMap41, "track", new o5y(0, 1, "track", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP41 = scj.P(ofuVar, "table_trail_aspect_counts");
        if (!r5yVar41.equals(r5yVarP41)) {
            return new evt((byte) 0, n830.f("table_trail_aspect_counts(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailAspectCounts).\n Expected:\n", r5yVar41, "\n Found:\n", r5yVarP41), false);
        }
        LinkedHashMap linkedHashMap42 = new LinkedHashMap();
        linkedHashMap42.put("_extendedInfoId", new o5y(1, 1, "_extendedInfoId", "INTEGER", null, true));
        linkedHashMap42.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap42.put("description", new o5y(0, 1, "description", "TEXT", null, false));
        linkedHashMap42.put("gettingThere", new o5y(0, 1, "gettingThere", "TEXT", null, false));
        linkedHashMap42.put("parkingFacilities", new o5y(0, 1, "parkingFacilities", "TEXT", null, false));
        linkedHashMap42.put("contactInfo", new o5y(0, 1, "contactInfo", "TEXT", null, false));
        linkedHashMap42.put("tips", new o5y(0, 1, "tips", "TEXT", null, false));
        linkedHashMap42.put("accessibility", new o5y(0, 1, "accessibility", "TEXT", null, false));
        linkedHashMap42.put("lowCellService", new o5y(0, 1, "lowCellService", "INTEGER", "false", true));
        r5y r5yVar42 = new r5y("table_trail_extended_info", linkedHashMap42, h18.n(linkedHashMap42, "hasVisitations", new o5y(0, 1, "hasVisitations", "INTEGER", "false", true)), new LinkedHashSet());
        r5y r5yVarP42 = scj.P(ofuVar, "table_trail_extended_info");
        if (!r5yVar42.equals(r5yVarP42)) {
            return new evt((byte) 0, n830.f("table_trail_extended_info(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailExtendedInfo).\n Expected:\n", r5yVar42, "\n Found:\n", r5yVarP42), false);
        }
        LinkedHashMap linkedHashMap43 = new LinkedHashMap();
        linkedHashMap43.put("_metadataId", new o5y(1, 1, "_metadataId", "INTEGER", null, true));
        linkedHashMap43.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap43.put("detailLevel", new o5y(0, 1, "detailLevel", "INTEGER", null, true));
        linkedHashMap43.put("createdAt", new o5y(0, 1, "createdAt", "TEXT", "''", true));
        linkedHashMap43.put("retrievedAt", new o5y(0, 1, "retrievedAt", "TEXT", "''", true));
        linkedHashMap43.put("updatedAt", new o5y(0, 1, "updatedAt", "TEXT", "''", true));
        linkedHashMap43.put("status", new o5y(0, 1, "status", "TEXT", "''", true));
        r5y r5yVar43 = new r5y("table_trail_metadata", linkedHashMap43, h18.n(linkedHashMap43, "hideSummary", new o5y(0, 1, "hideSummary", "INTEGER", "false", true)), new LinkedHashSet());
        r5y r5yVarP43 = scj.P(ofuVar, "table_trail_metadata");
        if (!r5yVar43.equals(r5yVarP43)) {
            return new evt((byte) 0, n830.f("table_trail_metadata(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailMetadata).\n Expected:\n", r5yVar43, "\n Found:\n", r5yVarP43), false);
        }
        LinkedHashMap linkedHashMap44 = new LinkedHashMap();
        linkedHashMap44.put("_trailRatingBreakdownId", new o5y(1, 1, "_trailRatingBreakdownId", "INTEGER", null, true));
        linkedHashMap44.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", "0", true));
        linkedHashMap44.put("popularity", new o5y(0, 1, "popularity", "REAL", null, true));
        linkedHashMap44.put("numStars1", new o5y(0, 1, "numStars1", "INTEGER", null, true));
        linkedHashMap44.put("numStars2", new o5y(0, 1, "numStars2", "INTEGER", null, true));
        linkedHashMap44.put("numStars3", new o5y(0, 1, "numStars3", "INTEGER", null, true));
        linkedHashMap44.put("numStars4", new o5y(0, 1, "numStars4", "INTEGER", null, true));
        r5y r5yVar44 = new r5y("table_trail_rating_breakdown", linkedHashMap44, h18.n(linkedHashMap44, "numStars5", new o5y(0, 1, "numStars5", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP44 = scj.P(ofuVar, "table_trail_rating_breakdown");
        if (!r5yVar44.equals(r5yVarP44)) {
            return new evt((byte) 0, n830.f("table_trail_rating_breakdown(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailRatingBreakdown).\n Expected:\n", r5yVar44, "\n Found:\n", r5yVarP44), false);
        }
        LinkedHashMap linkedHashMap45 = new LinkedHashMap();
        linkedHashMap45.put("_statsActivityId", new o5y(1, 1, "_statsActivityId", "INTEGER", null, true));
        linkedHashMap45.put("activityId", new o5y(0, 1, "activityId", "INTEGER", "-1", true));
        linkedHashMap45.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap45.put("difficulty", new o5y(0, 1, "difficulty", "INTEGER", null, true));
        linkedHashMap45.put("durationInMinutes", new o5y(0, 1, "durationInMinutes", "REAL", null, true));
        linkedHashMap45.put("seasonStartMonth", new o5y(0, 1, "seasonStartMonth", "INTEGER", null, true));
        linkedHashMap45.put("seasonEndMonth", new o5y(0, 1, "seasonEndMonth", "INTEGER", null, true));
        linkedHashMap45.put("rating", new o5y(0, 1, "rating", "REAL", null, true));
        r5y r5yVar45 = new r5y("table_trail_stats_activity", linkedHashMap45, h18.n(linkedHashMap45, "visitorUsage", new o5y(0, 1, "visitorUsage", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP45 = scj.P(ofuVar, "table_trail_stats_activity");
        if (!r5yVar45.equals(r5yVarP45)) {
            return new evt((byte) 0, n830.f("table_trail_stats_activity(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailStatsActivity).\n Expected:\n", r5yVar45, "\n Found:\n", r5yVarP45), false);
        }
        LinkedHashMap linkedHashMap46 = new LinkedHashMap();
        linkedHashMap46.put("_statsGeoId", new o5y(1, 1, "_statsGeoId", "INTEGER", null, true));
        linkedHashMap46.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap46.put("lengthInMeters", new o5y(0, 1, "lengthInMeters", "REAL", null, true));
        linkedHashMap46.put("elevationStartInMeters", new o5y(0, 1, "elevationStartInMeters", "REAL", null, true));
        linkedHashMap46.put("elevationMaxInMeters", new o5y(0, 1, "elevationMaxInMeters", "REAL", null, true));
        linkedHashMap46.put("elevationGainInMeters", new o5y(0, 1, "elevationGainInMeters", "REAL", null, true));
        linkedHashMap46.put("durationInMinutes", new o5y(0, 1, "durationInMinutes", "REAL", null, false));
        linkedHashMap46.put("averageTimeToComplete", new o5y(0, 1, "averageTimeToComplete", "TEXT", null, false));
        r5y r5yVar46 = new r5y("table_trail_stats_geo", linkedHashMap46, h18.n(linkedHashMap46, "averageTimeToCompleteUnit", new o5y(0, 1, "averageTimeToCompleteUnit", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP46 = scj.P(ofuVar, "table_trail_stats_geo");
        if (!r5yVar46.equals(r5yVarP46)) {
            return new evt((byte) 0, n830.f("table_trail_stats_geo(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailStatsGeo).\n Expected:\n", r5yVar46, "\n Found:\n", r5yVarP46), false);
        }
        LinkedHashMap linkedHashMap47 = new LinkedHashMap();
        linkedHashMap47.put("_trailTagId", new o5y(1, 1, "_trailTagId", "INTEGER", null, true));
        linkedHashMap47.put("trailId", new o5y(0, 1, "trailId", "INTEGER", null, true));
        r5y r5yVar47 = new r5y("table_trail_tags", linkedHashMap47, h18.n(linkedHashMap47, "tagName", new o5y(0, 1, "tagName", "TEXT", null, true)), new LinkedHashSet());
        r5y r5yVarP47 = scj.P(ofuVar, "table_trail_tags");
        if (!r5yVar47.equals(r5yVarP47)) {
            return new evt((byte) 0, n830.f("table_trail_tags(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailTags).\n Expected:\n", r5yVar47, "\n Found:\n", r5yVarP47), false);
        }
        LinkedHashMap linkedHashMap48 = new LinkedHashMap();
        linkedHashMap48.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap48.put("dailyTotalActivities", new o5y(0, 1, "dailyTotalActivities", "INTEGER", null, true));
        linkedHashMap48.put("dailyRangeMin", new o5y(0, 1, "dailyRangeMin", "REAL", null, true));
        linkedHashMap48.put("dailyRangeMax", new o5y(0, 1, "dailyRangeMax", "REAL", null, true));
        linkedHashMap48.put("monthlyTotalActivities", new o5y(0, 1, "monthlyTotalActivities", "INTEGER", null, true));
        linkedHashMap48.put("monthlyRangeMin", new o5y(0, 1, "monthlyRangeMin", "REAL", null, true));
        linkedHashMap48.put("monthlyRangeMax", new o5y(0, 1, "monthlyRangeMax", "REAL", null, true));
        r5y r5yVar48 = new r5y("table_trail_visitations", linkedHashMap48, h18.n(linkedHashMap48, "footer", new o5y(0, 1, "footer", "TEXT", null, true)), new LinkedHashSet());
        r5y r5yVarP48 = scj.P(ofuVar, "table_trail_visitations");
        if (!r5yVar48.equals(r5yVarP48)) {
            return new evt((byte) 0, n830.f("table_trail_visitations(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailVisitations).\n Expected:\n", r5yVar48, "\n Found:\n", r5yVarP48), false);
        }
        LinkedHashMap linkedHashMap49 = new LinkedHashMap();
        linkedHashMap49.put("_tokenId", new o5y(1, 1, "_tokenId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN22 = h18.n(linkedHashMap49, "token", new o5y(0, 1, "token", "TEXT", null, true));
        LinkedHashSet linkedHashSet18 = new LinkedHashSet();
        linkedHashSet18.add(new q5y("index_table_trail_visitations_busy_labels_token_token", true, a.c("token"), a.c("ASC")));
        r5y r5yVar49 = new r5y("table_trail_visitations_busy_labels_token", linkedHashMap49, linkedHashSetN22, linkedHashSet18);
        r5y r5yVarP49 = scj.P(ofuVar, "table_trail_visitations_busy_labels_token");
        if (!r5yVar49.equals(r5yVarP49)) {
            return new evt((byte) 0, n830.f("table_trail_visitations_busy_labels_token(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailVisitationsBusyLabelsToken).\n Expected:\n", r5yVar49, "\n Found:\n", r5yVarP49), false);
        }
        LinkedHashMap linkedHashMap50 = new LinkedHashMap();
        linkedHashMap50.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN23 = h18.n(linkedHashMap50, "tokenId", new o5y(0, 1, "tokenId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet19 = new LinkedHashSet();
        linkedHashSet19.add(new q5y("index_table_join_trail_visitations_to_busy_labels_token_tokenId_canonicalTrailId", false, iz4.j("tokenId", "canonicalTrailId"), iz4.j("ASC", "ASC")));
        r5y r5yVar50 = new r5y("table_join_trail_visitations_to_busy_labels_token", linkedHashMap50, linkedHashSetN23, linkedHashSet19);
        r5y r5yVarP50 = scj.P(ofuVar, "table_join_trail_visitations_to_busy_labels_token");
        if (!r5yVar50.equals(r5yVarP50)) {
            return new evt((byte) 0, n830.f("table_join_trail_visitations_to_busy_labels_token(com.alltrails.infra.db.database.content.DatabaseContent.Trail.JoinTrailVisitationsToBusyLabelsToken).\n Expected:\n", r5yVar50, "\n Found:\n", r5yVarP50), false);
        }
        LinkedHashMap linkedHashMap51 = new LinkedHashMap();
        linkedHashMap51.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap51.put("dayOfWeek", new o5y(2, 1, "dayOfWeek", "INTEGER", null, true));
        linkedHashMap51.put("hourOfDay", new o5y(3, 1, "hourOfDay", "INTEGER", null, true));
        linkedHashMap51.put("normalizedValue", new o5y(0, 1, "normalizedValue", "REAL", null, true));
        r5y r5yVar51 = new r5y("table_trail_visitations_daily_entries", linkedHashMap51, h18.n(linkedHashMap51, "busyLabelIndex", new o5y(0, 1, "busyLabelIndex", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP51 = scj.P(ofuVar, "table_trail_visitations_daily_entries");
        if (!r5yVar51.equals(r5yVarP51)) {
            return new evt((byte) 0, n830.f("table_trail_visitations_daily_entries(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailVisitationsDailyEntry).\n Expected:\n", r5yVar51, "\n Found:\n", r5yVarP51), false);
        }
        LinkedHashMap linkedHashMap52 = new LinkedHashMap();
        linkedHashMap52.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap52.put("month", new o5y(2, 1, "month", "INTEGER", null, true));
        linkedHashMap52.put("normalizedValue", new o5y(0, 1, "normalizedValue", "REAL", null, true));
        r5y r5yVar52 = new r5y("table_trail_visitations_monthly_entries", linkedHashMap52, h18.n(linkedHashMap52, "busyLabelIndex", new o5y(0, 1, "busyLabelIndex", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP52 = scj.P(ofuVar, "table_trail_visitations_monthly_entries");
        if (!r5yVar52.equals(r5yVarP52)) {
            return new evt((byte) 0, n830.f("table_trail_visitations_monthly_entries(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailVisitationsMonthlyEntry).\n Expected:\n", r5yVar52, "\n Found:\n", r5yVarP52), false);
        }
        LinkedHashMap linkedHashMap53 = new LinkedHashMap();
        linkedHashMap53.put("_canonicalTrailId", new o5y(1, 1, "_canonicalTrailId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN24 = h18.n(linkedHashMap53, "_photoId", new o5y(2, 1, "_photoId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet20 = new LinkedHashSet();
        linkedHashSet20.add(new q5y("index_table_join_trail_to_photo__photoId__canonicalTrailId", false, iz4.j("_photoId", "_canonicalTrailId"), iz4.j("ASC", "ASC")));
        r5y r5yVar53 = new r5y("table_join_trail_to_photo", linkedHashMap53, linkedHashSetN24, linkedHashSet20);
        r5y r5yVarP53 = scj.P(ofuVar, "table_join_trail_to_photo");
        if (!r5yVar53.equals(r5yVarP53)) {
            return new evt((byte) 0, n830.f("table_join_trail_to_photo(com.alltrails.infra.db.database.content.DatabaseContent.Trail.JoinTrailToPhoto).\n Expected:\n", r5yVar53, "\n Found:\n", r5yVarP53), false);
        }
        LinkedHashMap linkedHashMap54 = new LinkedHashMap();
        linkedHashMap54.put("_canonicalTrailId", new o5y(1, 1, "_canonicalTrailId", "INTEGER", null, true));
        linkedHashMap54.put("_reviewId", new o5y(2, 1, "_reviewId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN25 = h18.n(linkedHashMap54, "expirationId", new o5y(0, 1, "expirationId", "INTEGER", null, true));
        LinkedHashSet linkedHashSet21 = new LinkedHashSet();
        linkedHashSet21.add(new q5y("index_table_join_reviews_to_trails__reviewId__canonicalTrailId", false, iz4.j("_reviewId", "_canonicalTrailId"), iz4.j("ASC", "ASC")));
        r5y r5yVar54 = new r5y("table_join_reviews_to_trails", linkedHashMap54, linkedHashSetN25, linkedHashSet21);
        r5y r5yVarP54 = scj.P(ofuVar, "table_join_reviews_to_trails");
        if (!r5yVar54.equals(r5yVarP54)) {
            return new evt((byte) 0, n830.f("table_join_reviews_to_trails(com.alltrails.infra.db.database.content.DatabaseContent.Trail.JoinReviewsToTrails).\n Expected:\n", r5yVar54, "\n Found:\n", r5yVarP54), false);
        }
        LinkedHashMap linkedHashMap55 = new LinkedHashMap();
        linkedHashMap55.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap55.put("parentCanonicalTrailId", new o5y(2, 1, "parentCanonicalTrailId", "INTEGER", null, true));
        linkedHashMap55.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap55.put("slug", new o5y(0, 1, "slug", "TEXT", null, true));
        r5y r5yVar55 = new r5y("table_trail_parents", linkedHashMap55, h18.n(linkedHashMap55, "position", new o5y(0, 1, "position", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP55 = scj.P(ofuVar, "table_trail_parents");
        if (!r5yVar55.equals(r5yVarP55)) {
            return new evt((byte) 0, n830.f("table_trail_parents(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailParent).\n Expected:\n", r5yVar55, "\n Found:\n", r5yVarP55), false);
        }
        LinkedHashMap linkedHashMap56 = new LinkedHashMap();
        linkedHashMap56.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
        linkedHashMap56.put("childCanonicalTrailId", new o5y(2, 1, "childCanonicalTrailId", "INTEGER", null, true));
        linkedHashMap56.put("slug", new o5y(0, 1, "slug", "TEXT", null, true));
        linkedHashMap56.put("verifiedMapId", new o5y(0, 1, "verifiedMapId", "INTEGER", null, false));
        r5y r5yVar56 = new r5y("table_trail_children", linkedHashMap56, h18.n(linkedHashMap56, "position", new o5y(0, 1, "position", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP56 = scj.P(ofuVar, "table_trail_children");
        return !r5yVar56.equals(r5yVarP56) ? new evt((byte) 0, n830.f("table_trail_children(com.alltrails.infra.db.database.content.DatabaseContent.Trail.EntityTrailChild).\n Expected:\n", r5yVar56, "\n Found:\n", r5yVarP56), false) : new evt((byte) 0, null, true);
    }

    private final evt i(ofu ofuVar) {
        ofuVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_id", new o5y(1, 1, "_id", "INTEGER", null, true));
        linkedHashMap.put("LAYER_UID", new o5y(0, 1, "LAYER_UID", "TEXT", null, true));
        linkedHashMap.put("X", new o5y(0, 1, "X", "INTEGER", null, true));
        linkedHashMap.put("Y", new o5y(0, 1, "Y", "INTEGER", null, true));
        linkedHashMap.put("ZOOM", new o5y(0, 1, "ZOOM", "INTEGER", null, true));
        linkedHashMap.put("SCALE", new o5y(0, 1, "SCALE", "INTEGER", null, true));
        linkedHashMap.put("DOWNLOAD_STATUS", new o5y(0, 1, "DOWNLOAD_STATUS", "INTEGER", null, true));
        linkedHashMap.put("DOWNLOAD_FAILURE", new o5y(0, 1, "DOWNLOAD_FAILURE", "INTEGER", null, true));
        linkedHashMap.put("DOWNLOAD_ATTEMPTS", new o5y(0, 1, "DOWNLOAD_ATTEMPTS", "INTEGER", null, true));
        linkedHashMap.put("IMAGE_DATA", new o5y(0, 1, "IMAGE_DATA", "BLOB", null, false));
        linkedHashMap.put("IMAGE_BYTE_COUNT", new o5y(0, 1, "IMAGE_BYTE_COUNT", "INTEGER", null, true));
        linkedHashMap.put("CREATED_AT", new o5y(0, 1, "CREATED_AT", "TEXT", null, false));
        LinkedHashSet linkedHashSetN = h18.n(linkedHashMap, "LAST_ACCESSED_AT", new o5y(0, 1, "LAST_ACCESSED_AT", "TEXT", null, false));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new q5y("IDX_STORE_TILE_LAYER_UID_X_Y_ZOOM_SCALE", true, iz4.j("LAYER_UID", "X", "Y", "ZOOM", "SCALE"), iz4.j("ASC", "ASC", "ASC", "ASC", "ASC")));
        r5y r5yVar = new r5y("STORE_TILE", linkedHashMap, linkedHashSetN, linkedHashSet);
        r5y r5yVarP = scj.P(ofuVar, "STORE_TILE");
        if (!r5yVar.equals(r5yVarP)) {
            return new evt((byte) 0, n830.f("STORE_TILE(com.alltrails.infra.map.data.offline.entity.StoreTile).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarP), false);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("_id", new o5y(1, 1, "_id", "INTEGER", null, true));
        linkedHashMap2.put("MAP_LOCAL_ID", new o5y(0, 1, "MAP_LOCAL_ID", "INTEGER", null, true));
        linkedHashMap2.put("LAYER_UID", new o5y(0, 1, "LAYER_UID", "TEXT", null, true));
        linkedHashMap2.put("DOWNLOAD_STATUS", new o5y(0, 1, "DOWNLOAD_STATUS", "INTEGER", null, true));
        linkedHashMap2.put("STORE_TYPE", new o5y(0, 1, "STORE_TYPE", "INTEGER", null, true));
        linkedHashMap2.put("TOP_LEFT_LATITUDE", new o5y(0, 1, "TOP_LEFT_LATITUDE", "REAL", null, true));
        linkedHashMap2.put("TOP_LEFT_LONGITUDE", new o5y(0, 1, "TOP_LEFT_LONGITUDE", "REAL", null, true));
        linkedHashMap2.put("BOTTOM_RIGHT_LATITUDE", new o5y(0, 1, "BOTTOM_RIGHT_LATITUDE", "REAL", null, true));
        linkedHashMap2.put("BOTTOM_RIGHT_LONGITUDE", new o5y(0, 1, "BOTTOM_RIGHT_LONGITUDE", "REAL", null, true));
        linkedHashMap2.put("analyticsDownloadId", new o5y(0, 1, "analyticsDownloadId", "TEXT", null, true));
        linkedHashMap2.put("attempts", new o5y(0, 1, "attempts", "INTEGER", null, true));
        linkedHashMap2.put("mapRemoteId", new o5y(0, 1, "mapRemoteId", "INTEGER", null, false));
        LinkedHashSet linkedHashSetN2 = h18.n(linkedHashMap2, "mapboxStyleId", new o5y(0, 1, "mapboxStyleId", "TEXT", null, false));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new q5y("IDX_MAP_LAYER_DOWNLOAD_MAP_LOCAL_ID_LAYER_UID", true, iz4.j("MAP_LOCAL_ID", "LAYER_UID"), iz4.j("ASC", "ASC")));
        linkedHashSet2.add(new q5y("IDX_MAP_LAYER_DOWNLOAD_DOWNLOAD_STATUS", false, a.c("DOWNLOAD_STATUS"), a.c("ASC")));
        r5y r5yVar2 = new r5y("MAP_LAYER_DOWNLOAD", linkedHashMap2, linkedHashSetN2, linkedHashSet2);
        r5y r5yVarP2 = scj.P(ofuVar, "MAP_LAYER_DOWNLOAD");
        if (!r5yVar2.equals(r5yVarP2)) {
            return new evt((byte) 0, n830.f("MAP_LAYER_DOWNLOAD(com.alltrails.infra.map.data.offline.entity.MapLayerDownload).\n Expected:\n", r5yVar2, "\n Found:\n", r5yVarP2), false);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("mapLocalId", new o5y(1, 1, "mapLocalId", "INTEGER", null, true));
        linkedHashMap3.put("mapDownloadedTimestamp", new o5y(0, 1, "mapDownloadedTimestamp", "INTEGER", null, true));
        linkedHashMap3.put("lastViewedTimestamp", new o5y(0, 1, "lastViewedTimestamp", "INTEGER", null, true));
        r5y r5yVar3 = new r5y("MAP_LAYER_DOWNLOAD_METADATA", linkedHashMap3, h18.n(linkedHashMap3, "styleUID", new o5y(2, 1, "styleUID", "TEXT", null, true)), new LinkedHashSet());
        r5y r5yVarP3 = scj.P(ofuVar, "MAP_LAYER_DOWNLOAD_METADATA");
        if (!r5yVar3.equals(r5yVarP3)) {
            return new evt((byte) 0, n830.f("MAP_LAYER_DOWNLOAD_METADATA(com.alltrails.infra.map.data.offline.entity.MapLayerDownloadMetadata).\n Expected:\n", r5yVar3, "\n Found:\n", r5yVarP3), false);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("_id", new o5y(1, 1, "_id", "INTEGER", null, true));
        linkedHashMap4.put("TILE_LOCAL_ID", new o5y(0, 1, "TILE_LOCAL_ID", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN3 = h18.n(linkedHashMap4, "MAP_LAYER_DOWNLOAD_LOCAL_ID", new o5y(0, 1, "MAP_LAYER_DOWNLOAD_LOCAL_ID", "INTEGER", null, true));
        linkedHashSetN3.add(new p5y("MAP_LAYER_DOWNLOAD", "CASCADE", "NO ACTION", a.c("MAP_LAYER_DOWNLOAD_LOCAL_ID"), a.c("_id")));
        linkedHashSetN3.add(new p5y("STORE_TILE", "CASCADE", "NO ACTION", a.c("TILE_LOCAL_ID"), a.c("_id")));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new q5y("IDX_MAP_LAYER_DOWNLOAD_TILE_TILE_LOCAL_ID_MAP_LAYER_DOWNLOAD_LOCAL_ID", false, iz4.j("TILE_LOCAL_ID", "MAP_LAYER_DOWNLOAD_LOCAL_ID"), iz4.j("ASC", "ASC")));
        r5y r5yVar4 = new r5y("MAP_LAYER_DOWNLOAD_TILE", linkedHashMap4, linkedHashSetN3, linkedHashSet3);
        r5y r5yVarP4 = scj.P(ofuVar, "MAP_LAYER_DOWNLOAD_TILE");
        if (!r5yVar4.equals(r5yVarP4)) {
            return new evt((byte) 0, n830.f("MAP_LAYER_DOWNLOAD_TILE(com.alltrails.infra.map.data.offline.entity.MapLayerDownloadTile).\n Expected:\n", r5yVar4, "\n Found:\n", r5yVarP4), false);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("_id", new o5y(1, 1, "_id", "INTEGER", null, true));
        linkedHashMap5.put("mapLayerDownloadId", new o5y(0, 1, "mapLayerDownloadId", "INTEGER", null, true));
        linkedHashMap5.put("mapBundleKey", new o5y(0, 1, "mapBundleKey", "TEXT", null, true));
        linkedHashMap5.put("status", new o5y(0, 1, "status", "TEXT", null, true));
        linkedHashMap5.put("completionFraction", new o5y(0, 1, "completionFraction", "REAL", null, true));
        LinkedHashSet linkedHashSetN4 = h18.n(linkedHashMap5, ContentDisposition.Parameters.Size, new o5y(0, 1, ContentDisposition.Parameters.Size, "INTEGER", null, false));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new q5y("index_MAP_LAYER_DOWNLOAD_BUNDLE_mapLayerDownloadId", false, a.c("mapLayerDownloadId"), a.c("ASC")));
        linkedHashSet4.add(new q5y("index_MAP_LAYER_DOWNLOAD_BUNDLE_mapBundleKey", true, a.c("mapBundleKey"), a.c("ASC")));
        r5y r5yVar5 = new r5y("MAP_LAYER_DOWNLOAD_BUNDLE", linkedHashMap5, linkedHashSetN4, linkedHashSet4);
        r5y r5yVarP5 = scj.P(ofuVar, "MAP_LAYER_DOWNLOAD_BUNDLE");
        return !r5yVar5.equals(r5yVarP5) ? new evt((byte) 0, n830.f("MAP_LAYER_DOWNLOAD_BUNDLE(com.alltrails.alltrails.model.map.MapLayerDownloadBundle).\n Expected:\n", r5yVar5, "\n Found:\n", r5yVarP5), false) : new evt((byte) 0, null, true);
    }

    private final evt j(ofu ofuVar) {
        ofuVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap.put("url_template", new o5y(0, 1, "url_template", "TEXT", null, true));
        linkedHashMap.put("pixel_ratio", new o5y(0, 1, "pixel_ratio", "INTEGER", null, true));
        linkedHashMap.put("z", new o5y(0, 1, "z", "INTEGER", null, true));
        linkedHashMap.put("x", new o5y(0, 1, "x", "INTEGER", null, true));
        linkedHashMap.put("y", new o5y(0, 1, "y", "INTEGER", null, true));
        linkedHashMap.put("expires", new o5y(0, 1, "expires", "INTEGER", null, false));
        linkedHashMap.put("modified", new o5y(0, 1, "modified", "INTEGER", null, false));
        linkedHashMap.put(HttpHeaders.ETAG, new o5y(0, 1, HttpHeaders.ETAG, "TEXT", null, false));
        linkedHashMap.put("data", new o5y(0, 1, "data", "BLOB", null, false));
        linkedHashMap.put("compressed", new o5y(0, 1, "compressed", "INTEGER", "0", true));
        linkedHashMap.put("accessed", new o5y(0, 1, "accessed", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN = h18.n(linkedHashMap, "must_revalidate", new o5y(0, 1, "must_revalidate", "INTEGER", "0", true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new q5y("tiles_url_template", false, a.c("url_template"), a.c("ASC")));
        linkedHashSet.add(new q5y("tiles_accessed", false, a.c("accessed"), a.c("ASC")));
        r5y r5yVar = new r5y("tiles", linkedHashMap, linkedHashSetN, linkedHashSet);
        r5y r5yVarP = scj.P(ofuVar, "tiles");
        return !r5yVar.equals(r5yVarP) ? new evt((byte) 0, n830.f("tiles(com.alltrails.infra.map.data.offline.legacy.MapboxTile).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarP), false) : new evt((byte) 0, null, true);
    }

    private final evt k(ofu ofuVar) {
        ofuVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap.put("canonical_trail_id", new o5y(0, 1, "canonical_trail_id", "INTEGER", null, true));
        linkedHashMap.put("created_at", new o5y(0, 1, "created_at", "TEXT", null, true));
        linkedHashMap.put("updated_at", new o5y(0, 1, "updated_at", "TEXT", null, false));
        linkedHashMap.put("displayDifficulty", new o5y(0, 1, "displayDifficulty", "TEXT", null, true));
        linkedHashMap.put("averageDifficultyPercentage", new o5y(0, 1, "averageDifficultyPercentage", "REAL", null, true));
        linkedHashMap.put("easy_count", new o5y(0, 1, "easy_count", "INTEGER", null, true));
        linkedHashMap.put("easy_percentage", new o5y(0, 1, "easy_percentage", "REAL", null, true));
        linkedHashMap.put("moderate_count", new o5y(0, 1, "moderate_count", "INTEGER", null, true));
        linkedHashMap.put("moderate_percentage", new o5y(0, 1, "moderate_percentage", "REAL", null, true));
        linkedHashMap.put("hard_count", new o5y(0, 1, "hard_count", "INTEGER", null, true));
        linkedHashMap.put("hard_percentage", new o5y(0, 1, "hard_percentage", "REAL", null, true));
        linkedHashMap.put("strenuous_count", new o5y(0, 1, "strenuous_count", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN = h18.n(linkedHashMap, "strenuous_percentage", new o5y(0, 1, "strenuous_percentage", "REAL", null, true));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new q5y("index_table_community_ratings_canonical_trail_id", true, a.c("canonical_trail_id"), a.c("ASC")));
        r5y r5yVar = new r5y("table_community_ratings", linkedHashMap, linkedHashSetN, linkedHashSet);
        r5y r5yVarP = scj.P(ofuVar, "table_community_ratings");
        if (!r5yVar.equals(r5yVarP)) {
            return new evt((byte) 0, n830.f("table_community_ratings(com.alltrails.infra.db.reviews.CommunityRatingEntity).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarP), false);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap2.put("mapLocalId", new o5y(0, 1, "mapLocalId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN2 = h18.n(linkedHashMap2, tx10.TRAIL_ATTRIBUTE_ID_INDEX, new o5y(0, 1, tx10.TRAIL_ATTRIBUTE_ID_INDEX, "INTEGER", null, true));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new q5y("index_MapObstacle_mapLocalId_trailAttributeId", false, iz4.j("mapLocalId", tx10.TRAIL_ATTRIBUTE_ID_INDEX), iz4.j("ASC", "ASC")));
        r5y r5yVar2 = new r5y("MapObstacle", linkedHashMap2, linkedHashSetN2, linkedHashSet2);
        r5y r5yVarP2 = scj.P(ofuVar, "MapObstacle");
        if (!r5yVar2.equals(r5yVarP2)) {
            return new evt((byte) 0, n830.f("MapObstacle(com.alltrails.model.MapObstacle).\n Expected:\n", r5yVar2, "\n Found:\n", r5yVarP2), false);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap3.put("remoteId", new o5y(0, 1, "remoteId", "INTEGER", null, false));
        linkedHashMap3.put(r020.LIST_LOCAL_ID_COLUMN, new o5y(0, 1, r020.LIST_LOCAL_ID_COLUMN, "INTEGER", null, true));
        linkedHashMap3.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, true));
        linkedHashMap3.put(r020.ITEM_REMOTE_ID_COLUMN, new o5y(0, 1, r020.ITEM_REMOTE_ID_COLUMN, "INTEGER", null, false));
        linkedHashMap3.put("itemLocalId", new o5y(0, 1, "itemLocalId", "INTEGER", null, false));
        linkedHashMap3.put("sortOrder", new o5y(0, 1, "sortOrder", "INTEGER", null, true));
        linkedHashMap3.put("markedForSync", new o5y(0, 1, "markedForSync", "INTEGER", null, true));
        linkedHashMap3.put(r020.MARKED_FOR_DELETION_COLUMN, new o5y(0, 1, r020.MARKED_FOR_DELETION_COLUMN, "INTEGER", null, true));
        linkedHashMap3.put("createdAt", new o5y(0, 1, "createdAt", "TEXT", null, false));
        LinkedHashSet linkedHashSetN3 = h18.n(linkedHashMap3, "updatedAt", new o5y(0, 1, "updatedAt", "TEXT", null, false));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        linkedHashSet3.add(new q5y("index_UserListItem2_listLocalId", false, a.c(r020.LIST_LOCAL_ID_COLUMN), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_UserListItem2_remoteId", false, a.c("remoteId"), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_UserListItem2_markedForSync", false, a.c("markedForSync"), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_UserListItem2_markedForDeletion", false, a.c(r020.MARKED_FOR_DELETION_COLUMN), a.c("ASC")));
        linkedHashSet3.add(new q5y("index_UserListItem2_itemLocalId_itemRemoteId_type_listLocalId", true, iz4.j("itemLocalId", r020.ITEM_REMOTE_ID_COLUMN, LinkHeader.Parameters.Type, r020.LIST_LOCAL_ID_COLUMN), iz4.j("ASC", "ASC", "ASC", "ASC")));
        r5y r5yVar3 = new r5y(r020.TABLE_NAME, linkedHashMap3, linkedHashSetN3, linkedHashSet3);
        r5y r5yVarP3 = scj.P(ofuVar, r020.TABLE_NAME);
        if (!r5yVar3.equals(r5yVarP3)) {
            return new evt((byte) 0, n830.f("UserListItem2(com.alltrails.model.UserListItem2).\n Expected:\n", r5yVar3, "\n Found:\n", r5yVarP3), false);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap4.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap4.put("subtext", new o5y(0, 1, "subtext", "TEXT", null, true));
        linkedHashMap4.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, true));
        linkedHashMap4.put("algoliaId", new o5y(0, 1, "algoliaId", "TEXT", null, true));
        linkedHashMap4.put("created_at", new o5y(0, 1, "created_at", "INTEGER", null, true));
        linkedHashMap4.put("subType", new o5y(0, 1, "subType", "TEXT", null, false));
        linkedHashMap4.put("filterAttribute", new o5y(0, 1, "filterAttribute", "TEXT", null, false));
        linkedHashMap4.put("guideSearchInfo", new o5y(0, 1, "guideSearchInfo", "TEXT", null, false));
        linkedHashMap4.put("relatedGuides", new o5y(0, 1, "relatedGuides", "TEXT", null, false));
        linkedHashMap4.put("areaType", new o5y(0, 1, "areaType", "TEXT", null, false));
        linkedHashMap4.put("stateName", new o5y(0, 1, "stateName", "TEXT", null, false));
        linkedHashMap4.put("countryName", new o5y(0, 1, "countryName", "TEXT", null, false));
        linkedHashMap4.put("reviewItem", new o5y(0, 1, "reviewItem", "TEXT", null, false));
        linkedHashMap4.put("sponsoredListInfo", new o5y(0, 1, "sponsoredListInfo", "TEXT", null, false));
        r5y r5yVar4 = new r5y("SearchHistoryItem", linkedHashMap4, h18.n(linkedHashMap4, "exploreCollectionInfo", new o5y(0, 1, "exploreCollectionInfo", "TEXT", null, false)), new LinkedHashSet());
        r5y r5yVarP4 = scj.P(ofuVar, "SearchHistoryItem");
        if (!r5yVar4.equals(r5yVarP4)) {
            return new evt((byte) 0, n830.f("SearchHistoryItem(com.alltrails.model.SearchHistoryItem).\n Expected:\n", r5yVar4, "\n Found:\n", r5yVarP4), false);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap5.put(tx10.USER_LOCAL_ID_INDEX, new o5y(0, 1, tx10.USER_LOCAL_ID_INDEX, "INTEGER", null, true));
        LinkedHashSet linkedHashSetN4 = h18.n(linkedHashMap5, tx10.TRAIL_ATTRIBUTE_ID_INDEX, new o5y(0, 1, tx10.TRAIL_ATTRIBUTE_ID_INDEX, "INTEGER", null, true));
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new q5y("index_UserFavoriteActivity_userLocalId_trailAttributeId", false, iz4.j(tx10.USER_LOCAL_ID_INDEX, tx10.TRAIL_ATTRIBUTE_ID_INDEX), iz4.j("ASC", "ASC")));
        r5y r5yVar5 = new r5y("UserFavoriteActivity", linkedHashMap5, linkedHashSetN4, linkedHashSet4);
        r5y r5yVarP5 = scj.P(ofuVar, "UserFavoriteActivity");
        if (!r5yVar5.equals(r5yVarP5)) {
            return new evt((byte) 0, n830.f("UserFavoriteActivity(com.alltrails.model.UserFavoriteActivity).\n Expected:\n", r5yVar5, "\n Found:\n", r5yVarP5), false);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put(lt10.PRIVACY_PREFERENCE_TYPE_KEY_NAME, new o5y(1, 1, lt10.PRIVACY_PREFERENCE_TYPE_KEY_NAME, "TEXT", null, true));
        r5y r5yVar6 = new r5y("UserDefaultPrivacyLevel", linkedHashMap6, h18.n(linkedHashMap6, lt10.PRIVACY_PREFERENCE_LEVEL_KEY_NAME, new o5y(0, 1, lt10.PRIVACY_PREFERENCE_LEVEL_KEY_NAME, "TEXT", null, true)), new LinkedHashSet());
        r5y r5yVarP6 = scj.P(ofuVar, "UserDefaultPrivacyLevel");
        if (!r5yVar6.equals(r5yVarP6)) {
            return new evt((byte) 0, n830.f("UserDefaultPrivacyLevel(com.alltrails.model.UserDefaultPrivacyLevel).\n Expected:\n", r5yVar6, "\n Found:\n", r5yVarP6), false);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("trail_local_id", new o5y(1, 1, "trail_local_id", "INTEGER", null, true));
        r5y r5yVar7 = new r5y("trail_photo_lookup_table", linkedHashMap7, h18.n(linkedHashMap7, "photo_local_id", new o5y(2, 1, "photo_local_id", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP7 = scj.P(ofuVar, "trail_photo_lookup_table");
        if (!r5yVar7.equals(r5yVarP7)) {
            return new evt((byte) 0, n830.f("trail_photo_lookup_table(com.alltrails.infra.trails.offline.entity.TrailPhotoLookup).\n Expected:\n", r5yVar7, "\n Found:\n", r5yVarP7), false);
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap8.put("remote_id", new o5y(0, 1, "remote_id", "INTEGER", null, true));
        linkedHashMap8.put("created_at", new o5y(0, 1, "created_at", "TEXT", null, false));
        linkedHashMap8.put("updated_at", new o5y(0, 1, "updated_at", "TEXT", null, false));
        linkedHashMap8.put(LinkHeader.Parameters.Title, new o5y(0, 1, LinkHeader.Parameters.Title, "TEXT", null, false));
        linkedHashMap8.put("description", new o5y(0, 1, "description", "TEXT", null, false));
        linkedHashMap8.put("location_id", new o5y(0, 1, "location_id", "INTEGER", null, false));
        linkedHashMap8.put("user_local_id", new o5y(0, 1, "user_local_id", "INTEGER", null, false));
        linkedHashMap8.put("local_path", new o5y(0, 1, "local_path", "TEXT", null, false));
        linkedHashMap8.put("like_count", new o5y(0, 1, "like_count", "INTEGER", null, false));
        linkedHashMap8.put("upload_attempt_count", new o5y(0, 1, "upload_attempt_count", "INTEGER", null, false));
        linkedHashMap8.put("is_marked_for_sync", new o5y(0, 1, "is_marked_for_sync", "INTEGER", null, false));
        r5y r5yVar8 = new r5y("trail_photos", linkedHashMap8, h18.n(linkedHashMap8, "is_marked_for_deletion", new o5y(0, 1, "is_marked_for_deletion", "INTEGER", null, false)), new LinkedHashSet());
        r5y r5yVarP8 = scj.P(ofuVar, "trail_photos");
        if (!r5yVar8.equals(r5yVarP8)) {
            return new evt((byte) 0, n830.f("trail_photos(com.alltrails.infra.trails.offline.entity.TrailPhotoEntity).\n Expected:\n", r5yVar8, "\n Found:\n", r5yVarP8), false);
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("user_remote_id", new o5y(1, 1, "user_remote_id", "INTEGER", null, true));
        r5y r5yVar9 = new r5y("blocked_user_table", linkedHashMap9, h18.n(linkedHashMap9, "requires_sync", new o5y(0, 1, "requires_sync", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP9 = scj.P(ofuVar, "blocked_user_table");
        if (!r5yVar9.equals(r5yVarP9)) {
            return new evt((byte) 0, n830.f("blocked_user_table(com.alltrails.infra.db.entity.BlockedUserDbModel).\n Expected:\n", r5yVar9, "\n Found:\n", r5yVarP9), false);
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("_id", new o5y(1, 1, "_id", "INTEGER", null, true));
        linkedHashMap10.put("remote_id", new o5y(0, 1, "remote_id", "INTEGER", null, true));
        linkedHashMap10.put("created_at", new o5y(0, 1, "created_at", "TEXT", null, false));
        linkedHashMap10.put("updated_at", new o5y(0, 1, "updated_at", "TEXT", null, false));
        linkedHashMap10.put("user_id", new o5y(0, 1, "user_id", "INTEGER", null, true));
        linkedHashMap10.put("name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashMap10.put("description", new o5y(0, 1, "description", "TEXT", null, false));
        linkedHashMap10.put(LinkHeader.Parameters.Type, new o5y(0, 1, LinkHeader.Parameters.Type, "TEXT", null, true));
        linkedHashMap10.put("needs_reorder", new o5y(0, 1, "needs_reorder", "INTEGER", null, true));
        linkedHashMap10.put("sort_order", new o5y(0, 1, "sort_order", "INTEGER", null, false));
        linkedHashMap10.put("privacy_level", new o5y(0, 1, "privacy_level", "TEXT", null, true));
        linkedHashMap10.put("isCollaborative", new o5y(0, 1, "isCollaborative", "INTEGER", null, true));
        linkedHashMap10.put("isMarkedForSync", new o5y(0, 1, "isMarkedForSync", "INTEGER", null, true));
        linkedHashMap10.put("isMarkedForDeletion", new o5y(0, 1, "isMarkedForDeletion", "INTEGER", null, true));
        r5y r5yVar10 = new r5y("userlists", linkedHashMap10, h18.n(linkedHashMap10, "ownerId", new o5y(0, 1, "ownerId", "INTEGER", "0", true)), new LinkedHashSet());
        r5y r5yVarP10 = scj.P(ofuVar, "userlists");
        if (!r5yVar10.equals(r5yVarP10)) {
            return new evt((byte) 0, n830.f("userlists(com.alltrails.infra.db.entity.UserListEntity).\n Expected:\n", r5yVar10, "\n Found:\n", r5yVarP10), false);
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("trail_remote_id", new o5y(1, 1, "trail_remote_id", "INTEGER", null, true));
        r5y r5yVar11 = new r5y("trail_hero_images", linkedHashMap11, h18.n(linkedHashMap11, "hero_image_remote_id", new o5y(0, 1, "hero_image_remote_id", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP11 = scj.P(ofuVar, "trail_hero_images");
        if (!r5yVar11.equals(r5yVarP11)) {
            return new evt((byte) 0, n830.f("trail_hero_images(com.alltrails.infra.trails.offline.entity.TrailHeroImageEntity).\n Expected:\n", r5yVar11, "\n Found:\n", r5yVarP11), false);
        }
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("trail_remote_id", new o5y(1, 1, "trail_remote_id", "INTEGER", null, true));
        linkedHashMap12.put("sights", new o5y(0, 1, "sights", "INTEGER", null, true));
        linkedHashMap12.put("months", new o5y(0, 1, "months", "INTEGER", null, true));
        linkedHashMap12.put("latest", new o5y(0, 1, "latest", "INTEGER", null, true));
        r5y r5yVar12 = new r5y("trail_gallery_sections_available", linkedHashMap12, h18.n(linkedHashMap12, "tour", new o5y(0, 1, "tour", "INTEGER", null, true)), new LinkedHashSet());
        r5y r5yVarP12 = scj.P(ofuVar, "trail_gallery_sections_available");
        if (!r5yVar12.equals(r5yVarP12)) {
            return new evt((byte) 0, n830.f("trail_gallery_sections_available(com.alltrails.infra.trails.offline.entity.TrailGallerySectionsAvailableEntity).\n Expected:\n", r5yVar12, "\n Found:\n", r5yVarP12), false);
        }
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap13.put("reviewLocalId", new o5y(0, 1, "reviewLocalId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN5 = h18.n(linkedHashMap13, "ratingReasonUid", new o5y(0, 1, "ratingReasonUid", "TEXT", null, true));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new q5y("index_ReviewRatingReason_reviewLocalId_ratingReasonUid", false, iz4.j("reviewLocalId", "ratingReasonUid"), iz4.j("ASC", "ASC")));
        r5y r5yVar13 = new r5y("ReviewRatingReason", linkedHashMap13, linkedHashSetN5, linkedHashSet5);
        r5y r5yVarP13 = scj.P(ofuVar, "ReviewRatingReason");
        if (!r5yVar13.equals(r5yVarP13)) {
            return new evt((byte) 0, n830.f("ReviewRatingReason(com.alltrails.model.ReviewRatingReason).\n Expected:\n", r5yVar13, "\n Found:\n", r5yVarP13), false);
        }
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap14.put("reviewLocalId", new o5y(0, 1, "reviewLocalId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN6 = h18.n(linkedHashMap14, "parkingConditionUid", new o5y(0, 1, "parkingConditionUid", "TEXT", null, true));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new q5y("index_ReviewParkingCondition_reviewLocalId_parkingConditionUid", false, iz4.j("reviewLocalId", "parkingConditionUid"), iz4.j("ASC", "ASC")));
        r5y r5yVar14 = new r5y("ReviewParkingCondition", linkedHashMap14, linkedHashSetN6, linkedHashSet6);
        r5y r5yVarP14 = scj.P(ofuVar, "ReviewParkingCondition");
        if (!r5yVar14.equals(r5yVarP14)) {
            return new evt((byte) 0, n830.f("ReviewParkingCondition(com.alltrails.model.ReviewParkingCondition).\n Expected:\n", r5yVar14, "\n Found:\n", r5yVarP14), false);
        }
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("local_id", new o5y(1, 1, "local_id", "INTEGER", null, true));
        linkedHashMap15.put("canonical_id", new o5y(0, 1, "canonical_id", "INTEGER", null, false));
        linkedHashMap15.put("canonical_trail_id", new o5y(0, 1, "canonical_trail_id", "INTEGER", null, true));
        linkedHashMap15.put("created_at", new o5y(0, 1, "created_at", "TEXT", null, true));
        linkedHashMap15.put("updated_at", new o5y(0, 1, "updated_at", "TEXT", null, false));
        linkedHashMap15.put("user_remote_id", new o5y(0, 1, "user_remote_id", "INTEGER", null, false));
        linkedHashMap15.put("comment", new o5y(0, 1, "comment", "TEXT", null, false));
        linkedHashMap15.put("comment_original", new o5y(0, 1, "comment_original", "TEXT", null, false));
        linkedHashMap15.put("comment_locale", new o5y(0, 1, "comment_locale", "TEXT", null, false));
        linkedHashMap15.put(HttpHeaders.DATE, new o5y(0, 1, HttpHeaders.DATE, "TEXT", null, true));
        linkedHashMap15.put("rating", new o5y(0, 1, "rating", "INTEGER", null, true));
        linkedHashMap15.put("difficulty", new o5y(0, 1, "difficulty", "INTEGER", null, false));
        linkedHashMap15.put("is_first_review", new o5y(0, 1, "is_first_review", "INTEGER", null, true));
        linkedHashMap15.put("trail_name", new o5y(0, 1, "trail_name", "TEXT", null, true));
        linkedHashMap15.put("review_activity_type_name", new o5y(0, 1, "review_activity_type_name", "TEXT", null, false));
        linkedHashMap15.put("review_activity_type_uid", new o5y(0, 1, "review_activity_type_uid", "TEXT", null, false));
        linkedHashMap15.put("associated_recording_remote_id", new o5y(0, 1, "associated_recording_remote_id", "INTEGER", null, false));
        linkedHashMap15.put("associated_recording_slug", new o5y(0, 1, "associated_recording_slug", "TEXT", null, false));
        linkedHashMap15.put("associated_recording_name", new o5y(0, 1, "associated_recording_name", "TEXT", null, false));
        linkedHashMap15.put("associated_recording_content_privacy", new o5y(0, 1, "associated_recording_content_privacy", "TEXT", null, false));
        linkedHashMap15.put("upvote_count", new o5y(0, 1, "upvote_count", "INTEGER", null, false));
        LinkedHashSet linkedHashSetN7 = h18.n(linkedHashMap15, "current_user_vote_type", new o5y(0, 1, "current_user_vote_type", "TEXT", null, false));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new q5y("index_table_reviews_canonical_id", true, a.c("canonical_id"), a.c("ASC")));
        linkedHashSet7.add(new q5y("index_table_reviews_canonical_trail_id_user_remote_id", false, iz4.j("canonical_trail_id", "user_remote_id"), iz4.j("ASC", "ASC")));
        r5y r5yVar15 = new r5y("table_reviews", linkedHashMap15, linkedHashSetN7, linkedHashSet7);
        r5y r5yVarP15 = scj.P(ofuVar, "table_reviews");
        if (!r5yVar15.equals(r5yVarP15)) {
            return new evt((byte) 0, n830.f("table_reviews(com.alltrails.infra.db.reviews.ReviewDataEntity).\n Expected:\n", r5yVar15, "\n Found:\n", r5yVarP15), false);
        }
        LinkedHashMap linkedHashMap16 = new LinkedHashMap();
        linkedHashMap16.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
        linkedHashMap16.put("reviewLocalId", new o5y(0, 1, "reviewLocalId", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN8 = h18.n(linkedHashMap16, "difficultyReasonUid", new o5y(0, 1, "difficultyReasonUid", "TEXT", null, true));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new q5y("index_ReviewDifficultyReason_reviewLocalId_difficultyReasonUid", false, iz4.j("reviewLocalId", "difficultyReasonUid"), iz4.j("ASC", "ASC")));
        r5y r5yVar16 = new r5y(hra.TableName, linkedHashMap16, linkedHashSetN8, linkedHashSet8);
        r5y r5yVarP16 = scj.P(ofuVar, hra.TableName);
        if (!r5yVar16.equals(r5yVarP16)) {
            return new evt((byte) 0, n830.f("ReviewDifficultyReason(com.alltrails.model.EntityReviewDifficultyReason).\n Expected:\n", r5yVar16, "\n Found:\n", r5yVarP16), false);
        }
        LinkedHashMap linkedHashMap17 = new LinkedHashMap();
        linkedHashMap17.put("review_local_id", new o5y(1, 1, "review_local_id", "INTEGER", null, true));
        linkedHashMap17.put("review_canonical_id", new o5y(0, 1, "review_canonical_id", "INTEGER", null, false));
        linkedHashMap17.put("is_marked_for_sync", new o5y(0, 1, "is_marked_for_sync", "INTEGER", null, true));
        LinkedHashSet linkedHashSetN9 = h18.n(linkedHashMap17, "is_marked_for_deletion", new o5y(0, 1, "is_marked_for_deletion", "INTEGER", null, true));
        linkedHashSetN9.add(new p5y("table_reviews", "CASCADE", "CASCADE", a.c("review_local_id"), a.c("local_id")));
        linkedHashSetN9.add(new p5y("table_reviews", "CASCADE", "CASCADE", a.c("review_canonical_id"), a.c("canonical_id")));
        r5y r5yVar17 = new r5y("table_review_sync_state", linkedHashMap17, linkedHashSetN9, new LinkedHashSet());
        r5y r5yVarP17 = scj.P(ofuVar, "table_review_sync_state");
        if (!r5yVar17.equals(r5yVarP17)) {
            return new evt((byte) 0, n830.f("table_review_sync_state(com.alltrails.infra.db.reviews.ReviewSyncStateEntity).\n Expected:\n", r5yVar17, "\n Found:\n", r5yVarP17), false);
        }
        LinkedHashMap linkedHashMap18 = new LinkedHashMap();
        linkedHashMap18.put("review_local_id", new o5y(1, 1, "review_local_id", "INTEGER", null, true));
        linkedHashMap18.put("obstacle_uid", new o5y(2, 1, "obstacle_uid", "TEXT", null, true));
        LinkedHashSet linkedHashSetN10 = h18.n(linkedHashMap18, "name", new o5y(0, 1, "name", "TEXT", null, true));
        linkedHashSetN10.add(new p5y("table_reviews", "CASCADE", "CASCADE", a.c("review_local_id"), a.c("local_id")));
        r5y r5yVar18 = new r5y("table_review_obstacles", linkedHashMap18, linkedHashSetN10, new LinkedHashSet());
        r5y r5yVarP18 = scj.P(ofuVar, "table_review_obstacles");
        if (!r5yVar18.equals(r5yVarP18)) {
            return new evt((byte) 0, n830.f("table_review_obstacles(com.alltrails.infra.db.reviews.ReviewObstacleEntity).\n Expected:\n", r5yVar18, "\n Found:\n", r5yVarP18), false);
        }
        LinkedHashMap linkedHashMap19 = new LinkedHashMap();
        linkedHashMap19.put("review_local_id", new o5y(1, 1, "review_local_id", "INTEGER", null, true));
        linkedHashMap19.put("reply_canonical_id", new o5y(2, 1, "reply_canonical_id", "INTEGER", null, true));
        linkedHashMap19.put("comment", new o5y(0, 1, "comment", "TEXT", null, true));
        linkedHashMap19.put("comment_original", new o5y(0, 1, "comment_original", "TEXT", null, true));
        linkedHashMap19.put("comment_lang", new o5y(0, 1, "comment_lang", "TEXT", null, true));
        LinkedHashSet linkedHashSetN11 = h18.n(linkedHashMap19, "created", new o5y(0, 1, "created", "TEXT", null, true));
        linkedHashSetN11.add(new p5y("table_reviews", "CASCADE", "CASCADE", a.c("review_local_id"), a.c("local_id")));
        r5y r5yVar19 = new r5y("table_review_replies", linkedHashMap19, linkedHashSetN11, new LinkedHashSet());
        r5y r5yVarP19 = scj.P(ofuVar, "table_review_replies");
        return !r5yVar19.equals(r5yVarP19) ? new evt((byte) 0, n830.f("table_review_replies(com.alltrails.infra.db.reviews.ReviewReplyEntity).\n Expected:\n", r5yVar19, "\n Found:\n", r5yVarP19), false) : new evt((byte) 0, null, true);
    }

    @Override // defpackage.mkg
    public final void a(ofu ofuVar) {
        switch (this.d) {
            case 0:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_area` (`areaId` INTEGER NOT NULL, `name` TEXT NOT NULL, `mapboxDownloadRegionKey` TEXT NOT NULL, `areaBoundaryGeometry` TEXT NOT NULL DEFAULT '', `mapResolutionCategory` TEXT NOT NULL DEFAULT 'Zoom0to16', `layer` TEXT NOT NULL DEFAULT 'alltrailsv2_vector', PRIMARY KEY(`areaId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_landmark_lens_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `subType` TEXT NOT NULL, `typeLabel` TEXT, `popularity` REAL, `hasProfilePhoto` INTEGER NOT NULL DEFAULT true, `category` TEXT, `locationLabel` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_canonical_landmark_lens_poi_id` ON `table_landmark_lens_poi` (`canonical_landmark_lens_poi_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_latitude` ON `table_landmark_lens_poi` (`latitude`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_poi_longitude` ON `table_landmark_lens_poi` (`longitude`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_download` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `northeast_latitude` REAL NOT NULL, `northeast_longitude` REAL NOT NULL, `southwest_latitude` REAL NOT NULL, `southwest_longitude` REAL NOT NULL, `trigger` TEXT, `size_bytes` INTEGER, `download_completed_at` INTEGER)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_landmark_lens_download__rowId` ON `table_landmark_lens_download` (`_rowId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_download_name` ON `table_landmark_lens_download` (`name`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_dem_tile_download` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `zoom` REAL NOT NULL, `x` REAL NOT NULL, `y` REAL NOT NULL, `source` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_dem_tile_download__rowId` ON `table_dem_tile_download` (`_rowId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_zoom` ON `table_dem_tile_download` (`zoom`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_x` ON `table_dem_tile_download` (`x`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_dem_tile_download_y` ON `table_dem_tile_download` (`y`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_join_dem_tile` (`download_id` INTEGER NOT NULL, `dem_tile_id` INTEGER NOT NULL, PRIMARY KEY(`download_id`, `dem_tile_id`), FOREIGN KEY(`download_id`) REFERENCES `table_landmark_lens_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`dem_tile_id`) REFERENCES `table_dem_tile_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_dem_tile_download_id` ON `table_landmark_lens_join_dem_tile` (`download_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_dem_tile_dem_tile_id` ON `table_landmark_lens_join_dem_tile` (`dem_tile_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_landmark_lens_join_poi` (`download_id` INTEGER NOT NULL, `poi_id` INTEGER NOT NULL, PRIMARY KEY(`download_id`, `poi_id`), FOREIGN KEY(`download_id`) REFERENCES `table_landmark_lens_download`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`poi_id`) REFERENCES `table_landmark_lens_poi`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_poi_download_id` ON `table_landmark_lens_join_poi` (`download_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_landmark_lens_join_poi_poi_id` ON `table_landmark_lens_join_poi` (`poi_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_id` INTEGER, `default_name` TEXT, `image_file_name` TEXT NOT NULL, `image_file_name_compressed` TEXT, `datetime_millis` INTEGER, `trail_id` INTEGER, `name` TEXT, `rating` REAL, `difficulty` INTEGER, `distance_meters` REAL, `latitude` REAL, `longitude` REAL, `elevation` REAL, `created_at_millis` INTEGER, `status` TEXT)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_observation_canonical_id` ON `table_observation` (`canonical_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_suggestion` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_suggestion_id` INTEGER, `observation_local_id` INTEGER NOT NULL, `probability` REAL NOT NULL, `display_name` TEXT NOT NULL, `sub_title` TEXT, `text` TEXT, `citation` TEXT, `citation_source` TEXT, `family` TEXT, `genus` TEXT, `title` TEXT, `description` TEXT, `descriptionInRequestedLanguage` INTEGER, FOREIGN KEY(`observation_local_id`) REFERENCES `table_observation`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_suggestion_image` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `observation_suggestion_local_id` INTEGER NOT NULL, `url` TEXT NOT NULL, `citation` TEXT, `citation_source` TEXT, FOREIGN KEY(`observation_suggestion_local_id`) REFERENCES `table_observation_suggestion`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_observation_stats` (`id` INTEGER NOT NULL, `sightings` INTEGER NOT NULL DEFAULT 0, `species` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `_canonicalParkId` INTEGER NOT NULL, `slug` TEXT, `expirationId` INTEGER, `schemaVersion` INTEGER NOT NULL DEFAULT 1, `parkPageContentJsonString` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_alerts_page` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `expirationId` INTEGER, `schemaVersion` INTEGER NOT NULL, `parkAlertsPageContentJsonString` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_visitor_info_page` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `expirationId` INTEGER, `resourceType` TEXT, `schemaVersion` INTEGER NOT NULL, `parkVisitorInfoContentJsonString` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_gallery_photos` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `canonicalPhotoId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_top_sight_photos` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalParkId` INTEGER NOT NULL, `canonicalTopSightId` INTEGER NOT NULL, `topSightName` TEXT NOT NULL, `canonicalPhotoId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_bounds` (`park_canonical_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `radius` REAL NOT NULL, `asset_name` TEXT, PRIMARY KEY(`park_canonical_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_stamp` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `park_name` TEXT NOT NULL, `asset_name` TEXT NOT NULL, `visited` INTEGER NOT NULL, `share_asset_order` INTEGER)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_park_stamp_park_canonical_id` ON `table_park_stamp` (`park_canonical_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_park_stamp_activity` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `activity_map_id` INTEGER NOT NULL, FOREIGN KEY(`park_canonical_id`) REFERENCES `table_park_stamp`(`park_canonical_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_welcome_to_park_views` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `park_canonical_id` INTEGER NOT NULL, `viewed_on_millis` INTEGER NOT NULL, `name` TEXT NOT NULL DEFAULT '', `welcome_title` TEXT NOT NULL DEFAULT '', `welcome_sub_title` TEXT NOT NULL DEFAULT '', `asset_name` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_poi` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_poi_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `poiType` TEXT NOT NULL, `poiTypeLabel` TEXT, `popularity` REAL, `hasProfilePhoto` INTEGER NOT NULL DEFAULT true, `category` TEXT, `locationLabel` TEXT, `descriptionText` TEXT, `descriptionAttribution` TEXT, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_canonical_poi_id` ON `table_poi` (`canonical_poi_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_poi_latitude` ON `table_poi` (`latitude`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_poi_longitude` ON `table_poi` (`longitude`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_poi_trail_nearby` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `map_id` INTEGER NOT NULL DEFAULT 0, `name` TEXT NOT NULL, `rating` REAL NOT NULL, `length` REAL NOT NULL, `difficulty` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_poi_trail_nearby_canonical_trail_id` ON `table_poi_trail_nearby` (`canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_route_directions` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_map_id` INTEGER NOT NULL, `direction` TEXT NOT NULL, `index` INTEGER NOT NULL, `lastFetchedTimeSeconds` INTEGER NOT NULL, `navigationDescription` TEXT, `distanceFromStart` REAL NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitudeHAE` REAL, `navigationType` TEXT, `poiCanonicalId` INTEGER)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_route_directions_canonical_map_id_direction_index` ON `table_route_directions` (`canonical_map_id`, `direction`, `index`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_pois_last_fetched_time` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `lastFetchedTime` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_trail_pois_last_fetched_time_canonical_trail_id` ON `table_trail_pois_last_fetched_time` (`canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_poi_display_hints` (`canonical_trail_id` INTEGER NOT NULL, `display_count` INTEGER, `pagination_message` TEXT, PRIMARY KEY(`canonical_trail_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_remote_key` (`id` INTEGER NOT NULL, `next_page` TEXT NOT NULL, `last_updated_millis` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_navigator_climb` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `index` TEXT NOT NULL, `canonical_map_id` INTEGER NOT NULL, `type` TEXT NOT NULL, `difficulty` TEXT NOT NULL, `total_distance_meters` REAL NOT NULL, `total_gain_meters` REAL NOT NULL, `start_percent` REAL NOT NULL, `end_percent` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_navigator_climb_canonical_map_id_index` ON `table_navigator_climb` (`canonical_map_id`, `index`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_permit` (`trail_id` INTEGER NOT NULL, `permit_json` TEXT NOT NULL, `json_version` INTEGER NOT NULL, `reminders_user_id` INTEGER NOT NULL, PRIMARY KEY(`trail_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_poi_to_review` (`canonical_poi_id` INTEGER NOT NULL, `canonical_review_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_poi_id`, `canonical_review_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_poi_to_poi_trail_nearby` (`canonical_poi_id` INTEGER NOT NULL, `canonical_trail_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_poi_id`, `canonical_trail_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`canonical_trail_id`) REFERENCES `table_poi_trail_nearby`(`canonical_trail_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_poi_to_poi_trail_nearby_canonical_poi_id_canonical_trail_id` ON `table_join_poi_to_poi_trail_nearby` (`canonical_poi_id`, `canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_trail_to_on_trail_poi` (`canonical_trail_id` INTEGER NOT NULL, `canonical_poi_id` INTEGER NOT NULL, PRIMARY KEY(`canonical_trail_id`, `canonical_poi_id`), FOREIGN KEY(`canonical_poi_id`) REFERENCES `table_poi`(`canonical_poi_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_to_on_trail_poi_canonical_trail_id_canonical_poi_id` ON `table_join_trail_to_on_trail_poi` (`canonical_trail_id`, `canonical_poi_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_area_to_trail` (`areaId` INTEGER NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`areaId`, `_canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_area_to_trail__canonicalTrailId_areaId` ON `table_join_area_to_trail` (`_canonicalTrailId`, `areaId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_address` (`_addressId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `coordinateId` INTEGER NOT NULL, `cityId` INTEGER, `cityName` TEXT, `countryId` TEXT, `countryName` TEXT, `regionId` TEXT, `regionName` TEXT, `postalCode` TEXT, `addr1` TEXT, `addr2` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_coordinate` (`_coordinateId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_expiration` (`_expirationId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timeCreatedMsFromUnixEpoch` INTEGER, `timeUpdatedMsFromUnixEpoch` INTEGER, `expiryInSeconds` INTEGER)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_photo` (`_photoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalPhotoId` INTEGER, `title` TEXT NOT NULL, `description` TEXT NOT NULL, `photoHash` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_address_to_coordinate` (`_addressId` INTEGER NOT NULL, `_coordinateId` INTEGER NOT NULL, PRIMARY KEY(`_addressId`, `_coordinateId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_address_to_coordinate__addressId__coordinateId` ON `table_join_address_to_coordinate` (`_addressId`, `_coordinateId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_park_to_trail` (`_canonicalParkId` INTEGER NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalParkId`, `_canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_park_to_trail__canonicalTrailId__canonicalParkId` ON `table_join_park_to_trail` (`_canonicalTrailId`, `_canonicalParkId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `_canonicalTrailId` INTEGER NOT NULL, `expirationId` INTEGER, `coordinateId` INTEGER NOT NULL DEFAULT 0, `profilePhotoId` INTEGER, `mapId` INTEGER, `algoliaObjectId` TEXT, `algoliaQueryId` TEXT, `name` TEXT, `nameWithoutTags` TEXT, `overview` TEXT, `description` TEXT, `descriptionHtml` TEXT, `rating` TEXT, `difficulty` TEXT, `length` TEXT, `slug` TEXT, `routeTypeIdentifier` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_alerts` (`canonicalTrailId` INTEGER NOT NULL, `alertId` INTEGER NOT NULL, `type` TEXT NOT NULL, `objectId` INTEGER, `creatorId` INTEGER, `status` TEXT NOT NULL, `title` TEXT NOT NULL, `shortName` TEXT NOT NULL, `content` TEXT NOT NULL, `alertType` TEXT NOT NULL, `applyToNewTrails` INTEGER, `applyToAreaPage` INTEGER, `startDate` TEXT, `endDate` TEXT, `recursAnnually` INTEGER, `updatedAt` TEXT, `lastUpdatedBy` INTEGER, `source` INTEGER, PRIMARY KEY(`canonicalTrailId`, `alertId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_area` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `type` TEXT, `coordinateId` INTEGER NOT NULL DEFAULT 0, `addressId` INTEGER, `areaName` TEXT, `slug` TEXT, `mapUrl` TEXT, `popularity` REAL, `trailCount` INTEGER, `reviewCount` INTEGER, `photoCount` INTEGER, `trackCount` INTEGER, `canonicalId` INTEGER NOT NULL DEFAULT 0, `areaDisplayName` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_aspect_counts` (`_countsId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `completed` INTEGER NOT NULL, `photo` INTEGER NOT NULL, `review` INTEGER NOT NULL, `track` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_extended_info` (`_extendedInfoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `description` TEXT, `gettingThere` TEXT, `parkingFacilities` TEXT, `contactInfo` TEXT, `tips` TEXT, `accessibility` TEXT, `lowCellService` INTEGER NOT NULL DEFAULT false, `hasVisitations` INTEGER NOT NULL DEFAULT false)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_metadata` (`_metadataId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `detailLevel` INTEGER NOT NULL, `createdAt` TEXT NOT NULL DEFAULT '', `retrievedAt` TEXT NOT NULL DEFAULT '', `updatedAt` TEXT NOT NULL DEFAULT '', `status` TEXT NOT NULL DEFAULT '', `hideSummary` INTEGER NOT NULL DEFAULT false)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_rating_breakdown` (`_trailRatingBreakdownId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL DEFAULT 0, `popularity` REAL NOT NULL, `numStars1` INTEGER NOT NULL, `numStars2` INTEGER NOT NULL, `numStars3` INTEGER NOT NULL, `numStars4` INTEGER NOT NULL, `numStars5` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_stats_activity` (`_statsActivityId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `activityId` INTEGER NOT NULL DEFAULT -1, `canonicalTrailId` INTEGER NOT NULL, `difficulty` INTEGER NOT NULL, `durationInMinutes` REAL NOT NULL, `seasonStartMonth` INTEGER NOT NULL, `seasonEndMonth` INTEGER NOT NULL, `rating` REAL NOT NULL, `visitorUsage` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_stats_geo` (`_statsGeoId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `lengthInMeters` REAL NOT NULL, `elevationStartInMeters` REAL NOT NULL, `elevationMaxInMeters` REAL NOT NULL, `elevationGainInMeters` REAL NOT NULL, `durationInMinutes` REAL, `averageTimeToComplete` TEXT, `averageTimeToCompleteUnit` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_tags` (`_trailTagId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `trailId` INTEGER NOT NULL, `tagName` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations` (`canonicalTrailId` INTEGER NOT NULL, `dailyTotalActivities` INTEGER NOT NULL, `dailyRangeMin` REAL NOT NULL, `dailyRangeMax` REAL NOT NULL, `monthlyTotalActivities` INTEGER NOT NULL, `monthlyRangeMin` REAL NOT NULL, `monthlyRangeMax` REAL NOT NULL, `footer` TEXT NOT NULL, PRIMARY KEY(`canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_busy_labels_token` (`_tokenId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `token` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_trail_visitations_busy_labels_token_token` ON `table_trail_visitations_busy_labels_token` (`token`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_trail_visitations_to_busy_labels_token` (`canonicalTrailId` INTEGER NOT NULL, `tokenId` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_visitations_to_busy_labels_token_tokenId_canonicalTrailId` ON `table_join_trail_visitations_to_busy_labels_token` (`tokenId`, `canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_daily_entries` (`canonicalTrailId` INTEGER NOT NULL, `dayOfWeek` INTEGER NOT NULL, `hourOfDay` INTEGER NOT NULL, `normalizedValue` REAL NOT NULL, `busyLabelIndex` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `dayOfWeek`, `hourOfDay`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_visitations_monthly_entries` (`canonicalTrailId` INTEGER NOT NULL, `month` INTEGER NOT NULL, `normalizedValue` REAL NOT NULL, `busyLabelIndex` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `month`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_trail_to_photo` (`_canonicalTrailId` INTEGER NOT NULL, `_photoId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalTrailId`, `_photoId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_trail_to_photo__photoId__canonicalTrailId` ON `table_join_trail_to_photo` (`_photoId`, `_canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_reviews_to_trails` (`_canonicalTrailId` INTEGER NOT NULL, `_reviewId` INTEGER NOT NULL, `expirationId` INTEGER NOT NULL, PRIMARY KEY(`_canonicalTrailId`, `_reviewId`))");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_join_reviews_to_trails__reviewId__canonicalTrailId` ON `table_join_reviews_to_trails` (`_reviewId`, `_canonicalTrailId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_parents` (`canonicalTrailId` INTEGER NOT NULL, `parentCanonicalTrailId` INTEGER NOT NULL, `name` TEXT NOT NULL, `slug` TEXT NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `parentCanonicalTrailId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_trail_children` (`canonicalTrailId` INTEGER NOT NULL, `childCanonicalTrailId` INTEGER NOT NULL, `slug` TEXT NOT NULL, `verifiedMapId` INTEGER, `position` INTEGER NOT NULL, PRIMARY KEY(`canonicalTrailId`, `childCanonicalTrailId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b8b6052838c494ccbc8dc81f1b2f3d58')");
                break;
            case 1:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_area_download_request` (`_rowId` INTEGER NOT NULL, `areaName` TEXT NOT NULL, `areaBoundaryGeometry` TEXT NOT NULL, `mapResolutionCategory` TEXT NOT NULL, `workerId` TEXT NOT NULL DEFAULT '', `layer` TEXT NOT NULL, `downloadStatus` TEXT NOT NULL, `attempts` INTEGER NOT NULL, `expirationTimestamp` INTEGER NOT NULL, PRIMARY KEY(`_rowId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_area_download_request_trails` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonicalTrailId` INTEGER NOT NULL, `areaDownloadRequestId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_smart_download` (`canonicalTrailId` INTEGER NOT NULL, `lastAccessedTimestamp` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`canonicalTrailId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '70d67b13c77287e7784673166d6a50dd')");
                break;
            case 2:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_log_session` (`sessionId` INTEGER NOT NULL, `processId` TEXT NOT NULL, `threadId` TEXT NOT NULL, `startTimeMs` INTEGER NOT NULL, `endTimeMs` INTEGER NOT NULL, `logModelVersion` TEXT NOT NULL, `appState` TEXT NOT NULL, `startMode` TEXT NOT NULL, PRIMARY KEY(`sessionId`))", ofuVar, "CREATE TABLE IF NOT EXISTS `table_log_event` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sessionId` INTEGER NOT NULL, `spanId` TEXT, `timestamp` INTEGER NOT NULL, `message` TEXT NOT NULL, `metadata` TEXT, `logLevel` INTEGER NOT NULL, `subsystem` TEXT NOT NULL, `category` TEXT NOT NULL, `sourceInfo_file` TEXT NOT NULL, `sourceInfo_function` TEXT NOT NULL, `sourceInfo_line` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_log_property` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `key` TEXT NOT NULL, `value` TEXT, `subsystem` TEXT NOT NULL, `category` TEXT NOT NULL, `scope` TEXT NOT NULL, `sessionId` INTEGER, `processId` TEXT, `threadId` TEXT, `sourceInfo_file` TEXT NOT NULL, `sourceInfo_function` TEXT NOT NULL, `sourceInfo_line` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_log_property_scope_key` ON `table_log_property` (`scope`, `key`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_log_location` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sessionId` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `locationTimestamp` INTEGER NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `altitude` REAL NOT NULL, `horizontalAccuracy` REAL, `verticalAccuracy` REAL, `speed` REAL, `speedAccuracy` REAL, `course` REAL, `courseAccuracy` REAL, `heading` REAL, `headingAccuracy` REAL, `classification` TEXT NOT NULL, `classificationId` TEXT, `segmentIndex` INTEGER, `metadata` TEXT, `subsystem` TEXT NOT NULL, `category` TEXT NOT NULL, `logLevel` INTEGER NOT NULL, `sourceInfo_file` TEXT NOT NULL, `sourceInfo_function` TEXT NOT NULL, `sourceInfo_line` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_log_span` (`sessionId` INTEGER NOT NULL, `spanId` TEXT NOT NULL, `spanName` TEXT NOT NULL, `parentSpanId` TEXT, `startTimeMs` INTEGER NOT NULL, `endTimeMs` INTEGER NOT NULL, `metadata` TEXT, `logLevel` INTEGER NOT NULL, `subsystem` TEXT NOT NULL, `category` TEXT NOT NULL, `cancelled` INTEGER NOT NULL, `startSource_file` TEXT NOT NULL, `startSource_function` TEXT NOT NULL, `startSource_line` INTEGER NOT NULL, `endSource_file` TEXT, `endSource_function` TEXT, `endSource_line` INTEGER, PRIMARY KEY(`sessionId`, `spanId`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a5758ddeb877b411244fac7b188f574c')");
                break;
            case 3:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `STORE_TILE` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `LAYER_UID` TEXT NOT NULL, `X` INTEGER NOT NULL, `Y` INTEGER NOT NULL, `ZOOM` INTEGER NOT NULL, `SCALE` INTEGER NOT NULL, `DOWNLOAD_STATUS` INTEGER NOT NULL, `DOWNLOAD_FAILURE` INTEGER NOT NULL, `DOWNLOAD_ATTEMPTS` INTEGER NOT NULL, `IMAGE_DATA` BLOB, `IMAGE_BYTE_COUNT` INTEGER NOT NULL, `CREATED_AT` TEXT, `LAST_ACCESSED_AT` TEXT)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `IDX_STORE_TILE_LAYER_UID_X_Y_ZOOM_SCALE` ON `STORE_TILE` (`LAYER_UID`, `X`, `Y`, `ZOOM`, `SCALE`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `MAP_LOCAL_ID` INTEGER NOT NULL, `LAYER_UID` TEXT NOT NULL, `DOWNLOAD_STATUS` INTEGER NOT NULL, `STORE_TYPE` INTEGER NOT NULL, `TOP_LEFT_LATITUDE` REAL NOT NULL, `TOP_LEFT_LONGITUDE` REAL NOT NULL, `BOTTOM_RIGHT_LATITUDE` REAL NOT NULL, `BOTTOM_RIGHT_LONGITUDE` REAL NOT NULL, `analyticsDownloadId` TEXT NOT NULL, `attempts` INTEGER NOT NULL, `mapRemoteId` INTEGER, `mapboxStyleId` TEXT)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `IDX_MAP_LAYER_DOWNLOAD_MAP_LOCAL_ID_LAYER_UID` ON `MAP_LAYER_DOWNLOAD` (`MAP_LOCAL_ID`, `LAYER_UID`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `IDX_MAP_LAYER_DOWNLOAD_DOWNLOAD_STATUS` ON `MAP_LAYER_DOWNLOAD` (`DOWNLOAD_STATUS`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_METADATA` (`mapLocalId` INTEGER NOT NULL, `mapDownloadedTimestamp` INTEGER NOT NULL, `lastViewedTimestamp` INTEGER NOT NULL, `styleUID` TEXT NOT NULL, PRIMARY KEY(`mapLocalId`, `styleUID`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_TILE` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `TILE_LOCAL_ID` INTEGER NOT NULL, `MAP_LAYER_DOWNLOAD_LOCAL_ID` INTEGER NOT NULL, FOREIGN KEY(`MAP_LAYER_DOWNLOAD_LOCAL_ID`) REFERENCES `MAP_LAYER_DOWNLOAD`(`_id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`TILE_LOCAL_ID`) REFERENCES `STORE_TILE`(`_id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `IDX_MAP_LAYER_DOWNLOAD_TILE_TILE_LOCAL_ID_MAP_LAYER_DOWNLOAD_LOCAL_ID` ON `MAP_LAYER_DOWNLOAD_TILE` (`TILE_LOCAL_ID`, `MAP_LAYER_DOWNLOAD_LOCAL_ID`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `MAP_LAYER_DOWNLOAD_BUNDLE` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mapLayerDownloadId` INTEGER NOT NULL, `mapBundleKey` TEXT NOT NULL, `status` TEXT NOT NULL, `completionFraction` REAL NOT NULL, `size` INTEGER)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_MAP_LAYER_DOWNLOAD_BUNDLE_mapLayerDownloadId` ON `MAP_LAYER_DOWNLOAD_BUNDLE` (`mapLayerDownloadId`)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_MAP_LAYER_DOWNLOAD_BUNDLE_mapBundleKey` ON `MAP_LAYER_DOWNLOAD_BUNDLE` (`mapBundleKey`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1ce6c3a5de152a72fa0fd6882856401d')");
                break;
            case 4:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_condition_report` (`_rowId` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uid` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestampMillis` INTEGER, `geoServiceId` INTEGER, `source` TEXT, `sourceId` INTEGER, `userId` INTEGER, `mapRemoteId` INTEGER, `trailId` INTEGER, `expiresAtMillis` INTEGER, `reportedByType` TEXT)", ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_condition_report_latitude_longitude` ON `table_condition_report` (`latitude`, `longitude`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_join_map_to_condition_report` (`map_local_id` INTEGER NOT NULL, `condition_report_row_id` INTEGER NOT NULL, PRIMARY KEY(`map_local_id`, `condition_report_row_id`), FOREIGN KEY(`condition_report_row_id`) REFERENCES `table_condition_report`(`_rowId`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a29446862f1bd5531b15907c675cd559')");
                break;
            case 5:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `lifelines` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `dataUid` TEXT NOT NULL, `remoteId` INTEGER, `mapRemoteId` INTEGER, `startTime` TEXT NOT NULL, `endTime` TEXT, `timeMarkedSafe` TEXT, `activityUid` TEXT NOT NULL, `sessionUrl` TEXT)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_lifelines_remoteId` ON `lifelines` (`remoteId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '71d36257d6aaafef511024c339ee3ab2')");
                break;
            case 6:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `tiles` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `url_template` TEXT NOT NULL, `pixel_ratio` INTEGER NOT NULL, `z` INTEGER NOT NULL, `x` INTEGER NOT NULL, `y` INTEGER NOT NULL, `expires` INTEGER, `modified` INTEGER, `etag` TEXT, `data` BLOB, `compressed` INTEGER NOT NULL DEFAULT 0, `accessed` INTEGER NOT NULL, `must_revalidate` INTEGER NOT NULL DEFAULT 0)", ofuVar, "CREATE INDEX IF NOT EXISTS `tiles_url_template` ON `tiles` (`url_template`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `tiles_accessed` ON `tiles` (`accessed`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9ea53b67ff01665eaab02fa48b7dbbe1')");
                break;
            default:
                h18.q(ofuVar, ofuVar, "CREATE TABLE IF NOT EXISTS `table_community_ratings` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_trail_id` INTEGER NOT NULL, `created_at` TEXT NOT NULL, `updated_at` TEXT, `displayDifficulty` TEXT NOT NULL, `averageDifficultyPercentage` REAL NOT NULL, `easy_count` INTEGER NOT NULL, `easy_percentage` REAL NOT NULL, `moderate_count` INTEGER NOT NULL, `moderate_percentage` REAL NOT NULL, `hard_count` INTEGER NOT NULL, `hard_percentage` REAL NOT NULL, `strenuous_count` INTEGER NOT NULL, `strenuous_percentage` REAL NOT NULL)", ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_community_ratings_canonical_trail_id` ON `table_community_ratings` (`canonical_trail_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `MapObstacle` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mapLocalId` INTEGER NOT NULL, `trailAttributeId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_MapObstacle_mapLocalId_trailAttributeId` ON `MapObstacle` (`mapLocalId`, `trailAttributeId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `UserListItem2` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remoteId` INTEGER, `listLocalId` INTEGER NOT NULL, `type` TEXT NOT NULL, `itemRemoteId` INTEGER, `itemLocalId` INTEGER, `sortOrder` INTEGER NOT NULL, `markedForSync` INTEGER NOT NULL, `markedForDeletion` INTEGER NOT NULL, `createdAt` TEXT, `updatedAt` TEXT)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_UserListItem2_listLocalId` ON `UserListItem2` (`listLocalId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_UserListItem2_remoteId` ON `UserListItem2` (`remoteId`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_UserListItem2_markedForSync` ON `UserListItem2` (`markedForSync`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_UserListItem2_markedForDeletion` ON `UserListItem2` (`markedForDeletion`)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_UserListItem2_itemLocalId_itemRemoteId_type_listLocalId` ON `UserListItem2` (`itemLocalId`, `itemRemoteId`, `type`, `listLocalId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `SearchHistoryItem` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `subtext` TEXT NOT NULL, `type` TEXT NOT NULL, `algoliaId` TEXT NOT NULL, `created_at` INTEGER NOT NULL, `subType` TEXT, `filterAttribute` TEXT, `guideSearchInfo` TEXT, `relatedGuides` TEXT, `areaType` TEXT, `stateName` TEXT, `countryName` TEXT, `reviewItem` TEXT, `sponsoredListInfo` TEXT, `exploreCollectionInfo` TEXT)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `UserFavoriteActivity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userLocalId` INTEGER NOT NULL, `trailAttributeId` INTEGER NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_UserFavoriteActivity_userLocalId_trailAttributeId` ON `UserFavoriteActivity` (`userLocalId`, `trailAttributeId`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `UserDefaultPrivacyLevel` (`privacyPreferenceType` TEXT NOT NULL, `privacyPreferenceLevel` TEXT NOT NULL, PRIMARY KEY(`privacyPreferenceType`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `trail_photo_lookup_table` (`trail_local_id` INTEGER NOT NULL, `photo_local_id` INTEGER NOT NULL, PRIMARY KEY(`trail_local_id`, `photo_local_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `trail_photos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remote_id` INTEGER NOT NULL, `created_at` TEXT, `updated_at` TEXT, `title` TEXT, `description` TEXT, `location_id` INTEGER, `user_local_id` INTEGER, `local_path` TEXT, `like_count` INTEGER, `upload_attempt_count` INTEGER, `is_marked_for_sync` INTEGER, `is_marked_for_deletion` INTEGER)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `blocked_user_table` (`user_remote_id` INTEGER NOT NULL, `requires_sync` INTEGER NOT NULL, PRIMARY KEY(`user_remote_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `userlists` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `remote_id` INTEGER NOT NULL, `created_at` TEXT, `updated_at` TEXT, `user_id` INTEGER NOT NULL, `name` TEXT NOT NULL, `description` TEXT, `type` TEXT NOT NULL, `needs_reorder` INTEGER NOT NULL, `sort_order` INTEGER, `privacy_level` TEXT NOT NULL, `isCollaborative` INTEGER NOT NULL, `isMarkedForSync` INTEGER NOT NULL, `isMarkedForDeletion` INTEGER NOT NULL, `ownerId` INTEGER NOT NULL DEFAULT 0)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `trail_hero_images` (`trail_remote_id` INTEGER NOT NULL, `hero_image_remote_id` INTEGER NOT NULL, PRIMARY KEY(`trail_remote_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `trail_gallery_sections_available` (`trail_remote_id` INTEGER NOT NULL, `sights` INTEGER NOT NULL, `months` INTEGER NOT NULL, `latest` INTEGER NOT NULL, `tour` INTEGER NOT NULL, PRIMARY KEY(`trail_remote_id`))");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `ReviewRatingReason` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `ratingReasonUid` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_ReviewRatingReason_reviewLocalId_ratingReasonUid` ON `ReviewRatingReason` (`reviewLocalId`, `ratingReasonUid`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `ReviewParkingCondition` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `parkingConditionUid` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_ReviewParkingCondition_reviewLocalId_parkingConditionUid` ON `ReviewParkingCondition` (`reviewLocalId`, `parkingConditionUid`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_reviews` (`local_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `canonical_id` INTEGER, `canonical_trail_id` INTEGER NOT NULL, `created_at` TEXT NOT NULL, `updated_at` TEXT, `user_remote_id` INTEGER, `comment` TEXT, `comment_original` TEXT, `comment_locale` TEXT, `date` TEXT NOT NULL, `rating` INTEGER NOT NULL, `difficulty` INTEGER, `is_first_review` INTEGER NOT NULL, `trail_name` TEXT NOT NULL, `review_activity_type_name` TEXT, `review_activity_type_uid` TEXT, `associated_recording_remote_id` INTEGER, `associated_recording_slug` TEXT, `associated_recording_name` TEXT, `associated_recording_content_privacy` TEXT, `upvote_count` INTEGER, `current_user_vote_type` TEXT)");
                p2j.K(ofuVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_table_reviews_canonical_id` ON `table_reviews` (`canonical_id`)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_table_reviews_canonical_trail_id_user_remote_id` ON `table_reviews` (`canonical_trail_id`, `user_remote_id`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `ReviewDifficultyReason` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `reviewLocalId` INTEGER NOT NULL, `difficultyReasonUid` TEXT NOT NULL)");
                p2j.K(ofuVar, "CREATE INDEX IF NOT EXISTS `index_ReviewDifficultyReason_reviewLocalId_difficultyReasonUid` ON `ReviewDifficultyReason` (`reviewLocalId`, `difficultyReasonUid`)");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_review_sync_state` (`review_local_id` INTEGER NOT NULL, `review_canonical_id` INTEGER, `is_marked_for_sync` INTEGER NOT NULL, `is_marked_for_deletion` INTEGER NOT NULL, PRIMARY KEY(`review_local_id`), FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`review_canonical_id`) REFERENCES `table_reviews`(`canonical_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_review_obstacles` (`review_local_id` INTEGER NOT NULL, `obstacle_uid` TEXT NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`review_local_id`, `obstacle_uid`), FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS `table_review_replies` (`review_local_id` INTEGER NOT NULL, `reply_canonical_id` INTEGER NOT NULL, `comment` TEXT NOT NULL, `comment_original` TEXT NOT NULL, `comment_lang` TEXT NOT NULL, `created` TEXT NOT NULL, PRIMARY KEY(`review_local_id`, `reply_canonical_id`), FOREIGN KEY(`review_local_id`) REFERENCES `table_reviews`(`local_id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                p2j.K(ofuVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                p2j.K(ofuVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ed2a9b6b423a8e666cf009f69ffb8b3d')");
                break;
        }
    }

    @Override // defpackage.mkg
    public final void b(ofu ofuVar) {
        switch (this.d) {
            case 0:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `table_area`", ofuVar, "DROP TABLE IF EXISTS `table_landmark_lens_poi`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_landmark_lens_download`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_dem_tile_download`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_landmark_lens_join_dem_tile`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_landmark_lens_join_poi`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_observation`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_observation_suggestion`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_observation_suggestion_image`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_observation_stats`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_alerts_page`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_visitor_info_page`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_gallery_photos`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_top_sight_photos`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_bounds`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_stamp`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_park_stamp_activity`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_welcome_to_park_views`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_poi`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_poi_trail_nearby`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_route_directions`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_pois_last_fetched_time`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_poi_display_hints`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_remote_key`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_navigator_climb`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_permit`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_poi_to_review`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_poi_to_poi_trail_nearby`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_trail_to_on_trail_poi`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_area_to_trail`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_address`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_coordinate`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_expiration`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_photo`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_address_to_coordinate`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_park_to_trail`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_alerts`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_area`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_aspect_counts`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_extended_info`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_metadata`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_rating_breakdown`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_stats_activity`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_stats_geo`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_tags`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_visitations`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_visitations_busy_labels_token`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_trail_visitations_to_busy_labels_token`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_visitations_daily_entries`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_visitations_monthly_entries`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_trail_to_photo`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_join_reviews_to_trails`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_parents`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_trail_children`");
                break;
            case 1:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `table_area_download_request`", ofuVar, "DROP TABLE IF EXISTS `table_join_area_download_request_trails`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_smart_download`");
                break;
            case 2:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `table_log_session`", ofuVar, "DROP TABLE IF EXISTS `table_log_event`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_log_property`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_log_location`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_log_span`");
                break;
            case 3:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `STORE_TILE`", ofuVar, "DROP TABLE IF EXISTS `MAP_LAYER_DOWNLOAD`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `MAP_LAYER_DOWNLOAD_METADATA`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `MAP_LAYER_DOWNLOAD_TILE`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `MAP_LAYER_DOWNLOAD_BUNDLE`");
                break;
            case 4:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `table_condition_report`", ofuVar, "DROP TABLE IF EXISTS `table_join_map_to_condition_report`");
                break;
            case 5:
                ofuVar.getClass();
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `lifelines`");
                break;
            case 6:
                ofuVar.getClass();
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `tiles`");
                break;
            default:
                h18.q(ofuVar, ofuVar, "DROP TABLE IF EXISTS `table_community_ratings`", ofuVar, "DROP TABLE IF EXISTS `MapObstacle`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `UserListItem2`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `SearchHistoryItem`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `UserFavoriteActivity`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `UserDefaultPrivacyLevel`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `trail_photo_lookup_table`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `trail_photos`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `blocked_user_table`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `userlists`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `trail_hero_images`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `trail_gallery_sections_available`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `ReviewRatingReason`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `ReviewParkingCondition`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_reviews`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `ReviewDifficultyReason`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_review_sync_state`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_review_obstacles`");
                p2j.K(ofuVar, "DROP TABLE IF EXISTS `table_review_replies`");
                break;
        }
    }

    @Override // defpackage.mkg
    public final void c(ofu ofuVar) {
        byte b = this.d;
        ofuVar.getClass();
    }

    @Override // defpackage.mkg
    public final void d(ofu ofuVar) {
        byte b = this.d;
        bvt bvtVar = this.e;
        ofuVar.getClass();
        switch (b) {
            case 0:
                p2j.K(ofuVar, "PRAGMA foreign_keys = ON");
                ((DatabaseContent_Impl) bvtVar).u(ofuVar);
                break;
            case 1:
                ((DatabaseDownloadStatus_Impl) bvtVar).u(ofuVar);
                break;
            case 2:
                ((DatabaseLogging_Impl) bvtVar).u(ofuVar);
                break;
            case 3:
                p2j.K(ofuVar, "PRAGMA foreign_keys = ON");
                int i = DatabaseOfflineTileCache_Impl.s;
                ((DatabaseOfflineTileCache_Impl) bvtVar).u(ofuVar);
                break;
            case 4:
                p2j.K(ofuVar, "PRAGMA foreign_keys = ON");
                ((DatabaseUserContent_Impl) bvtVar).u(ofuVar);
                break;
            case 5:
                ((LiveShareDatabase_Impl) bvtVar).u(ofuVar);
                break;
            case 6:
                ((MapboxDatabase_Impl) bvtVar).u(ofuVar);
                break;
            default:
                p2j.K(ofuVar, "PRAGMA foreign_keys = ON");
                ((UserDatabase_Impl) bvtVar).u(ofuVar);
                break;
        }
    }

    @Override // defpackage.mkg
    public final void e(ofu ofuVar) {
        byte b = this.d;
        ofuVar.getClass();
    }

    @Override // defpackage.mkg
    public final void f(ofu ofuVar) {
        byte b = this.d;
        ofuVar.getClass();
        switch (b) {
            case 0:
                v5g.I(ofuVar);
                break;
            case 1:
                v5g.I(ofuVar);
                break;
            case 2:
                v5g.I(ofuVar);
                break;
            case 3:
                v5g.I(ofuVar);
                break;
            case 4:
                v5g.I(ofuVar);
                break;
            case 5:
                v5g.I(ofuVar);
                break;
            case 6:
                v5g.I(ofuVar);
                break;
            default:
                v5g.I(ofuVar);
                break;
        }
    }

    @Override // defpackage.mkg
    public final evt g(ofu ofuVar) {
        switch (this.d) {
            case 0:
                return h(ofuVar);
            case 1:
                ofuVar.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap.put("areaName", new o5y(0, 1, "areaName", "TEXT", null, true));
                linkedHashMap.put("areaBoundaryGeometry", new o5y(0, 1, "areaBoundaryGeometry", "TEXT", null, true));
                linkedHashMap.put("mapResolutionCategory", new o5y(0, 1, "mapResolutionCategory", "TEXT", null, true));
                linkedHashMap.put("workerId", new o5y(0, 1, "workerId", "TEXT", "''", true));
                linkedHashMap.put("layer", new o5y(0, 1, "layer", "TEXT", null, true));
                linkedHashMap.put("downloadStatus", new o5y(0, 1, "downloadStatus", "TEXT", null, true));
                linkedHashMap.put("attempts", new o5y(0, 1, "attempts", "INTEGER", null, true));
                r5y r5yVar = new r5y("table_area_download_request", linkedHashMap, h18.n(linkedHashMap, "expirationTimestamp", new o5y(0, 1, "expirationTimestamp", "INTEGER", null, true)), new LinkedHashSet());
                r5y r5yVarP = scj.P(ofuVar, "table_area_download_request");
                if (!r5yVar.equals(r5yVarP)) {
                    return new evt((byte) 0, n830.f("table_area_download_request(com.alltrails.infra.map.data.offline.DatabaseDownloadStatus.EntityAreaDownloadRequest).\n Expected:\n", r5yVar, "\n Found:\n", r5yVarP), false);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap2.put("canonicalTrailId", new o5y(0, 1, "canonicalTrailId", "INTEGER", null, true));
                r5y r5yVar2 = new r5y("table_join_area_download_request_trails", linkedHashMap2, h18.n(linkedHashMap2, "areaDownloadRequestId", new o5y(0, 1, "areaDownloadRequestId", "INTEGER", null, true)), new LinkedHashSet());
                r5y r5yVarP2 = scj.P(ofuVar, "table_join_area_download_request_trails");
                if (!r5yVar2.equals(r5yVarP2)) {
                    return new evt((byte) 0, n830.f("table_join_area_download_request_trails(com.alltrails.infra.map.data.offline.DatabaseDownloadStatus.EntityAreaDownloadRequestTrails).\n Expected:\n", r5yVar2, "\n Found:\n", r5yVarP2), false);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("canonicalTrailId", new o5y(1, 1, "canonicalTrailId", "INTEGER", null, true));
                r5y r5yVar3 = new r5y("table_smart_download", linkedHashMap3, h18.n(linkedHashMap3, "lastAccessedTimestamp", new o5y(0, 1, "lastAccessedTimestamp", "INTEGER", "0", true)), new LinkedHashSet());
                r5y r5yVarP3 = scj.P(ofuVar, "table_smart_download");
                return !r5yVar3.equals(r5yVarP3) ? new evt((byte) 0, n830.f("table_smart_download(com.alltrails.infra.map.data.offline.DatabaseDownloadStatus.EntitySmartDownloadTrails).\n Expected:\n", r5yVar3, "\n Found:\n", r5yVarP3), false) : new evt((byte) 0, null, true);
            case 2:
                ofuVar.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("sessionId", new o5y(1, 1, "sessionId", "INTEGER", null, true));
                linkedHashMap4.put("processId", new o5y(0, 1, "processId", "TEXT", null, true));
                linkedHashMap4.put("threadId", new o5y(0, 1, "threadId", "TEXT", null, true));
                linkedHashMap4.put("startTimeMs", new o5y(0, 1, "startTimeMs", "INTEGER", null, true));
                linkedHashMap4.put("endTimeMs", new o5y(0, 1, "endTimeMs", "INTEGER", null, true));
                linkedHashMap4.put("logModelVersion", new o5y(0, 1, "logModelVersion", "TEXT", null, true));
                linkedHashMap4.put("appState", new o5y(0, 1, "appState", "TEXT", null, true));
                r5y r5yVar4 = new r5y("table_log_session", linkedHashMap4, h18.n(linkedHashMap4, "startMode", new o5y(0, 1, "startMode", "TEXT", null, true)), new LinkedHashSet());
                r5y r5yVarP4 = scj.P(ofuVar, "table_log_session");
                if (!r5yVar4.equals(r5yVarP4)) {
                    return new evt((byte) 0, n830.f("table_log_session(com.alltrails.infra.db.database.logging.table.EntityLogSession).\n Expected:\n", r5yVar4, "\n Found:\n", r5yVarP4), false);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap5.put("sessionId", new o5y(0, 1, "sessionId", "INTEGER", null, true));
                linkedHashMap5.put("spanId", new o5y(0, 1, "spanId", "TEXT", null, false));
                linkedHashMap5.put("timestamp", new o5y(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap5.put(ContentType.Message.TYPE, new o5y(0, 1, ContentType.Message.TYPE, "TEXT", null, true));
                linkedHashMap5.put("metadata", new o5y(0, 1, "metadata", "TEXT", null, false));
                linkedHashMap5.put("logLevel", new o5y(0, 1, "logLevel", "INTEGER", null, true));
                linkedHashMap5.put("subsystem", new o5y(0, 1, "subsystem", "TEXT", null, true));
                linkedHashMap5.put("category", new o5y(0, 1, "category", "TEXT", null, true));
                linkedHashMap5.put("sourceInfo_file", new o5y(0, 1, "sourceInfo_file", "TEXT", null, true));
                linkedHashMap5.put("sourceInfo_function", new o5y(0, 1, "sourceInfo_function", "TEXT", null, true));
                r5y r5yVar5 = new r5y("table_log_event", linkedHashMap5, h18.n(linkedHashMap5, "sourceInfo_line", new o5y(0, 1, "sourceInfo_line", "INTEGER", null, true)), new LinkedHashSet());
                r5y r5yVarP5 = scj.P(ofuVar, "table_log_event");
                if (!r5yVar5.equals(r5yVarP5)) {
                    return new evt((byte) 0, n830.f("table_log_event(com.alltrails.infra.db.database.logging.table.EntityLogEvent).\n Expected:\n", r5yVar5, "\n Found:\n", r5yVarP5), false);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap6.put("timestamp", new o5y(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap6.put(Action.KEY_ATTRIBUTE, new o5y(0, 1, Action.KEY_ATTRIBUTE, "TEXT", null, true));
                linkedHashMap6.put("value", new o5y(0, 1, "value", "TEXT", null, false));
                linkedHashMap6.put("subsystem", new o5y(0, 1, "subsystem", "TEXT", null, true));
                linkedHashMap6.put("category", new o5y(0, 1, "category", "TEXT", null, true));
                linkedHashMap6.put(Action.SCOPE_ATTRIBUTE, new o5y(0, 1, Action.SCOPE_ATTRIBUTE, "TEXT", null, true));
                linkedHashMap6.put("sessionId", new o5y(0, 1, "sessionId", "INTEGER", null, false));
                linkedHashMap6.put("processId", new o5y(0, 1, "processId", "TEXT", null, false));
                linkedHashMap6.put("threadId", new o5y(0, 1, "threadId", "TEXT", null, false));
                linkedHashMap6.put("sourceInfo_file", new o5y(0, 1, "sourceInfo_file", "TEXT", null, true));
                linkedHashMap6.put("sourceInfo_function", new o5y(0, 1, "sourceInfo_function", "TEXT", null, true));
                LinkedHashSet linkedHashSetN = h18.n(linkedHashMap6, "sourceInfo_line", new o5y(0, 1, "sourceInfo_line", "INTEGER", null, true));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(new q5y("index_table_log_property_scope_key", false, iz4.j(Action.SCOPE_ATTRIBUTE, Action.KEY_ATTRIBUTE), iz4.j("ASC", "ASC")));
                r5y r5yVar6 = new r5y("table_log_property", linkedHashMap6, linkedHashSetN, linkedHashSet);
                r5y r5yVarP6 = scj.P(ofuVar, "table_log_property");
                if (!r5yVar6.equals(r5yVarP6)) {
                    return new evt((byte) 0, n830.f("table_log_property(com.alltrails.infra.db.database.logging.table.EntityLogProperty).\n Expected:\n", r5yVar6, "\n Found:\n", r5yVarP6), false);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                linkedHashMap7.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap7.put("sessionId", new o5y(0, 1, "sessionId", "INTEGER", null, true));
                linkedHashMap7.put("timestamp", new o5y(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap7.put("locationTimestamp", new o5y(0, 1, "locationTimestamp", "INTEGER", null, true));
                linkedHashMap7.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
                linkedHashMap7.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
                linkedHashMap7.put("altitude", new o5y(0, 1, "altitude", "REAL", null, true));
                linkedHashMap7.put("horizontalAccuracy", new o5y(0, 1, "horizontalAccuracy", "REAL", null, false));
                linkedHashMap7.put(FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, new o5y(0, 1, FusedLocationProviderClient.KEY_VERTICAL_ACCURACY, "REAL", null, false));
                linkedHashMap7.put("speed", new o5y(0, 1, "speed", "REAL", null, false));
                linkedHashMap7.put("speedAccuracy", new o5y(0, 1, "speedAccuracy", "REAL", null, false));
                linkedHashMap7.put("course", new o5y(0, 1, "course", "REAL", null, false));
                linkedHashMap7.put("courseAccuracy", new o5y(0, 1, "courseAccuracy", "REAL", null, false));
                linkedHashMap7.put("heading", new o5y(0, 1, "heading", "REAL", null, false));
                linkedHashMap7.put("headingAccuracy", new o5y(0, 1, "headingAccuracy", "REAL", null, false));
                linkedHashMap7.put("classification", new o5y(0, 1, "classification", "TEXT", null, true));
                linkedHashMap7.put("classificationId", new o5y(0, 1, "classificationId", "TEXT", null, false));
                linkedHashMap7.put("segmentIndex", new o5y(0, 1, "segmentIndex", "INTEGER", null, false));
                linkedHashMap7.put("metadata", new o5y(0, 1, "metadata", "TEXT", null, false));
                linkedHashMap7.put("subsystem", new o5y(0, 1, "subsystem", "TEXT", null, true));
                linkedHashMap7.put("category", new o5y(0, 1, "category", "TEXT", null, true));
                linkedHashMap7.put("logLevel", new o5y(0, 1, "logLevel", "INTEGER", null, true));
                linkedHashMap7.put("sourceInfo_file", new o5y(0, 1, "sourceInfo_file", "TEXT", null, true));
                linkedHashMap7.put("sourceInfo_function", new o5y(0, 1, "sourceInfo_function", "TEXT", null, true));
                r5y r5yVar7 = new r5y("table_log_location", linkedHashMap7, h18.n(linkedHashMap7, "sourceInfo_line", new o5y(0, 1, "sourceInfo_line", "INTEGER", null, true)), new LinkedHashSet());
                r5y r5yVarP7 = scj.P(ofuVar, "table_log_location");
                if (!r5yVar7.equals(r5yVarP7)) {
                    return new evt((byte) 0, n830.f("table_log_location(com.alltrails.infra.db.database.logging.table.EntityLogLocation).\n Expected:\n", r5yVar7, "\n Found:\n", r5yVarP7), false);
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                linkedHashMap8.put("sessionId", new o5y(1, 1, "sessionId", "INTEGER", null, true));
                linkedHashMap8.put("spanId", new o5y(2, 1, "spanId", "TEXT", null, true));
                linkedHashMap8.put("spanName", new o5y(0, 1, "spanName", "TEXT", null, true));
                linkedHashMap8.put("parentSpanId", new o5y(0, 1, "parentSpanId", "TEXT", null, false));
                linkedHashMap8.put("startTimeMs", new o5y(0, 1, "startTimeMs", "INTEGER", null, true));
                linkedHashMap8.put("endTimeMs", new o5y(0, 1, "endTimeMs", "INTEGER", null, true));
                linkedHashMap8.put("metadata", new o5y(0, 1, "metadata", "TEXT", null, false));
                linkedHashMap8.put("logLevel", new o5y(0, 1, "logLevel", "INTEGER", null, true));
                linkedHashMap8.put("subsystem", new o5y(0, 1, "subsystem", "TEXT", null, true));
                linkedHashMap8.put("category", new o5y(0, 1, "category", "TEXT", null, true));
                linkedHashMap8.put("cancelled", new o5y(0, 1, "cancelled", "INTEGER", null, true));
                linkedHashMap8.put("startSource_file", new o5y(0, 1, "startSource_file", "TEXT", null, true));
                linkedHashMap8.put("startSource_function", new o5y(0, 1, "startSource_function", "TEXT", null, true));
                linkedHashMap8.put("startSource_line", new o5y(0, 1, "startSource_line", "INTEGER", null, true));
                linkedHashMap8.put("endSource_file", new o5y(0, 1, "endSource_file", "TEXT", null, false));
                linkedHashMap8.put("endSource_function", new o5y(0, 1, "endSource_function", "TEXT", null, false));
                r5y r5yVar8 = new r5y("table_log_span", linkedHashMap8, h18.n(linkedHashMap8, "endSource_line", new o5y(0, 1, "endSource_line", "INTEGER", null, false)), new LinkedHashSet());
                r5y r5yVarP8 = scj.P(ofuVar, "table_log_span");
                return !r5yVar8.equals(r5yVarP8) ? new evt((byte) 0, n830.f("table_log_span(com.alltrails.infra.db.database.logging.table.EntityLogSpan).\n Expected:\n", r5yVar8, "\n Found:\n", r5yVarP8), false) : new evt((byte) 0, null, true);
            case 3:
                return i(ofuVar);
            case 4:
                ofuVar.getClass();
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                linkedHashMap9.put("_rowId", new o5y(1, 1, "_rowId", "INTEGER", null, true));
                linkedHashMap9.put("uid", new o5y(0, 1, "uid", "TEXT", null, true));
                linkedHashMap9.put("latitude", new o5y(0, 1, "latitude", "REAL", null, true));
                linkedHashMap9.put("longitude", new o5y(0, 1, "longitude", "REAL", null, true));
                linkedHashMap9.put("timestampMillis", new o5y(0, 1, "timestampMillis", "INTEGER", null, false));
                linkedHashMap9.put("geoServiceId", new o5y(0, 1, "geoServiceId", "INTEGER", null, false));
                linkedHashMap9.put("source", new o5y(0, 1, "source", "TEXT", null, false));
                linkedHashMap9.put("sourceId", new o5y(0, 1, "sourceId", "INTEGER", null, false));
                linkedHashMap9.put("userId", new o5y(0, 1, "userId", "INTEGER", null, false));
                linkedHashMap9.put("mapRemoteId", new o5y(0, 1, "mapRemoteId", "INTEGER", null, false));
                linkedHashMap9.put("trailId", new o5y(0, 1, "trailId", "INTEGER", null, false));
                linkedHashMap9.put("expiresAtMillis", new o5y(0, 1, "expiresAtMillis", "INTEGER", null, false));
                LinkedHashSet linkedHashSetN2 = h18.n(linkedHashMap9, "reportedByType", new o5y(0, 1, "reportedByType", "TEXT", null, false));
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new q5y("index_table_condition_report_latitude_longitude", false, iz4.j("latitude", "longitude"), iz4.j("ASC", "ASC")));
                r5y r5yVar9 = new r5y("table_condition_report", linkedHashMap9, linkedHashSetN2, linkedHashSet2);
                r5y r5yVarP9 = scj.P(ofuVar, "table_condition_report");
                if (!r5yVar9.equals(r5yVarP9)) {
                    return new evt((byte) 0, n830.f("table_condition_report(com.alltrails.infra.db.database.usercontent.table.conditionReport.EntityConditionReport).\n Expected:\n", r5yVar9, "\n Found:\n", r5yVarP9), false);
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap();
                linkedHashMap10.put("map_local_id", new o5y(1, 1, "map_local_id", "INTEGER", null, true));
                LinkedHashSet linkedHashSetN3 = h18.n(linkedHashMap10, "condition_report_row_id", new o5y(2, 1, "condition_report_row_id", "INTEGER", null, true));
                linkedHashSetN3.add(new p5y("table_condition_report", "CASCADE", "NO ACTION", a.c("condition_report_row_id"), a.c("_rowId")));
                r5y r5yVar10 = new r5y("table_join_map_to_condition_report", linkedHashMap10, linkedHashSetN3, new LinkedHashSet());
                r5y r5yVarP10 = scj.P(ofuVar, "table_join_map_to_condition_report");
                return !r5yVar10.equals(r5yVarP10) ? new evt((byte) 0, n830.f("table_join_map_to_condition_report(com.alltrails.infra.db.database.usercontent.table.conditionReport.JoinMapToConditionReport).\n Expected:\n", r5yVar10, "\n Found:\n", r5yVarP10), false) : new evt((byte) 0, null, true);
            case 5:
                ofuVar.getClass();
                LinkedHashMap linkedHashMap11 = new LinkedHashMap();
                linkedHashMap11.put("id", new o5y(1, 1, "id", "INTEGER", null, true));
                linkedHashMap11.put("dataUid", new o5y(0, 1, "dataUid", "TEXT", null, true));
                linkedHashMap11.put("remoteId", new o5y(0, 1, "remoteId", "INTEGER", null, false));
                linkedHashMap11.put("mapRemoteId", new o5y(0, 1, "mapRemoteId", "INTEGER", null, false));
                linkedHashMap11.put("startTime", new o5y(0, 1, "startTime", "TEXT", null, true));
                linkedHashMap11.put("endTime", new o5y(0, 1, "endTime", "TEXT", null, false));
                linkedHashMap11.put("timeMarkedSafe", new o5y(0, 1, "timeMarkedSafe", "TEXT", null, false));
                linkedHashMap11.put("activityUid", new o5y(0, 1, "activityUid", "TEXT", null, true));
                LinkedHashSet linkedHashSetN4 = h18.n(linkedHashMap11, "sessionUrl", new o5y(0, 1, "sessionUrl", "TEXT", null, false));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add(new q5y("index_lifelines_remoteId", true, a.c("remoteId"), a.c("ASC")));
                r5y r5yVar11 = new r5y("lifelines", linkedHashMap11, linkedHashSetN4, linkedHashSet3);
                r5y r5yVarP11 = scj.P(ofuVar, "lifelines");
                return !r5yVar11.equals(r5yVarP11) ? new evt((byte) 0, n830.f("lifelines(com.alltrails.model.liveshare.LiveShareEntity).\n Expected:\n", r5yVar11, "\n Found:\n", r5yVarP11), false) : new evt((byte) 0, null, true);
            case 6:
                return j(ofuVar);
            default:
                return k(ofuVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(DatabaseLogging_Impl databaseLogging_Impl) {
        super(2, "a5758ddeb877b411244fac7b188f574c", "e78f1a97ec60123ae5fbc9f445492ad5");
        this.e = databaseLogging_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(DatabaseUserContent_Impl databaseUserContent_Impl) {
        super(4, "a29446862f1bd5531b15907c675cd559", "edb1038f21c09d72884eb710e2841533");
        this.e = databaseUserContent_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(DatabaseDownloadStatus_Impl databaseDownloadStatus_Impl) {
        super(5, "70d67b13c77287e7784673166d6a50dd", "e6b6cb100aaf97165afed105a8454d77");
        this.e = databaseDownloadStatus_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(MapboxDatabase_Impl mapboxDatabase_Impl) {
        super(7, "9ea53b67ff01665eaab02fa48b7dbbe1", "648e62bb52b0ede1d54dcd77a6bab440");
        this.e = mapboxDatabase_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(LiveShareDatabase_Impl liveShareDatabase_Impl) {
        super(3, "71d36257d6aaafef511024c339ee3ab2", "19a305b603e6fda59e410c021d4eabe5");
        this.e = liveShareDatabase_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(DatabaseOfflineTileCache_Impl databaseOfflineTileCache_Impl) {
        super(11, "1ce6c3a5de152a72fa0fd6882856401d", "2ed5fa838e88fab12568b83343443569");
        this.e = databaseOfflineTileCache_Impl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec8(UserDatabase_Impl userDatabase_Impl) {
        super(107, "ed2a9b6b423a8e666cf009f69ffb8b3d", "bb35c93308a02a53096600426230e600");
        this.e = userDatabase_Impl;
    }
}
