package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l1k implements sy0, xa0 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;
    public final long e;
    public final String f;

    public l1k(long j, String str, long j2, String str2, long j3, String str3) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
        this.e = j3;
        this.f = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("age of map download in hours", new jz0(this.a));
        linkedHashMapW.put("download timestamp", new sz0(this.b));
        linkedHashMapW.put("map id", new jz0(this.c));
        linkedHashMapW.put("map layer id", new sz0(this.d));
        linkedHashMapW.put("map local id", new jz0(this.e));
        linkedHashMapW.put("map viewed timestamp", new sz0(this.f));
        gb0Var.b("map layer download viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadViewed : ", sjk.e(new Pair("age_of_map_download_in_hours", Long.valueOf(this.a)), new Pair("download_timestamp", this.b), new Pair("map_id", Long.valueOf(this.c)), new Pair("map_layer_id", this.d), new Pair("map_local_id", Long.valueOf(this.e)), new Pair("map_viewed_timestamp", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1k)) {
            return false;
        }
        l1k l1kVar = (l1k) obj;
        return this.a == l1kVar.a && Intrinsics.f(this.b, l1kVar.b) && this.c == l1kVar.c && Intrinsics.f(this.d, l1kVar.d) && this.e == l1kVar.e && Intrinsics.f(this.f, l1kVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + u.b(fbu.a(u.b(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "MapLayerDownloadViewedEvent(age_of_map_download_in_hours=", ", download_timestamp=", this.b);
        u.B(this.c, ", map_id=", ", map_layer_id=", sbS);
        sh5.t(this.e, this.d, ", map_local_id=", sbS);
        return u.q(sbS, ", map_viewed_timestamp=", this.f, ")");
    }
}
