package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b02 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final Long c;
    public final gl0 d;
    public final String e;
    public final ii0 f;
    public final Boolean g;
    public final al0 h;
    public final qn0 i;

    public b02(String str, String str2, Long l, gl0 gl0Var, String str3, ii0 ii0Var, Boolean bool, al0 al0Var, qn0 qn0Var) {
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = gl0Var;
        this.e = str3;
        this.f = ii0Var;
        this.g = bool;
        this.h = al0Var;
        this.i = qn0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "area download attempt id", linkedHashMapW);
        }
        String str2 = this.b;
        if (str2 != null) {
            u.C(str2, "area download id", linkedHashMapW);
        }
        linkedHashMapW.put("attempts", new jz0(this.c.longValue()));
        gl0 gl0Var = this.d;
        if (gl0Var != null) {
            linkedHashMapW.put("error", new sz0(gl0Var.getAnalyticsValue()));
        }
        String str3 = this.e;
        if (str3 != null) {
            u.C(str3, "error detail", linkedHashMapW);
        }
        ii0 ii0Var = this.f;
        if (ii0Var != null) {
            linkedHashMapW.put("failure origin", new sz0(ii0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("is retry", new gc0(this.g.booleanValue()));
        al0 al0Var = this.h;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        qn0 qn0Var = this.i;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        gb0Var.b("area download failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadFailed : ", sjk.e(new Pair("area_download_attempt_id", this.a), new Pair("area_download_id", this.b), new Pair("attempts", this.c), new Pair("error", this.d), new Pair("error_detail", this.e), new Pair("failure_origin", this.f), new Pair("is_retry", this.g), new Pair("map_base_layer", this.h), new Pair("network_subtype", null), new Pair("network_type", this.i), new Pair("requested_num_trails", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b02)) {
            return false;
        }
        b02 b02Var = (b02) obj;
        return Intrinsics.f(this.a, b02Var.a) && Intrinsics.f(this.b, b02Var.b) && this.c.equals(b02Var.c) && this.d == b02Var.d && Intrinsics.f(this.e, b02Var.e) && this.f == b02Var.f && this.g.equals(b02Var.g) && this.h == b02Var.h && this.i == b02Var.i;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iE = coi.e(this.c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        gl0 gl0Var = this.d;
        int iHashCode2 = (iE + (gl0Var == null ? 0 : gl0Var.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ii0 ii0Var = this.f;
        int iC = cy3.c(this.g, (iHashCode3 + (ii0Var == null ? 0 : ii0Var.hashCode())) * 31, 31);
        al0 al0Var = this.h;
        int iHashCode4 = (iC + (al0Var == null ? 0 : al0Var.hashCode())) * 961;
        qn0 qn0Var = this.i;
        return (iHashCode4 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AreaDownloadFailedEvent(area_download_attempt_id=", this.a, ", area_download_id=", this.b, ", attempts=");
        sbW.append(this.c);
        sbW.append(", error=");
        sbW.append(this.d);
        sbW.append(", error_detail=");
        sbW.append(this.e);
        sbW.append(", failure_origin=");
        sbW.append(this.f);
        sbW.append(", is_retry=");
        sbW.append(this.g);
        sbW.append(", map_base_layer=");
        sbW.append(this.h);
        sbW.append(", network_subtype=null, network_type=");
        sbW.append(this.i);
        sbW.append(", requested_num_trails=null)");
        return sbW.toString();
    }
}
