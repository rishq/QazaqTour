package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class adp implements sy0, xa0 {
    public final Double a;
    public final Long b;
    public final String c;
    public final yo0 d;

    public adp(yo0 yo0Var, Double d, Long l, String str) {
        str.getClass();
        yo0Var.getClass();
        this.a = d;
        this.b = l;
        this.c = str;
        this.d = yo0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("estimated download size", new wc0(this.a.doubleValue()));
        linkedHashMapW.put("num trails", new jz0(this.b.longValue()));
        linkedHashMapW.put("park id", new sz0(this.c));
        linkedHashMapW.put("source", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("park downloads educational sheet viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDownloadsEducationalSheetViewed : ", sjk.e(new Pair("estimated_download_size", this.a), new Pair("num_trails", this.b), new Pair(mcp.ParkIdAttributeKey, this.c), new Pair("source", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adp)) {
            return false;
        }
        adp adpVar = (adp) obj;
        return this.a.equals(adpVar.a) && this.b.equals(adpVar.b) && Intrinsics.f(this.c, adpVar.c) && this.d == adpVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(coi.e(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "ParkDownloadsEducationalSheetViewedEvent(estimated_download_size=" + this.a + ", num_trails=" + this.b + ", park_id=" + this.c + ", source=" + this.d + ")";
    }
}
