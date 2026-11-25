package defpackage;

import android.database.Cursor;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jgz {
    public static final String[] b = {"_id", LinkHeader.Parameters.Type, "uid", "name", "active", "sort_order"};
    public q0e a;

    public static igz a(Cursor cursor) {
        if (cursor != null) {
            return new igz(cursor.getInt(5), cursor.getLong(0), cursor.getString(1), cursor.getString(2), cursor.getString(3), cursor.getInt(4) != 0);
        }
        return null;
    }

    public static ArrayList b(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                igz igzVarA = a(cursor);
                if (igzVarA != null) {
                    arrayList.add(igzVarA);
                }
            } while (cursor.moveToNext());
        }
        if (!cursor.isClosed()) {
            cursor.close();
        }
        return arrayList;
    }

    public static String e(ggz.b bVar) {
        if (bVar == null) {
            return "";
        }
        switch (hgz.a[bVar.ordinal()]) {
            case 1:
                return ggz.ACTIVITY;
            case 2:
                return ggz.FEATURE;
            case 3:
                return ggz.OBSTACLE;
            case 4:
                return ggz.RATING_REASON;
            case 5:
                return ggz.TRAIL_INFO;
            case 6:
                return "condition_option";
            default:
                y.c("TrailAttributeDao", "Unknown attribute type", true);
                return "";
        }
    }

    public final igz c(long j) {
        osx osxVar = new osx("trail_attributes");
        osxVar.b = b;
        String[] strArr = {String.valueOf(j)};
        osxVar.c = "_id= ?";
        osxVar.d = strArr;
        osxVar.b("1");
        Cursor cursorO = this.a.o(osxVar.a());
        igz igzVarA = cursorO.moveToFirst() ? a(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return igzVarA;
    }

    public final ArrayList d() {
        osx osxVar = new osx("trail_attributes");
        osxVar.b = b;
        osxVar.e = LinkHeader.Parameters.Type;
        return b(this.a.o(osxVar.a()));
    }

    public final igz f(String str, String str2) {
        osx osxVar = new osx("trail_attributes");
        osxVar.b = b;
        osxVar.c = "type = ? AND uid = ?";
        osxVar.d = new String[]{str, str2};
        osxVar.b("1");
        Cursor cursorO = this.a.o(osxVar.a());
        igz igzVarA = cursorO.moveToFirst() ? a(cursorO) : null;
        if (!cursorO.isClosed()) {
            cursorO.close();
        }
        return igzVarA;
    }

    public final long g(igz igzVar) {
        String str = igzVar.b;
        String str2 = igzVar.c;
        if (str == null || str2 == null) {
            k530.m("ERROR, can't save trail attribute without type and uid");
            return 0L;
        }
        y.e("TrailAttributeDao", String.format("insert - %s - %s - %s - %d", str2, igzVar.d, str, Integer.valueOf(igzVar.f)));
        y0e y0eVarC = this.a.c("insert into trail_attributes(type, uid, name, active, sort_order) values (?, ?, ?, ?, ?)");
        try {
            y0eVarC.r0(1, str);
            y0eVarC.r0(2, str2);
            y0eVarC.r0(3, igzVar.d);
            y0eVarC.p(4, igzVar.e ? 1L : 0L);
            y0eVarC.p(5, igzVar.f);
            long jB = y0eVarC.b();
            try {
                return jB;
            } catch (IOException e) {
                return jB;
            }
        } finally {
            try {
                y0eVarC.close();
            } catch (IOException e2) {
                y.b("TrailAttributeDao", "Error closing insert statement", e2);
            }
        }
    }
}
