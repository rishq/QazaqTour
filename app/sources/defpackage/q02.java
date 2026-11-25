package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q02 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final Long c;
    public final Long d;
    public final Boolean e;
    public final al0 f;
    public final qn0 g;

    public q02(String str, String str2, Long l, Long l2, Boolean bool, al0 al0Var, qn0 qn0Var) {
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = l2;
        this.e = bool;
        this.f = al0Var;
        this.g = qn0Var;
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
        linkedHashMapW.put("captured num trails", new jz0(this.d.longValue()));
        linkedHashMapW.put("is retry", new gc0(this.e.booleanValue()));
        al0 al0Var = this.f;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        qn0 qn0Var = this.g;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        gb0Var.b("area download succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadSucceeded : ", sjk.e(new Pair("area_download_attempt_id", this.a), new Pair("area_download_id", this.b), new Pair("attempts", this.c), new Pair("captured_num_trails", this.d), new Pair("is_retry", this.e), new Pair("map_base_layer", this.f), new Pair("network_subtype", null), new Pair("network_type", this.g), new Pair("requested_num_trails", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q02)) {
            return false;
        }
        q02 q02Var = (q02) obj;
        return Intrinsics.f(this.a, q02Var.a) && Intrinsics.f(this.b, q02Var.b) && this.c.equals(q02Var.c) && this.d.equals(q02Var.d) && this.e.equals(q02Var.e) && this.f == q02Var.f && this.g == q02Var.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = cy3.c(this.e, coi.e(this.d, coi.e(this.c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        al0 al0Var = this.f;
        int iHashCode2 = (iC + (al0Var == null ? 0 : al0Var.hashCode())) * 961;
        qn0 qn0Var = this.g;
        return (iHashCode2 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AreaDownloadSucceededEvent(area_download_attempt_id=", this.a, ", area_download_id=", this.b, ", attempts=");
        coi.t(sbW, this.c, ", captured_num_trails=", this.d, ", is_retry=");
        sbW.append(this.e);
        sbW.append(", map_base_layer=");
        sbW.append(this.f);
        sbW.append(", network_subtype=null, network_type=");
        sbW.append(this.g);
        sbW.append(", requested_num_trails=null)");
        return sbW.toString();
    }
}
