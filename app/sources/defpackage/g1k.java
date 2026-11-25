package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g1k implements sy0, xa0 {
    public final Long a;
    public final Boolean b;
    public final al0 c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final ol0 h;
    public final String i;
    public final qn0 j;
    public final cx0 k;
    public final cx0 l;

    public g1k(Long l, Boolean bool, al0 al0Var, String str, String str2, String str3, String str4, ol0 ol0Var, String str5, qn0 qn0Var, cx0 cx0Var, cx0 cx0Var2) {
        d6e.y(str, str2, str4);
        this.a = l;
        this.b = bool;
        this.c = al0Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = ol0Var;
        this.i = str5;
        this.j = qn0Var;
        this.k = cx0Var;
        this.l = cx0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("attempts", new jz0(this.a.longValue()));
        linkedHashMapW.put("is retry", new gc0(this.b.booleanValue()));
        al0 al0Var = this.c;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map download attempt id", new sz0(this.d));
        linkedHashMapW.put("map download id", new sz0(this.e));
        linkedHashMapW.put("map id", new sz0(this.f));
        linkedHashMapW.put("map layer id", new sz0(this.g));
        ol0 ol0Var = this.h;
        if (ol0Var != null) {
            linkedHashMapW.put("map type", new sz0(ol0Var.getAnalyticsValue()));
        }
        String str = this.i;
        if (str != null) {
            u.C(str, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.j;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        cx0 cx0Var = this.k;
        if (cx0Var != null) {
            linkedHashMapW.put("smart trigger action", new sz0(cx0Var.getAnalyticsValue()));
        }
        cx0 cx0Var2 = this.l;
        if (cx0Var2 != null) {
            linkedHashMapW.put("trigger", new sz0(cx0Var2.getAnalyticsValue()));
        }
        gb0Var.b("map layer download started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadStarted : ", sjk.e(new Pair("attempts", this.a), new Pair("estimated_download_size", null), new Pair("is_retry", this.b), new Pair("map_base_layer", this.c), new Pair("map_download_attempt_id", this.d), new Pair("map_download_id", this.e), new Pair("map_id", this.f), new Pair("map_layer_id", this.g), new Pair("map_type", this.h), new Pair("network_subtype", this.i), new Pair("network_type", this.j), new Pair("num_trails", null), new Pair(mcp.ParkIdAttributeKey, null), new Pair("scenario", null), new Pair("smart_trigger_action", this.k), new Pair("trigger", this.l)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1k)) {
            return false;
        }
        g1k g1kVar = (g1k) obj;
        return this.a.equals(g1kVar.a) && this.b.equals(g1kVar.b) && this.c == g1kVar.c && Intrinsics.f(this.d, g1kVar.d) && Intrinsics.f(this.e, g1kVar.e) && this.f.equals(g1kVar.f) && Intrinsics.f(this.g, g1kVar.g) && this.h == g1kVar.h && Intrinsics.f(this.i, g1kVar.i) && this.j == g1kVar.j && this.k == g1kVar.k && this.l == g1kVar.l;
    }

    public final int hashCode() {
        int iC = cy3.c(this.b, this.a.hashCode() * 961, 31);
        al0 al0Var = this.c;
        int iA = fbu.a(fbu.a(fbu.a(fbu.a((iC + (al0Var == null ? 0 : al0Var.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
        ol0 ol0Var = this.h;
        int iHashCode = (iA + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        String str = this.i;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qn0 qn0Var = this.j;
        int iHashCode3 = (iHashCode2 + (qn0Var == null ? 0 : qn0Var.hashCode())) * 923521;
        cx0 cx0Var = this.k;
        int iHashCode4 = (iHashCode3 + (cx0Var == null ? 0 : cx0Var.hashCode())) * 31;
        cx0 cx0Var2 = this.l;
        return iHashCode4 + (cx0Var2 != null ? cx0Var2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerDownloadStartedEvent(attempts=");
        sb.append(this.a);
        sb.append(", estimated_download_size=null, is_retry=");
        sb.append(this.b);
        sb.append(", map_base_layer=");
        sb.append(this.c);
        sb.append(", map_download_attempt_id=");
        sb.append(this.d);
        sb.append(", map_download_id=");
        rr4.B(sb, this.e, ", map_id=", this.f, ", map_layer_id=");
        sb.append(this.g);
        sb.append(", map_type=");
        sb.append(this.h);
        sb.append(", network_subtype=");
        sb.append(this.i);
        sb.append(", network_type=");
        sb.append(this.j);
        sb.append(", num_trails=null, park_id=null, scenario=null, smart_trigger_action=");
        sb.append(this.k);
        sb.append(", trigger=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
