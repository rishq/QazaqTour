package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kcp implements sy0, xa0 {
    public final yo0 a;
    public final Double b;
    public final Long c;
    public final String d;

    public kcp(yo0 yo0Var, Double d, Long l, String str) {
        yo0Var.getClass();
        str.getClass();
        this.a = yo0Var;
        this.b = d;
        this.c = l;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("download location", new sz0(this.a.getAnalyticsValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("estimated download size", new wc0(d.doubleValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("num trails", new jz0(l.longValue()));
        }
        linkedHashMapW.put("park id", new sz0(this.d));
        gb0Var.b("park download tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDownloadTapped : ", sjk.e(new Pair("download_location", this.a), new Pair("estimated_download_size", this.b), new Pair("num_trails", this.c), new Pair(mcp.ParkIdAttributeKey, this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kcp)) {
            return false;
        }
        kcp kcpVar = (kcp) obj;
        return this.a == kcpVar.a && Intrinsics.f(this.b, kcpVar.b) && Intrinsics.f(this.c, kcpVar.c) && Intrinsics.f(this.d, kcpVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.c;
        return this.d.hashCode() + ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ParkDownloadTappedEvent(download_location=" + this.a + ", estimated_download_size=" + this.b + ", num_trails=" + this.c + ", park_id=" + this.d + ")";
    }
}
