package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p02 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final Long c;
    public final Boolean d;
    public final al0 e;
    public final qn0 f;

    public p02(String str, String str2, Long l, Boolean bool, al0 al0Var, qn0 qn0Var) {
        this.a = str;
        this.b = str2;
        this.c = l;
        this.d = bool;
        this.e = al0Var;
        this.f = qn0Var;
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
        linkedHashMapW.put("is retry", new gc0(this.d.booleanValue()));
        al0 al0Var = this.e;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        qn0 qn0Var = this.f;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        gb0Var.b("area download started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadStarted : ", sjk.e(new Pair("area_download_attempt_id", this.a), new Pair("area_download_id", this.b), new Pair("attempts", this.c), new Pair("is_retry", this.d), new Pair("map_base_layer", this.e), new Pair("network_subtype", null), new Pair("network_type", this.f), new Pair("requested_num_trails", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p02)) {
            return false;
        }
        p02 p02Var = (p02) obj;
        return Intrinsics.f(this.a, p02Var.a) && Intrinsics.f(this.b, p02Var.b) && this.c.equals(p02Var.c) && this.d.equals(p02Var.d) && this.e == p02Var.e && this.f == p02Var.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iC = cy3.c(this.d, coi.e(this.c, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        al0 al0Var = this.e;
        int iHashCode2 = (iC + (al0Var == null ? 0 : al0Var.hashCode())) * 961;
        qn0 qn0Var = this.f;
        return (iHashCode2 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("AreaDownloadStartedEvent(area_download_attempt_id=", this.a, ", area_download_id=", this.b, ", attempts=");
        sbW.append(this.c);
        sbW.append(", is_retry=");
        sbW.append(this.d);
        sbW.append(", map_base_layer=");
        sbW.append(this.e);
        sbW.append(", network_subtype=null, network_type=");
        sbW.append(this.f);
        sbW.append(", requested_num_trails=null)");
        return sbW.toString();
    }
}
