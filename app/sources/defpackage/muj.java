package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import com.mapbox.common.MapboxServices;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class muj {
    public static final String[] b = {"_id", "remote_id", "created_at", LinkHeader.Parameters.Type, "slug", "name", a("description"), "user_id", "location_id", "bounds_id", "trail_id", "is_marked_for_deletion", "is_marked_for_modification", "original_map_remote_id", "detail_level", "CASE WHEN length(splits_json) > 500000 THEN NULL ELSE splits_json END AS splits_json", "rating", "activity_id", a("review_comment"), "description_source", "data_uid", "summary_stats_json", "photo_count", "privacy_level", "profile_photo_id", "do_not_delete", "navigator_do_not_delete", "rating_reason_uids", "difficulty", "parking_condition_uids", a("attribution"), "updated_at"};
    public q0e a;

    public static String a(String str) {
        return u.j("substr(", str, ", 1, 100000) AS ", str);
    }

    public static ekk b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        ekk ekkVar = new ekk();
        ekkVar.a = cursor.getLong(0);
        ekkVar.b = cursor.getLong(1);
        ekkVar.c = cursor.getString(2);
        ekkVar.e = cursor.getString(3);
        ekkVar.f = cursor.getString(4);
        ekkVar.g = cursor.getString(5);
        ekkVar.h = cursor.getString(6);
        ekkVar.j = cursor.getLong(7);
        ekkVar.k = cursor.getLong(8);
        ekkVar.l = cursor.getLong(9);
        ekkVar.m = cursor.getLong(10);
        ekkVar.n = cursor.getInt(11) != 0;
        ekkVar.r = cursor.getInt(12) != 0;
        ekkVar.s = cursor.getLong(13);
        ekkVar.t = cursor.getInt(14);
        ekkVar.u = cursor.getString(15);
        ekkVar.v = cursor.getInt(16);
        if (!cursor.isNull(17)) {
            ekkVar.w = Long.valueOf(cursor.getLong(17));
        }
        ekkVar.x = cursor.getString(18);
        ekkVar.i = cursor.getString(19);
        ekkVar.y = cursor.getString(20);
        ekkVar.z = cursor.getString(21);
        ekkVar.A = cursor.getInt(22);
        ekkVar.B = cursor.getString(23);
        ekkVar.C = cursor.getInt(24);
        ekkVar.o = cursor.getInt(25) != 0;
        ekkVar.p = cursor.getInt(26) != 0;
        ekkVar.q = cursor.getString(27);
        ekkVar.D = cursor.getInt(28);
        ekkVar.E = cursor.getString(29);
        ekkVar.F = cursor.getString(30);
        ekkVar.d = cursor.getString(31);
        return ekkVar;
    }

    public static ekk c(Cursor cursor) {
        ekk ekkVarB = cursor.moveToFirst() ? b(cursor) : null;
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return ekkVarB;
    }

    public static ArrayList d(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                ekk ekkVarB = b(cursor);
                if (ekkVarB != null) {
                    arrayList.add(ekkVarB);
                }
            } while (cursor.moveToNext());
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    public final ArrayList e(long j) {
        String[] strArr = {String.valueOf(j)};
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = b;
        osxVar.c = "user_id=? AND is_marked_for_deletion=1";
        osxVar.d = strArr;
        osxVar.e = "created_at DESC";
        return d(this.a.o(osxVar.a()));
    }

    public final ekk f(long j) {
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = b;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        return c(this.a.o(osxVar.a()));
    }

    public final ekk g(long j) {
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = b;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "remote_id = ?";
        osxVar.d = strArr;
        osxVar.b("1");
        return c(this.a.o(osxVar.a()));
    }

    public final ArrayList h(int i, long j, v710 v710Var) {
        String[] strArr = {"track", Long.toString(j)};
        String strX = t2j.X(v710Var);
        osx osxVar = new osx(MapboxServices.MAPS);
        osxVar.b = b;
        osxVar.c = "type=? AND trail_id=?";
        osxVar.d = strArr;
        if (!strX.isEmpty()) {
            osxVar.e = strX;
        }
        if (i > 0) {
            osxVar.b(String.valueOf(i));
        }
        return d(this.a.o(osxVar.a()));
    }

    public final void i(ekk ekkVar) {
        ContentValues contentValues = new ContentValues();
        String str = ekkVar.c;
        if (str != null) {
            contentValues.put("created_at", str);
        }
        String str2 = ekkVar.d;
        if (str2 != null) {
            contentValues.put("updated_at", str2);
        }
        String str3 = ekkVar.e;
        if (str3 != null) {
            contentValues.put(LinkHeader.Parameters.Type, str3.trim());
        }
        String str4 = ekkVar.f;
        if (str4 != null) {
            contentValues.put("slug", str4.trim());
        }
        String str5 = ekkVar.g;
        if (str5 != null) {
            contentValues.put("name", str5);
        }
        String str6 = ekkVar.h;
        if (str6 != null) {
            contentValues.put("description", str6);
        }
        String str7 = ekkVar.i;
        if (str7 != null) {
            contentValues.put("description_source", str7);
        }
        long j = ekkVar.j;
        if (j > 0) {
            contentValues.put("user_id", Long.valueOf(j));
        }
        long j2 = ekkVar.k;
        if (j2 > 0) {
            contentValues.put("location_id", Long.valueOf(j2));
        }
        long j3 = ekkVar.l;
        if (j3 > 0) {
            contentValues.put("bounds_id", Long.valueOf(j3));
        }
        contentValues.put("trail_id", Long.valueOf(ekkVar.m));
        long j4 = ekkVar.b;
        if (j4 > 0) {
            contentValues.put("remote_id", Long.valueOf(j4));
        }
        contentValues.put("is_marked_for_deletion", Integer.valueOf(ekkVar.n ? 1 : 0));
        contentValues.put("is_marked_for_modification", Integer.valueOf(ekkVar.r ? 1 : 0));
        long j5 = ekkVar.s;
        if (j5 > 0) {
            contentValues.put("original_map_remote_id", Long.valueOf(j5));
        }
        contentValues.put("detail_level", Integer.valueOf(ekkVar.t));
        contentValues.put("splits_json", ekkVar.u);
        contentValues.put("rating", Integer.valueOf(ekkVar.v));
        contentValues.put("activity_id", ekkVar.w);
        contentValues.put("review_comment", ekkVar.x);
        contentValues.put("summary_stats_json", ekkVar.z);
        contentValues.put("photo_count", Integer.valueOf(ekkVar.A));
        contentValues.put("privacy_level", ekkVar.B);
        contentValues.put("profile_photo_id", Long.valueOf(ekkVar.C));
        contentValues.put("do_not_delete", Integer.valueOf(ekkVar.o ? 1 : 0));
        contentValues.put("navigator_do_not_delete", Integer.valueOf(ekkVar.p ? 1 : 0));
        contentValues.put("rating_reason_uids", ekkVar.q);
        contentValues.put("difficulty", Integer.valueOf(ekkVar.D));
        contentValues.put("parking_condition_uids", ekkVar.E);
        contentValues.put("attribution", ekkVar.F);
        if (contentValues.size() <= 0) {
            return;
        }
        this.a.y(MapboxServices.MAPS, 4, contentValues, "_id = ?", new String[]{String.valueOf(ekkVar.a)});
    }
}
