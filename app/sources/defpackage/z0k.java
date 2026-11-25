package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z0k implements sy0, xa0, w2d {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public z0k(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        d6e.z(str, str2, str4, str7);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("applicationState", new sz0("foreground"));
        linkedHashMap.put("attempts", new jz0(this.a));
        linkedHashMap.put("downloadId", new sz0(this.b));
        linkedHashMap.put("duration", new jz0(0L));
        linkedHashMap.put("error_text", new sz0(""));
        linkedHashMap.put("layer", new sz0(this.c));
        linkedHashMap.put("mapId", new sz0(this.d));
        linkedHashMap.put("mapLocalId", new sz0(this.e));
        linkedHashMap.put("stats", new sz0(""));
        linkedHashMap.put("status", new sz0(this.f));
        linkedHashMap.put("tiles_expected", new jz0(0L));
        linkedHashMap.put("tiles_failed", new jz0(0L));
        linkedHashMap.put("tiles_successful", new jz0(0L));
        linkedHashMap.put("tiles_unexpected", new jz0(0L));
        linkedHashMap.put("timestamp", new sz0(this.g));
        linkedHashMap.put("userId", new sz0(this.h));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Map_Layer_Download", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("application state", new sz0("foreground"));
        linkedHashMapW.put("attempts", new jz0(this.a));
        linkedHashMapW.put("download id", new sz0(this.b));
        linkedHashMapW.put("duration", new jz0(0L));
        linkedHashMapW.put("error text", new sz0(""));
        linkedHashMapW.put("layer", new sz0(this.c));
        linkedHashMapW.put("map id", new sz0(this.d));
        linkedHashMapW.put("map local id", new sz0(this.e));
        linkedHashMapW.put("stats", new sz0(""));
        linkedHashMapW.put("status", new sz0(this.f));
        linkedHashMapW.put("tiles expected", new jz0(0L));
        linkedHashMapW.put("tiles failed", new jz0(0L));
        linkedHashMapW.put("tiles successful", new jz0(0L));
        linkedHashMapW.put("tiles unexpected", new jz0(0L));
        linkedHashMapW.put("timestamp", new sz0(this.g));
        linkedHashMapW.put("user id", new sz0(this.h));
        gb0Var.b("map layer download", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownload : ", sjk.e(new Pair("actual_download_size", null), new Pair("application_state", "foreground"), new Pair("attempts", Long.valueOf(this.a)), new Pair("download_id", this.b), new Pair("duration", 0L), new Pair("error_text", ""), new Pair("estimated_download_size", null), new Pair("layer", this.c), new Pair("map_id", this.d), new Pair("map_local_id", this.e), new Pair("map_type", null), new Pair("num_trails", null), new Pair("stats", ""), new Pair("status", this.f), new Pair("tiles_expected", 0L), new Pair("tiles_failed", 0L), new Pair("tiles_successful", 0L), new Pair("tiles_unexpected", 0L), new Pair("timestamp", this.g), new Pair("user_id", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0k)) {
            return false;
        }
        z0k z0kVar = (z0k) obj;
        return this.a == z0kVar.a && Intrinsics.f(this.b, z0kVar.b) && Intrinsics.f(this.c, z0kVar.c) && this.d.equals(z0kVar.d) && Intrinsics.f(this.e, z0kVar.e) && this.f.equals(z0kVar.f) && this.g.equals(z0kVar.g) && Intrinsics.f(this.h, z0kVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + fbu.a(u.b(u.b(u.b(u.b(fbu.a(fbu.a(fbu.a(fbu.a(u.b(fbu.a(u.b(1984457027 * 31, 31, this.a), 31, this.b), 29791, 0L), 31, this.c), 31, this.d), 923521, this.e), 31, this.f), 31, 0L), 31, 0L), 31, 0L), 31, 0L), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "MapLayerDownloadEvent(actual_download_size=null, application_state=foreground, attempts=", ", download_id=", this.b);
        rr4.B(sbS, ", duration=0, error_text=, estimated_download_size=null, layer=", this.c, ", map_id=", this.d);
        rr4.B(sbS, ", map_local_id=", this.e, ", map_type=null, num_trails=null, stats=, status=", this.f);
        rr4.B(sbS, ", tiles_expected=0, tiles_failed=0, tiles_successful=0, tiles_unexpected=0, timestamp=", this.g, ", user_id=", this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
