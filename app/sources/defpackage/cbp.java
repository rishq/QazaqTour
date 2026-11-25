package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cbp implements sy0, xa0 {
    public final Long a;
    public final Double b;
    public final al0 c;
    public final String d;
    public final qn0 e;
    public final Long f;
    public final String g;
    public final String h;

    public cbp(Long l, Double d, al0 al0Var, String str, qn0 qn0Var, Long l2, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.a = l;
        this.b = d;
        this.c = al0Var;
        this.d = str;
        this.e = qn0Var;
        this.f = l2;
        this.g = str2;
        this.h = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("attempts", new jz0(this.a.longValue()));
        linkedHashMapW.put("estimated download size", new wc0(this.b.doubleValue()));
        al0 al0Var = this.c;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.e;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("num trails", new jz0(this.f.longValue()));
        linkedHashMapW.put("park download attempt id", new sz0(this.g));
        linkedHashMapW.put("park id", new sz0(this.h));
        gb0Var.b("park download package started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDownloadPackageStarted : ", sjk.e(new Pair("attempts", this.a), new Pair("estimated_download_size", this.b), new Pair("is_retry", null), new Pair("map_base_layer", this.c), new Pair("network_subtype", this.d), new Pair("network_type", this.e), new Pair("num_trails", this.f), new Pair("park_download_attempt_id", this.g), new Pair(mcp.ParkIdAttributeKey, this.h), new Pair("scenario", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cbp)) {
            return false;
        }
        cbp cbpVar = (cbp) obj;
        return this.a.equals(cbpVar.a) && this.b.equals(cbpVar.b) && this.c == cbpVar.c && Intrinsics.f(this.d, cbpVar.d) && this.e == cbpVar.e && this.f.equals(cbpVar.f) && Intrinsics.f(this.g, cbpVar.g) && Intrinsics.f(this.h, cbpVar.h);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 961;
        al0 al0Var = this.c;
        int iHashCode2 = (iHashCode + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        qn0 qn0Var = this.e;
        return fbu.a(fbu.a(coi.e(this.f, (iHashCode3 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31, 31), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParkDownloadPackageStartedEvent(attempts=");
        sb.append(this.a);
        sb.append(", estimated_download_size=");
        sb.append(this.b);
        sb.append(", is_retry=null, map_base_layer=");
        sb.append(this.c);
        sb.append(", network_subtype=");
        sb.append(this.d);
        sb.append(", network_type=");
        sb.append(this.e);
        sb.append(", num_trails=");
        sb.append(this.f);
        sb.append(", park_download_attempt_id=");
        return rr4.r(sb, this.g, ", park_id=", this.h, ", scenario=null)");
    }
}
