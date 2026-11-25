package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.appsflyer.AdRevenueScheme;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rz1 {
    public static final String[] c = {"_id", "remote_id", "name", "description", LinkHeader.Parameters.Type, "location_id", "bounds_id", "points_data", "perimeter", "area", "group_id", "map_id", "layer_uid", "is_marked_for_modification"};
    public static final String[] d = {"_id", "latitude_top_left", "longitude_top_left", "latitude_bottom_right", "longitude_bottom_right"};
    public static final String[] e = {"_id", "remote_id", "map_id", LinkHeader.Parameters.Type, "name", "description", "rating", "activity_id", "trail_id", "location_id", "bounds_id", "line_geo_stats_id", "sequenceNum", "color", "is_linked_to_next_segment"};
    public static final String[] f = {"_id", "remote_id", "distance_total", "elevation_gain", "elevation_loss", "elevation_min", "elevation_max", "elevation_start", "elevation_end", "speed_average", "speed_max", "time_total", "time_moving", "time_start", "time_end", "calories", "elevation_gain_legacy"};
    public static final String[] g = {"_id", "remote_id", "map_id", "line_id", "location_id", "bounds_id", "line_geo_stats_id", "polyline_id", "cell_coverage", "sequence_num", "is_free_draw"};
    public static final String[] h = {"_id", "lat", "lng", "coslatrad", "sinlatrad", "coslngrad", "sinlngrad", "city", "region", AdRevenueScheme.COUNTRY, "postal_code", "addr1", "addr2", "region_name", "country_name", "city_id"};
    public static final String[] i = {"_id", "remote_id", "name", "description", LinkHeader.Parameters.Type, "location_id", "photo_id", "map_id", "show_title", "isMarkedForSync", "isMarkedForDeletion", "sort_order", "name_original", "name_lang", "description_original", "description_lang", "waypoint_category_id", "content_privacy", "is_global"};
    public static final String[] j = {"_id", "remote_id", "created_at", "updated_at", "map_id", "remote_outer_id", LinkHeader.Parameters.Title, "description", "local_path", "like_count", "location_id", "user_id", "upload_attempt_count", "isMarkedForSync", "isMarkedForDeletion"};
    public static final String[] k = {"_id", "points_data", "elevation_data", "ndimensional_data"};
    public static final String[] l = {"_id", "uid", "name"};
    public static final String[] m = {"_id", "user_id", LinkHeader.Parameters.Type, "timestamp"};
    public static final String[] n = {"_id", "map_id", "track_id", "segment_id", "lat", "lng", RtspHeaders.Values.TIME, "systemtime", "elevation", "accuracy", "speed", "bearing", "connectivity"};
    public static final String[] o = {"_id", "trail_id", "attribute_id", "duration", "rating", "difficulty", "visitor_usage", "season_start", "season_end"};
    public static final String[] p = {"_id", "remote_id", "created_at", "updated_at", "name", "overview", "slug", "popularity", "route_type_id", "location_id", "default_photo_id", "default_map_id", "default_activity_id", "PARK_AREA_TYPE", "PARK_AREA_COUNTRY_ID", "PARK_AREA_STATE_ID", "PARK_AREA_CITY_ID", "PARK_AREA_AREA_ID", "PARK_AREA_AREA_NAME", "PARK_AREA_SLUG", "PARK_AREA_MAP_URL", "PARK_AREA_POPULARITY", "PARK_AREA_TRAIL_COUNT", "PARK_AREA_REVIEW_COUNT", "PARK_AREA_PHOTO_COUNT", "PARK_AREA_TRACK_COUNT", "PARK_AREA_LATITUDE", "PARK_AREA_LONGITUDE", "trail_details", "weather", "detail_level", "trail_counts", "ratings_breakdown", "default_map_remote_id", "retrieved_at", "hide_summary", "review_summary"};
    public static final String[] q = {"_id", "trail_id", "length", "elevation_start", "elevation_gain", "elevation_max", "duration_minutes"};
    public static final String[] r = {"_id", "remote_id", "user_name", "first_name", "last_name", "reputation_score", "review_count", "completed_count", "following_count", "follower_count", "track_count", "map_count", "list_count", "photo_count", "pro", "location_id", "metric", "isMarkedForSync", "slug", "garmin_connected", "facebook_connected", "calorie_info", "referral_link", "trees_planted", "is_promo_eligible", "feature_audiences", "referral_code", "subscription_tier", "feature_entitlements", "server_feature_previews", "is_plus_to_peak_discount_eligible", "can_purchase_new_subscription", "rei_member_id", "phone_number"};
    public final /* synthetic */ byte a;
    public q0e b;

    public rz1(q0e q0eVar) {
        this.a = (byte) 16;
        q0eVar.getClass();
        this.b = q0eVar;
    }

    public static c42 a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        c42 c42Var = new c42();
        c42Var.a = cursor.getLong(0);
        c42Var.b = cursor.getLong(1);
        c42Var.c = cursor.getString(2);
        c42Var.d = cursor.getString(3);
        c42Var.e = cursor.getInt(4);
        c42Var.f = cursor.getLong(5);
        c42Var.g = cursor.getLong(6);
        c42Var.h = cursor.getString(7);
        c42Var.i = cursor.getLong(8);
        c42Var.j = cursor.getLong(9);
        c42Var.k = cursor.getLong(10);
        c42Var.l = cursor.getLong(11);
        c42Var.m = cursor.getString(12);
        c42Var.n = cursor.getInt(13) != 0;
        return c42Var;
    }

    public static ArrayList b(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                c42 c42VarA = a(cursor);
                if (c42VarA != null) {
                    arrayList.add(c42VarA);
                }
            } while (cursor.moveToNext());
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    public static x0y c(Cursor cursor) {
        x0y x0yVar = new x0y();
        x0yVar.a = cursor.getLong(0);
        cursor.getLong(1);
        cursor.getString(2);
        x0yVar.b = cursor.getLong(3);
        return x0yVar;
    }

    public static ArrayList d(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                adi adiVar = new adi();
                adiVar.a = cursor.getLong(0);
                adiVar.b = cursor.getLong(1);
                adiVar.c = cursor.getLong(2);
                adiVar.d = cursor.getString(3);
                adiVar.e = cursor.getString(4);
                adiVar.f = cursor.getString(5);
                adiVar.g = cursor.getInt(6);
                adiVar.k = cursor.getLong(7);
                adiVar.l = cursor.getLong(8);
                adiVar.h = cursor.getLong(9);
                adiVar.i = cursor.getLong(10);
                adiVar.j = cursor.getLong(11);
                adiVar.m = cursor.getInt(12);
                adiVar.n = cursor.getString(13);
                adiVar.o = cursor.getInt(14) != 0;
                arrayList.add(adiVar);
            } while (cursor.moveToNext());
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    public static ubj e(Cursor cursor) {
        ubj ubjVar = new ubj();
        ubjVar.a = cursor.getLong(0);
        if (!cursor.isNull(1)) {
            ubjVar.b = cursor.getDouble(1);
        }
        if (!cursor.isNull(2)) {
            ubjVar.c = cursor.getDouble(2);
        }
        ubjVar.h = cursor.getString(7);
        ubjVar.i = cursor.getString(8);
        ubjVar.j = cursor.getString(9);
        ubjVar.k = cursor.getString(10);
        ubjVar.l = cursor.getString(11);
        ubjVar.m = cursor.getString(12);
        ubjVar.o = cursor.getString(13);
        ubjVar.p = cursor.getString(14);
        ubjVar.q = Long.valueOf(cursor.getLong(15));
        return ubjVar;
    }

    public static n5k f(Cursor cursor) {
        n5k n5kVar = new n5k();
        n5kVar.a = cursor.getLong(0);
        n5kVar.b = cursor.getLong(1);
        n5kVar.c = cursor.getString(2);
        n5kVar.d = cursor.getString(3);
        n5kVar.e = cursor.getString(4);
        n5kVar.f = cursor.getLong(5);
        n5kVar.g = cursor.getLong(6);
        n5kVar.h = cursor.getLong(7);
        n5kVar.i = cursor.getLong(8) != 0;
        n5kVar.j = cursor.getLong(9) != 0;
        n5kVar.k = cursor.getLong(10) != 0;
        n5kVar.l = cursor.getInt(11);
        n5kVar.m = cursor.getString(12);
        n5kVar.n = cursor.getString(13);
        n5kVar.o = cursor.getString(14);
        n5kVar.p = cursor.getString(15);
        n5kVar.b(Long.valueOf(cursor.getLong(16)));
        n5kVar.r = cursor.getString(17);
        n5kVar.s = cursor.getLong(18) != 0;
        return n5kVar;
    }

    public static w8k g(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        w8k w8kVar = new w8k();
        w8kVar.a = cursor.getLong(0);
        w8kVar.b = cursor.getLong(1);
        String string = cursor.getString(2);
        if (string != null) {
            w8kVar.e = string;
            if (!TextUtils.isEmpty(string) && yen.a(w8kVar.e)) {
                w8kVar.e = new hyg(Long.parseLong(w8kVar.e), hyg.c).toString();
            }
        }
        String string2 = cursor.getString(3);
        if (string2 != null) {
            w8kVar.f = string2;
        }
        w8kVar.d = cursor.getLong(4);
        w8kVar.c = cursor.getLong(5);
        String string3 = cursor.getString(6);
        if (string3 != null) {
            w8kVar.g = string3;
        }
        String string4 = cursor.getString(7);
        if (string4 != null) {
            w8kVar.h = string4;
        }
        String string5 = cursor.getString(8);
        if (string5 != null) {
            w8kVar.k = string5;
        }
        w8kVar.l = cursor.getInt(9);
        w8kVar.i = cursor.getLong(10);
        w8kVar.j = cursor.getLong(11);
        w8kVar.m = cursor.getInt(12);
        w8kVar.n = cursor.getInt(13) != 0;
        w8kVar.o = cursor.getInt(14) != 0;
        return w8kVar;
    }

    public static ArrayList h(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                w8k w8kVarG = g(cursor);
                if (w8kVarG != null) {
                    arrayList.add(w8kVarG);
                }
            } while (cursor.moveToNext());
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    public static ca20 i(Cursor cursor) {
        ca20 ca20Var = new ca20();
        ca20Var.a = cursor.getLong(0);
        ca20Var.b = cursor.getLong(1);
        ca20Var.c = cursor.getString(2);
        ca20Var.d = cursor.getString(3);
        ca20Var.e = cursor.getString(4);
        ca20Var.o = cursor.getInt(5);
        ca20Var.p = cursor.getInt(6);
        ca20Var.q = cursor.getInt(7);
        if (!cursor.isNull(8)) {
            ca20Var.s = Integer.valueOf(cursor.getInt(8));
        }
        if (!cursor.isNull(9)) {
            ca20Var.r = Integer.valueOf(cursor.getInt(9));
        }
        ca20Var.t = cursor.getInt(10);
        ca20Var.u = cursor.getInt(11);
        ca20Var.v = cursor.getInt(12);
        ca20Var.w = cursor.getInt(13);
        ca20Var.f = cursor.getInt(14) == 1;
        ca20Var.x = cursor.getLong(15);
        ca20Var.z = cursor.getInt(16) == 1;
        ca20Var.y = cursor.getInt(17) == 1;
        ca20Var.A = cursor.getString(18);
        ca20Var.B = cursor.getInt(19) == 1;
        ca20Var.C = cursor.getInt(20) == 1;
        ca20Var.D = cursor.getString(21);
        ca20Var.E = cursor.getString(22);
        ca20Var.F = cursor.getInt(23);
        ca20Var.g = cursor.getInt(24) == 1;
        ca20Var.G = cursor.getString(25);
        ca20Var.H = cursor.getString(26);
        ca20Var.h = cursor.getString(27);
        ca20Var.i = cursor.getString(28);
        ca20Var.j = cursor.getString(29);
        ca20Var.l = cursor.getInt(30) == 1;
        ca20Var.k = cursor.getInt(31) == 1;
        ca20Var.m = cursor.isNull(32) ? null : Long.valueOf(cursor.getLong(32));
        ca20Var.n = cursor.getString(33);
        return ca20Var;
    }

    public long A(y9i y9iVar) {
        y0e y0eVarC = this.b.c("insert into line_geo_stats(remote_id, distance_total, elevation_gain, elevation_loss, elevation_min, elevation_max, elevation_start, elevation_end, speed_average, speed_max, time_total, time_moving, time_start, time_end, map_id, calories, elevation_gain_legacy) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            long j2 = y9iVar.b;
            if (j2 > 0) {
                y0eVarC.p(1, j2);
            }
            double d2 = y9iVar.d;
            if (d2 > 0.0d) {
                y0eVarC.s(d2, 2);
            }
            long j3 = y9iVar.e;
            if (j3 > -2147483648L) {
                y0eVarC.p(3, j3);
            }
            long j4 = y9iVar.g;
            if (j4 > -2147483648L) {
                y0eVarC.p(4, j4);
            }
            long j5 = y9iVar.h;
            if (j5 > -2147483648L) {
                y0eVarC.p(5, j5);
            }
            long j6 = y9iVar.i;
            if (j6 > -2147483648L) {
                y0eVarC.p(6, j6);
            }
            long j7 = y9iVar.j;
            if (j7 > -2147483648L) {
                y0eVarC.p(7, j7);
            }
            long j8 = y9iVar.k;
            if (j8 > -2147483648L) {
                y0eVarC.p(8, j8);
            }
            double d3 = y9iVar.m;
            if (d3 > Double.MIN_VALUE) {
                y0eVarC.s(d3, 9);
            }
            double d4 = y9iVar.l;
            if (d4 > Double.MIN_VALUE) {
                y0eVarC.s(d4, 10);
            }
            long j9 = y9iVar.o;
            if (j9 > -2147483648L) {
                y0eVarC.p(11, j9);
            }
            long j10 = y9iVar.n;
            if (j10 > -2147483648L) {
                y0eVarC.p(12, j10);
            }
            long j11 = y9iVar.p;
            if (j11 > -2147483648L) {
                y0eVarC.p(13, j11);
            }
            long j12 = y9iVar.q;
            if (j12 > -2147483648L) {
                y0eVarC.p(14, j12);
            }
            long j13 = y9iVar.c;
            if (j13 > 0) {
                y0eVarC.p(15, j13);
            }
            y0eVarC.s(y9iVar.r, 16);
            long j14 = y9iVar.f;
            if (j14 > -2147483648L) {
                y0eVarC.s(j14, 17);
            }
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("LineGeoStatsDao", "Error closing insert statement", e3);
            }
        }
    }

    public long B(gci gciVar) {
        y0e y0eVarC = this.b.c("insert into line_segments(remote_id, line_id, map_id, type, location_id, bounds_id, line_geo_stats_id, polyline_id, sequence_num, is_free_draw) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            long j2 = gciVar.b;
            if (j2 > 0) {
                y0eVarC.p(1, j2);
            }
            long j3 = gciVar.d;
            if (j3 > 0) {
                y0eVarC.p(2, j3);
            }
            long j4 = gciVar.c;
            if (j4 > 0) {
                y0eVarC.p(3, j4);
            }
            long j5 = gciVar.e;
            if (j5 > 0) {
                y0eVarC.p(5, j5);
            }
            long j6 = gciVar.f;
            if (j6 > 0) {
                y0eVarC.p(6, j6);
            }
            long j7 = gciVar.g;
            if (j7 > 0) {
                y0eVarC.p(7, j7);
            }
            long j8 = gciVar.h;
            if (j8 > 0) {
                y0eVarC.p(8, j8);
            }
            y0eVarC.p(9, gciVar.i);
            y0eVarC.p(10, gciVar.j ? 1L : 0L);
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("LineSegmentDao", "Error closing insert statement", e3);
            }
        }
    }

    public long C(adi adiVar) {
        y0e y0eVarC = this.b.c("insert into lines(remote_id, map_id, type, name, description, rating, activity_id, trail_id, location_id, bounds_id, line_geo_stats_id, sequenceNum, color, is_linked_to_next_segment) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            y0eVarC.p(1, adiVar.b);
            long j2 = adiVar.c;
            if (j2 > 0) {
                y0eVarC.p(2, j2);
            }
            String str = adiVar.d;
            if (str != null) {
                y0eVarC.r0(3, str.trim());
            }
            String str2 = adiVar.e;
            if (str2 != null) {
                y0eVarC.r0(4, str2);
            }
            String str3 = adiVar.f;
            if (str3 != null) {
                y0eVarC.r0(5, str3);
            }
            int i2 = adiVar.g;
            if (i2 > 0) {
                y0eVarC.p(6, i2);
            }
            long j3 = adiVar.k;
            if (j3 > 0) {
                y0eVarC.p(7, j3);
            }
            long j4 = adiVar.l;
            if (j4 > 0) {
                y0eVarC.p(8, j4);
            }
            long j5 = adiVar.h;
            if (j5 > 0) {
                y0eVarC.p(9, j5);
            }
            long j6 = adiVar.i;
            if (j6 > 0) {
                y0eVarC.p(10, j6);
            }
            long j7 = adiVar.j;
            if (j7 > 0) {
                y0eVarC.p(11, j7);
            }
            y0eVarC.p(12, adiVar.m);
            if (!TextUtils.isEmpty(adiVar.n)) {
                y0eVarC.r0(13, adiVar.n);
            }
            y0eVarC.p(14, adiVar.o ? 1L : 0L);
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("LineDao", "Error closing insert statement", e3);
            }
        }
    }

    public long D(ubj ubjVar) {
        y0e y0eVarC = this.b.c("insert into locations(lat, lng, coslatrad, sinlatrad, coslngrad, sinlngrad, city, region, country, postal_code, addr1, addr2, map_id, region_name, country_name, city_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            double d2 = ubjVar.b;
            double d3 = ubjVar.c;
            if (d2 != Double.MIN_VALUE && d3 != Double.MIN_VALUE) {
                y0eVarC.s(d2, 1);
                y0eVarC.s(d3, 2);
                Locale locale = ec10.a;
                double d4 = d2 * 0.017453292519943295d;
                double dCos = Math.cos(d4);
                double dSin = Math.sin(d4);
                double d5 = d3 * 0.017453292519943295d;
                double dCos2 = Math.cos(d5);
                double dSin2 = Math.sin(d5);
                y0eVarC.s(dCos, 3);
                y0eVarC.s(dSin, 4);
                y0eVarC.s(dCos2, 5);
                y0eVarC.s(dSin2, 6);
            }
            String str = ubjVar.h;
            if (str != null) {
                y0eVarC.r0(7, str);
            }
            String str2 = ubjVar.i;
            if (str2 != null) {
                y0eVarC.r0(8, str2);
            }
            String str3 = ubjVar.j;
            if (str3 != null) {
                y0eVarC.r0(9, str3);
            }
            String str4 = ubjVar.k;
            if (str4 != null) {
                y0eVarC.r0(10, str4);
            }
            String str5 = ubjVar.l;
            if (str5 != null) {
                y0eVarC.r0(11, str5);
            }
            String str6 = ubjVar.m;
            if (str6 != null) {
                y0eVarC.r0(12, str6);
            }
            long j2 = ubjVar.n;
            if (j2 > 0) {
                y0eVarC.p(13, j2);
            }
            String str7 = ubjVar.o;
            if (str7 != null) {
                y0eVarC.r0(14, str7);
            } else {
                y0eVarC.t(14);
            }
            String str8 = ubjVar.p;
            if (str8 != null) {
                y0eVarC.r0(15, str8);
            } else {
                y0eVarC.t(15);
            }
            Long l2 = ubjVar.q;
            if (l2 != null) {
                y0eVarC.p(16, l2.longValue());
            } else {
                y0eVarC.t(16);
            }
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("LocationDao", "Error closing insert statement", e3);
            }
        }
    }

    public long E(n5k n5kVar, boolean z) {
        y0e y0eVarC = this.b.c("insert into map_markers(remote_id, name, description, type, location_id, photo_id, map_id, show_title, isMarkedForSync, isMarkedForDeletion, sort_order, name_original, name_lang, description_original, description_lang, waypoint_category_id, content_privacy, is_global) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            if (n5kVar.e.equals(a8k.MAP_MARKER_TYPE) && n5kVar.g <= 0) {
                throw new IllegalStateException("Cannot insert a PHOTO type map marker without a photoId");
            }
            long j2 = n5kVar.b;
            if (j2 != 0) {
                y0eVarC.p(1, j2);
            }
            String str = n5kVar.c;
            if (str != null) {
                y0eVarC.r0(2, str);
            }
            String str2 = n5kVar.d;
            if (str2 != null) {
                y0eVarC.r0(3, str2);
            }
            String str3 = n5kVar.e;
            if (str3 != null) {
                y0eVarC.r0(4, str3);
            }
            long j3 = n5kVar.f;
            if (j3 > 0) {
                y0eVarC.p(5, j3);
            }
            long j4 = n5kVar.g;
            if (j4 > 0) {
                y0eVarC.p(6, j4);
            }
            long j5 = n5kVar.h;
            if (j5 > 0) {
                y0eVarC.p(7, j5);
            }
            y0eVarC.p(8, n5kVar.i ? 1L : 0L);
            y0eVarC.p(9, n5kVar.j ? 1L : 0L);
            y0eVarC.p(10, n5kVar.k ? 1L : 0L);
            y0eVarC.p(11, n5kVar.l);
            String str4 = n5kVar.m;
            if (str4 != null) {
                y0eVarC.r0(12, str4);
            }
            String str5 = n5kVar.n;
            if (str5 != null) {
                y0eVarC.r0(13, str5);
            }
            String str6 = n5kVar.o;
            if (str6 != null) {
                y0eVarC.r0(14, str6);
            }
            String str7 = n5kVar.p;
            if (str7 != null) {
                y0eVarC.r0(15, str7);
            }
            Long lA = n5kVar.a();
            if (lA != null) {
                y0eVarC.p(16, lA.longValue());
            }
            String str8 = n5kVar.r;
            if (str8 != null) {
                y0eVarC.r0(17, str8);
            }
            y0eVarC.p(18, n5kVar.s ? 1L : 0L);
            try {
                if (z) {
                    long jB = y0eVarC.b();
                    y0eVarC.close();
                    return jB;
                }
                y0eVarC.a();
                y0eVarC.close();
                return -1L;
            } catch (IOException e2) {
                y.b("MapMarkerDao", "Error closing insert statement", e2);
                return 18L;
            }
        } catch (Throwable th) {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("MapMarkerDao", "Error closing insert statement", e3);
            }
            throw th;
        }
    }

    public long F(w8k w8kVar) {
        y0e y0eVarC = this.b.c("insert into map_photos(remote_id, created_at, map_id, remote_outer_id, title, description, local_path, like_count, location_id, user_id, upload_attempt_count, isMarkedForSync, isMarkedForDeletion) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            y0eVarC.p(1, w8kVar.b);
            y0eVarC.r0(2, w8kVar.e);
            long j2 = w8kVar.d;
            if (j2 > 0) {
                y0eVarC.p(3, j2);
            }
            long j3 = w8kVar.c;
            if (j3 > 0) {
                y0eVarC.p(4, j3);
            }
            String str = w8kVar.g;
            if (str != null) {
                y0eVarC.r0(5, str.trim());
            }
            String str2 = w8kVar.h;
            if (str2 != null) {
                y0eVarC.r0(6, str2.trim());
            }
            String str3 = w8kVar.k;
            if (str3 != null) {
                y0eVarC.r0(7, str3.trim());
            }
            int i2 = w8kVar.l;
            if (i2 >= 0) {
                y0eVarC.p(8, i2);
            }
            long j4 = w8kVar.i;
            if (j4 > 0) {
                y0eVarC.p(9, j4);
            }
            long j5 = w8kVar.j;
            if (j5 > 0) {
                y0eVarC.p(10, j5);
            }
            y0eVarC.p(11, w8kVar.m);
            y0eVarC.p(12, w8kVar.n ? 1L : 0L);
            y0eVarC.p(13, w8kVar.o ? 1L : 0L);
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("MapPhotoDao", "Error closing insert", e3);
            }
        }
    }

    public long G(ruq ruqVar) {
        y0e y0eVarC = this.b.c("insert into polylines(points_data, elevation_data, ndimensional_data, map_id) values (?, ?, ?, ?)");
        try {
            String str = ruqVar.b;
            if (str != null) {
                y0eVarC.r0(1, str);
            }
            String str2 = ruqVar.c;
            if (str2 != null) {
                y0eVarC.r0(2, str2);
            }
            String str3 = ruqVar.d;
            if (str3 != null) {
                y0eVarC.r0(3, str3);
            }
            long j2 = ruqVar.e;
            if (j2 > 0) {
                y0eVarC.p(4, j2);
            }
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("PolylineDao", "Error closing insert statement", e3);
            }
        }
    }

    public long H(ca20 ca20Var) {
        y0e y0eVarC = this.b.c("insert into users(remote_id, user_name, first_name, last_name, reputation_score, review_count, completed_count, following_count, follower_count, track_count, map_count, list_count, photo_count, pro, location_id, metric, isMarkedForSync, slug, garmin_connected, facebook_connected, calorie_info, referral_link, trees_planted, is_promo_eligible, feature_audiences, referral_code, subscription_tier, feature_entitlements, server_feature_previews, is_plus_to_peak_discount_eligible, can_purchase_new_subscription, rei_member_id, phone_number) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            long j2 = ca20Var.b;
            if (j2 > 0) {
                y0eVarC.p(1, j2);
            }
            String str = ca20Var.c;
            if (str != null) {
                y0eVarC.r0(2, str);
            }
            String str2 = ca20Var.d;
            if (str2 != null) {
                y0eVarC.r0(3, str2);
            }
            String str3 = ca20Var.e;
            if (str3 != null) {
                y0eVarC.r0(4, str3);
            }
            int i2 = ca20Var.o;
            if (i2 >= 0) {
                y0eVarC.p(5, i2);
            }
            int i3 = ca20Var.p;
            if (i3 >= 0) {
                y0eVarC.p(6, i3);
            }
            int i4 = ca20Var.q;
            if (i4 >= 0) {
                y0eVarC.p(7, i4);
            }
            Integer num = ca20Var.s;
            if (num == null) {
                y0eVarC.t(8);
            } else if (num.intValue() >= 0) {
                y0eVarC.p(8, ca20Var.s.intValue());
            }
            Integer num2 = ca20Var.r;
            if (num2 == null) {
                y0eVarC.t(9);
            } else if (num2.intValue() >= 0) {
                y0eVarC.p(9, ca20Var.r.intValue());
            }
            int i5 = ca20Var.t;
            if (i5 >= 0) {
                y0eVarC.p(10, i5);
            }
            int i6 = ca20Var.u;
            if (i6 >= 0) {
                y0eVarC.p(11, i6);
            }
            int i7 = ca20Var.v;
            if (i7 >= 0) {
                y0eVarC.p(12, i7);
            }
            int i8 = ca20Var.w;
            if (i8 >= 0) {
                y0eVarC.p(13, i8);
            }
            if (ca20Var.f) {
                y0eVarC.p(14, 1L);
            } else {
                y0eVarC.p(14, 0L);
            }
            long j3 = ca20Var.x;
            if (j3 > 0) {
                y0eVarC.p(15, j3);
            }
            y0eVarC.p(16, ca20Var.z ? 1L : 0L);
            y0eVarC.p(17, ca20Var.y ? 1L : 0L);
            if (TextUtils.isEmpty(ca20Var.A)) {
                y0eVarC.t(18);
            } else {
                y0eVarC.r0(18, ca20Var.A);
            }
            y0eVarC.p(19, ca20Var.B ? 1L : 0L);
            y0eVarC.p(20, ca20Var.C ? 1L : 0L);
            if (TextUtils.isEmpty(ca20Var.D)) {
                y0eVarC.t(21);
            } else {
                y0eVarC.r0(21, ca20Var.D);
            }
            if (TextUtils.isEmpty(ca20Var.E)) {
                y0eVarC.t(22);
            } else {
                y0eVarC.r0(22, ca20Var.E);
            }
            int i9 = ca20Var.F;
            if (i9 >= 0) {
                y0eVarC.p(23, i9);
            }
            y0eVarC.p(24, ca20Var.g ? 1L : 0L);
            String str4 = ca20Var.G;
            if (str4 != null) {
                y0eVarC.r0(25, str4);
            } else {
                y0eVarC.t(25);
            }
            if (TextUtils.isEmpty(ca20Var.H)) {
                y0eVarC.t(26);
            } else {
                y0eVarC.r0(26, ca20Var.H);
            }
            y0eVarC.r0(27, ca20Var.h);
            y0eVarC.r0(28, ca20Var.i);
            y0eVarC.r0(29, ca20Var.j);
            y0eVarC.p(30, ca20Var.l ? 1L : 0L);
            y0eVarC.p(31, ca20Var.k ? 1L : 0L);
            Long l2 = ca20Var.m;
            if (l2 != null) {
                y0eVarC.p(32, l2.longValue());
            } else {
                y0eVarC.t(32);
            }
            String str5 = ca20Var.n;
            if (str5 != null) {
                y0eVarC.r0(33, str5);
            } else {
                y0eVarC.t(33);
            }
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("UserDao", "Error closing insert statement", e3);
            }
        }
    }

    public long I(lbz lbzVar) {
        y0e y0eVarC = this.b.c("insert into trackpoints(map_id, track_id, segment_id, lat, lng, time, systemtime, elevation, accuracy, speed, bearing, connectivity) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            y0eVarC.p(1, lbzVar.getMapId());
            y0eVarC.p(2, lbzVar.getTrackLocalId());
            y0eVarC.p(3, lbzVar.getSegmentLocalId());
            y0eVarC.p(4, (int) (lbzVar.getLatitude() * 1000000.0d));
            y0eVarC.p(5, (int) (lbzVar.getLongitude() * 1000000.0d));
            y0eVarC.p(6, lbzVar.getTime());
            y0eVarC.p(7, lbzVar.getSystemTime());
            y0eVarC.s(lbzVar.getAltitude(), 8);
            y0eVarC.s(lbzVar.getAccuracy(), 9);
            y0eVarC.s(lbzVar.getSpeed(), 10);
            y0eVarC.s(lbzVar.getBearing(), 11);
            y0eVarC.r0(12, "");
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("TrackPointLocationDao", "Error closing insert statement", e3);
            }
        }
    }

    public int J(y9i y9iVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = y9iVar.b;
        if (j2 > 0) {
            contentValues.put("remote_id", Long.valueOf(j2));
        }
        double d2 = y9iVar.d;
        if (d2 > 0.0d) {
            contentValues.put("distance_total", Double.valueOf(d2));
        }
        long j3 = y9iVar.e;
        if (j3 > -2147483648L) {
            contentValues.put("elevation_gain", Long.valueOf(j3));
        }
        long j4 = y9iVar.g;
        if (j4 > -2147483648L) {
            contentValues.put("elevation_loss", Long.valueOf(j4));
        }
        long j5 = y9iVar.h;
        if (j5 > -2147483648L) {
            contentValues.put("elevation_min", Long.valueOf(j5));
        }
        long j6 = y9iVar.i;
        if (j6 > -2147483648L) {
            contentValues.put("elevation_max", Long.valueOf(j6));
        }
        long j7 = y9iVar.j;
        if (j7 > -2147483648L) {
            contentValues.put("elevation_start", Long.valueOf(j7));
        }
        long j8 = y9iVar.k;
        if (j8 > -2147483648L) {
            contentValues.put("elevation_end", Long.valueOf(j8));
        }
        double d3 = y9iVar.l;
        if (d3 > Double.MIN_VALUE) {
            contentValues.put("speed_max", Double.valueOf(d3));
        }
        double d4 = y9iVar.m;
        if (d4 > Double.MIN_VALUE) {
            contentValues.put("speed_average", Double.valueOf(d4));
        }
        long j9 = y9iVar.o;
        if (j9 > -2147483648L) {
            contentValues.put("time_total", Long.valueOf(j9));
        }
        long j10 = y9iVar.n;
        if (j10 > -2147483648L) {
            contentValues.put("time_moving", Long.valueOf(j10));
        }
        long j11 = y9iVar.p;
        if (j11 > -2147483648L) {
            contentValues.put("time_start", Long.valueOf(j11));
        }
        long j12 = y9iVar.q;
        if (j12 > -2147483648L) {
            contentValues.put("time_end", Long.valueOf(j12));
        }
        long j13 = y9iVar.c;
        if (j13 > 0) {
            contentValues.put("map_id", Long.valueOf(j13));
        }
        double d5 = y9iVar.r;
        if (d5 != 0.0d) {
            contentValues.put("calories", Double.valueOf(d5));
        }
        long j14 = y9iVar.f;
        if (j14 > -2147483648L) {
            contentValues.put("elevation_gain_legacy", Long.valueOf(j14));
        }
        if (contentValues.size() <= 0) {
            return 0;
        }
        return this.b.y("line_geo_stats", 4, contentValues, "_id = ?", new String[]{String.valueOf(y9iVar.a)});
    }

    public int K(ubj ubjVar) {
        ContentValues contentValues = new ContentValues();
        double d2 = ubjVar.b;
        double d3 = ubjVar.c;
        if (d2 != Double.MIN_VALUE && d3 != Double.MIN_VALUE) {
            contentValues.put("lat", Double.valueOf(d2));
            contentValues.put("lng", Double.valueOf(d3));
            Locale locale = ec10.a;
            double d4 = d2 * 0.017453292519943295d;
            double dCos = Math.cos(d4);
            double dSin = Math.sin(d4);
            double d5 = d3 * 0.017453292519943295d;
            double dCos2 = Math.cos(d5);
            double dSin2 = Math.sin(d5);
            contentValues.put("coslatrad", Double.valueOf(dCos));
            contentValues.put("sinlatrad", Double.valueOf(dSin));
            contentValues.put("coslngrad", Double.valueOf(dCos2));
            contentValues.put("sinlngrad", Double.valueOf(dSin2));
        }
        String str = ubjVar.h;
        if (str != null) {
            contentValues.put("city", str);
        }
        String str2 = ubjVar.i;
        if (str2 != null) {
            contentValues.put("region", str2);
        }
        String str3 = ubjVar.j;
        if (str3 != null) {
            contentValues.put(AdRevenueScheme.COUNTRY, str3);
        }
        String str4 = ubjVar.k;
        if (str4 != null) {
            contentValues.put("postal_code", str4);
        }
        String str5 = ubjVar.l;
        if (str5 != null) {
            contentValues.put("addr1", str5);
        }
        String str6 = ubjVar.m;
        if (str6 != null) {
            contentValues.put("addr2", str6);
        }
        long j2 = ubjVar.n;
        if (j2 > 0) {
            contentValues.put("map_id", Long.valueOf(j2));
        }
        String str7 = ubjVar.o;
        if (str7 != null) {
            contentValues.put("region_name", str7);
        }
        String str8 = ubjVar.p;
        if (str8 != null) {
            contentValues.put("country_name", str8);
        }
        Long l2 = ubjVar.q;
        if (l2 != null && l2.longValue() != 0) {
            contentValues.put("city_id", ubjVar.q);
        }
        if (contentValues.size() > 0) {
            return this.b.y("locations", 4, contentValues, "_id = ?", new String[]{String.valueOf(ubjVar.a)});
        }
        y.a("LocationDao", "LocationDao update skipped, values null");
        return 0;
    }

    public void L(w8k w8kVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = w8kVar.b;
        if (j2 > 0) {
            contentValues.put("remote_id", Long.valueOf(j2));
        }
        long j3 = w8kVar.d;
        if (j3 > 0) {
            contentValues.put("map_id", Long.valueOf(j3));
        }
        long j4 = w8kVar.c;
        if (j4 > 0) {
            contentValues.put("remote_outer_id", Long.valueOf(j4));
        }
        String str = w8kVar.g;
        if (str != null) {
            contentValues.put(LinkHeader.Parameters.Title, str);
        }
        String str2 = w8kVar.h;
        if (str2 != null) {
            contentValues.put("description", str2);
        }
        String str3 = w8kVar.k;
        if (str3 != null) {
            contentValues.put("local_path", str3);
        }
        int i2 = w8kVar.l;
        if (i2 >= 0) {
            contentValues.put("like_count", Integer.valueOf(i2));
        }
        long j5 = w8kVar.i;
        if (j5 > 0) {
            contentValues.put("location_id", Long.valueOf(j5));
        }
        long j6 = w8kVar.j;
        if (j6 > 0) {
            contentValues.put("user_id", Long.valueOf(j6));
        }
        if (!TextUtils.isEmpty(w8kVar.e)) {
            contentValues.put("created_at", w8kVar.e);
        }
        if (!TextUtils.isEmpty(w8kVar.f)) {
            contentValues.put("updated_at", w8kVar.f);
        }
        contentValues.put("upload_attempt_count", Integer.valueOf(w8kVar.m));
        contentValues.put("isMarkedForSync", Integer.valueOf(w8kVar.n ? 1 : 0));
        contentValues.put("isMarkedForDeletion", Integer.valueOf(w8kVar.o ? 1 : 0));
        if (contentValues.size() > 0) {
            this.b.y("map_photos", 4, contentValues, "_id = ?", new String[]{String.valueOf(w8kVar.a)});
            return;
        }
        y.h("MapPhotoDao", "MapPhotoDao not updating, values null, entity:" + w8kVar);
    }

    public void j(long j2) {
        switch (this.a) {
            case 5:
                if (j2 > 0) {
                    this.b.e("locations", "_id = ?", new String[]{String.valueOf(j2)});
                }
                break;
            default:
                if (j2 > 0) {
                    this.b.e("map_photos", "_id = ?", new String[]{String.valueOf(j2)});
                }
                break;
        }
    }

    public void k() {
        y.g("TrailDao", String.format("Deleted %d trails", Integer.valueOf(this.b.e("trails", null, null))));
    }

    public c42 l(long j2) {
        osx osxVar = new osx("areas");
        osxVar.b = c;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        c42 c42VarA = cursorO.moveToFirst() ? a(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return c42VarA;
    }

    public ej3 m(long j2) {
        ej3 ej3Var;
        osx osxVar = new osx("bounds");
        osxVar.b = d;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            ej3Var = new ej3();
            ej3Var.setLocalId(cursorO.getLong(0));
            ej3Var.setTopLeftLatitude(cursorO.getDouble(1));
            ej3Var.setTopLeftLongitude(cursorO.getDouble(2));
            ej3Var.setBottomRightLatitude(cursorO.getDouble(3));
            ej3Var.setBottomRightLongitude(cursorO.getDouble(4));
        } else {
            ej3Var = null;
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ej3Var;
    }

    public y9i n(long j2) {
        y9i y9iVar;
        osx osxVar = new osx("line_geo_stats");
        osxVar.b = f;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            y9iVar = new y9i();
            y9iVar.a = cursorO.getLong(0);
            y9iVar.b = cursorO.getLong(1);
            y9iVar.d = cursorO.getDouble(2);
            y9iVar.e = cursorO.getLong(3);
            y9iVar.g = cursorO.getLong(4);
            y9iVar.h = cursorO.getLong(5);
            y9iVar.i = cursorO.getLong(6);
            y9iVar.j = cursorO.getLong(7);
            y9iVar.k = cursorO.getLong(8);
            y9iVar.m = cursorO.getDouble(9);
            y9iVar.l = cursorO.getDouble(10);
            y9iVar.o = cursorO.getLong(11);
            y9iVar.n = cursorO.getLong(12);
            y9iVar.p = cursorO.getLong(13);
            y9iVar.q = cursorO.getLong(14);
            y9iVar.r = cursorO.getDouble(15);
            y9iVar.f = cursorO.getLong(16);
        } else {
            y9iVar = null;
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return y9iVar;
    }

    public ubj o(long j2) {
        osx osxVar = new osx("locations");
        osxVar.b = h;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        ubj ubjVarE = cursorO.moveToFirst() ? e(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ubjVarE;
    }

    public w8k p(long j2) {
        osx osxVar = new osx("map_photos");
        osxVar.b = j;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        w8k w8kVarG = cursorO.moveToFirst() ? g(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return w8kVarG;
    }

    public ruq q(long j2) {
        ruq ruqVar;
        osx osxVar = new osx("polylines");
        osxVar.b = k;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            ruqVar = new ruq();
            ruqVar.a = cursorO.getLong(0);
            ruqVar.b = cursorO.getString(1);
            ruqVar.c = cursorO.getString(2);
            ruqVar.d = cursorO.getString(3);
        } else {
            ruqVar = null;
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ruqVar;
    }

    public ca20 r(long j2) {
        osx osxVar = new osx("users");
        osxVar.b = r;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        ca20 ca20VarI = cursorO.moveToFirst() ? i(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ca20VarI;
    }

    public ArrayList s(long j2) {
        osx osxVar = new osx("map_photos");
        osxVar.b = j;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "map_id=? AND isMarkedForDeletion= 0";
        osxVar.d = strArr;
        osxVar.e = "remote_id ASC";
        return h(this.b.o(osxVar.a()));
    }

    public ArrayList t(long j2, String str) {
        ArrayList arrayList = new ArrayList();
        osx osxVar = new osx("map_markers");
        osxVar.b = i;
        String[] strArr = {String.valueOf(j2), str};
        osxVar.c = "map_id = ? AND type = ? AND isMarkedForDeletion = 0";
        osxVar.d = strArr;
        osxVar.e = "sort_order ASC, remote_id ASC, _id ASC";
        Cursor cursorO = this.b.o(osxVar.a());
        if (cursorO.moveToFirst()) {
            do {
                arrayList.add(f(cursorO));
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return arrayList;
    }

    public ubj u(double d2, double d3) {
        osx osxVar = new osx("locations");
        osxVar.b = h;
        String[] strArr = {String.valueOf(d2), String.valueOf(d3)};
        osxVar.c = "lat = ? AND lng = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        ubj ubjVarE = cursorO.moveToFirst() ? e(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ubjVarE;
    }

    public ca20 v(long j2) {
        osx osxVar = new osx("users");
        osxVar.b = r;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "remote_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        ca20 ca20VarI = cursorO.moveToFirst() ? i(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return ca20VarI;
    }

    public x0y w(long j2, String str) {
        osx osxVar = new osx("sync_status_overall");
        osxVar.b = m;
        String[] strArr = {String.valueOf(j2), str};
        osxVar.c = "user_id = ? AND type = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.b.o(osxVar.a());
        x0y x0yVarC = cursorO.moveToFirst() ? c(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return x0yVarC;
    }

    public ArrayList x(long j2) {
        osx osxVar = new osx("line_segments");
        osxVar.b = g;
        String[] strArr = {String.valueOf(j2)};
        osxVar.c = "line_id = ?";
        osxVar.d = strArr;
        osxVar.e = "sequence_num ASC, _id ASC";
        Cursor cursorO = this.b.o(osxVar.a());
        ArrayList arrayList = new ArrayList();
        if (cursorO.moveToFirst()) {
            do {
                gci gciVar = new gci();
                gciVar.a = cursorO.getLong(0);
                gciVar.b = cursorO.getLong(1);
                gciVar.c = cursorO.getLong(2);
                gciVar.d = cursorO.getLong(3);
                gciVar.e = cursorO.getLong(4);
                gciVar.f = cursorO.getLong(5);
                gciVar.g = cursorO.getLong(6);
                gciVar.h = cursorO.getLong(7);
                gciVar.i = cursorO.getLong(9);
                gciVar.j = cursorO.getInt(10) == 1;
                arrayList.add(gciVar);
            } while (cursorO.moveToNext());
        }
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return arrayList;
    }

    public long y(c42 c42Var) {
        y0e y0eVarC = this.b.c("insert into areas(remote_id, name, description, type, location_id, bounds_id, points_data, perimeter, area, group_id, map_id, layer_uid, is_marked_for_modification) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            y0eVarC.p(1, c42Var.b);
            String str = c42Var.c;
            if (str != null) {
                y0eVarC.r0(2, str);
            }
            String str2 = c42Var.d;
            if (str2 != null) {
                y0eVarC.r0(3, str2);
            }
            y0eVarC.p(4, c42Var.e);
            long j2 = c42Var.f;
            if (j2 != 0) {
                y0eVarC.p(5, j2);
            }
            long j3 = c42Var.g;
            if (j3 != 0) {
                y0eVarC.p(6, j3);
            }
            String str3 = c42Var.h;
            if (str3 != null) {
                y0eVarC.r0(7, str3);
            }
            y0eVarC.p(8, c42Var.i);
            y0eVarC.p(9, c42Var.j);
            long j4 = c42Var.k;
            if (j4 != 0) {
                y0eVarC.p(10, j4);
            }
            long j5 = c42Var.l;
            if (j5 != 0) {
                y0eVarC.p(11, j5);
            }
            String str4 = c42Var.m;
            if (str4 != null) {
                y0eVarC.r0(12, str4);
            }
            y0eVarC.p(13, c42Var.n ? 1L : 0L);
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("AreaDao", "Error closing insert statement", e3);
            }
        }
    }

    public long z(ej3 ej3Var) {
        y0e y0eVarC = this.b.c("insert into bounds(latitude_top_left, latitude_top_left_sin_rad, latitude_top_left_cos_rad, longitude_top_left, longitude_top_left_sin_rad, longitude_top_left_cos_rad, latitude_bottom_right, latitude_bottom_right_sin_rad, latitude_bottom_right_cos_rad, longitude_bottom_right, longitude_bottom_right_sin_rad, longitude_bottom_right_cos_rad) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
        try {
            double topLeftLatitude = ej3Var.getTopLeftLatitude();
            if (topLeftLatitude != Double.MIN_VALUE) {
                y0eVarC.s(topLeftLatitude, 1);
                Locale locale = ec10.a;
                double d2 = topLeftLatitude * 0.017453292519943295d;
                double dSin = Math.sin(d2);
                double dCos = Math.cos(d2);
                y0eVarC.s(dSin, 2);
                y0eVarC.s(dCos, 3);
            }
            double topLeftLongitude = ej3Var.getTopLeftLongitude();
            if (topLeftLongitude != Double.MIN_VALUE) {
                y0eVarC.s(topLeftLongitude, 4);
                Locale locale2 = ec10.a;
                double d3 = topLeftLongitude * 0.017453292519943295d;
                double dSin2 = Math.sin(d3);
                double dCos2 = Math.cos(d3);
                y0eVarC.s(dSin2, 5);
                y0eVarC.s(dCos2, 6);
            }
            double bottomRightLatitude = ej3Var.getBottomRightLatitude();
            if (bottomRightLatitude != Double.MIN_VALUE) {
                y0eVarC.s(bottomRightLatitude, 7);
                Locale locale3 = ec10.a;
                double d4 = bottomRightLatitude * 0.017453292519943295d;
                double dSin3 = Math.sin(d4);
                double dCos3 = Math.cos(d4);
                y0eVarC.s(dSin3, 8);
                y0eVarC.s(dCos3, 9);
            }
            double bottomRightLongitude = ej3Var.getBottomRightLongitude();
            if (bottomRightLongitude != Double.MIN_VALUE) {
                y0eVarC.s(bottomRightLongitude, 10);
                Locale locale4 = ec10.a;
                double d5 = bottomRightLongitude * 0.017453292519943295d;
                double dSin4 = Math.sin(d5);
                double dCos4 = Math.cos(d5);
                y0eVarC.s(dSin4, 11);
                y0eVarC.s(dCos4, 12);
            }
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e2) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e3) {
                y.b("BoundsDao", "Error closing insert statement", e3);
            }
        }
    }

    public /* synthetic */ rz1(byte b) {
        this.a = b;
    }

    public rz1() {
        this.a = (byte) 17;
        this.b = null;
    }
}
