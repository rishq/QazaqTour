package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbp implements sy0, xa0 {
    public final Double a;
    public final Double b;
    public final Double c;
    public final gl0 d;
    public final String e;
    public final ii0 f;
    public final al0 g;
    public final String h;
    public final qn0 i;
    public final Long j;
    public final String k;
    public final String l;

    public bbp(Double d, Double d2, Double d3, gl0 gl0Var, String str, ii0 ii0Var, al0 al0Var, String str2, qn0 qn0Var, Long l, String str3, String str4) {
        gl0Var.getClass();
        str3.getClass();
        str4.getClass();
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = gl0Var;
        this.e = str;
        this.f = ii0Var;
        this.g = al0Var;
        this.h = str2;
        this.i = qn0Var;
        this.j = l;
        this.k = str3;
        this.l = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("actual download size", new wc0(d.doubleValue()));
        }
        Double d2 = this.b;
        if (d2 != null) {
            linkedHashMapW.put("completed fraction", new wc0(d2.doubleValue()));
        }
        linkedHashMapW.put("duration", new wc0(this.c.doubleValue()));
        linkedHashMapW.put("error", new sz0(this.d.getAnalyticsValue()));
        String str = this.e;
        if (str != null) {
            u.C(str, "error detail", linkedHashMapW);
        }
        ii0 ii0Var = this.f;
        if (ii0Var != null) {
            linkedHashMapW.put("failure origin", new sz0(ii0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.g;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        String str2 = this.h;
        if (str2 != null) {
            u.C(str2, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.i;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("num trails", new jz0(this.j.longValue()));
        linkedHashMapW.put("park download attempt id", new sz0(this.k));
        linkedHashMapW.put("park id", new sz0(this.l));
        gb0Var.b("park download package failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDownloadPackageFailed : ", sjk.e(new Pair("actual_download_size", this.a), new Pair("attempts", null), new Pair("completed_fraction", this.b), new Pair("duration", this.c), new Pair("error", this.d), new Pair("error_detail", this.e), new Pair("failure_origin", this.f), new Pair("is_retry", null), new Pair("map_base_layer", this.g), new Pair("network_subtype", this.h), new Pair("network_type", this.i), new Pair("num_trails", this.j), new Pair("park_download_attempt_id", this.k), new Pair(mcp.ParkIdAttributeKey, this.l)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bbp)) {
            return false;
        }
        bbp bbpVar = (bbp) obj;
        return Intrinsics.f(this.a, bbpVar.a) && Intrinsics.f(this.b, bbpVar.b) && this.c.equals(bbpVar.c) && this.d == bbpVar.d && Intrinsics.f(this.e, bbpVar.e) && this.f == bbpVar.f && this.g == bbpVar.g && Intrinsics.f(this.h, bbpVar.h) && this.i == bbpVar.i && this.j.equals(bbpVar.j) && Intrinsics.f(this.k, bbpVar.k) && Intrinsics.f(this.l, bbpVar.l);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 961;
        Double d2 = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ii0 ii0Var = this.f;
        int iHashCode4 = (iHashCode3 + (ii0Var == null ? 0 : ii0Var.hashCode())) * 961;
        al0 al0Var = this.g;
        int iHashCode5 = (iHashCode4 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        String str2 = this.h;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        qn0 qn0Var = this.i;
        return this.l.hashCode() + fbu.a(coi.e(this.j, (iHashCode6 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31, 31), 31, this.k);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParkDownloadPackageFailedEvent(actual_download_size=");
        sb.append(this.a);
        sb.append(", attempts=null, completed_fraction=");
        sb.append(this.b);
        sb.append(", duration=");
        sb.append(this.c);
        sb.append(", error=");
        sb.append(this.d);
        sb.append(", error_detail=");
        sb.append(this.e);
        sb.append(", failure_origin=");
        sb.append(this.f);
        sb.append(", is_retry=null, map_base_layer=");
        sb.append(this.g);
        sb.append(", network_subtype=");
        sb.append(this.h);
        sb.append(", network_type=");
        sb.append(this.i);
        sb.append(", num_trails=");
        sb.append(this.j);
        sb.append(", park_download_attempt_id=");
        return rr4.r(sb, this.k, ", park_id=", this.l, ")");
    }
}
