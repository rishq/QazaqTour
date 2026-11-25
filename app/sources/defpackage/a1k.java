package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a1k implements sy0, xa0 {
    public final Long a;
    public final Double b;
    public final Double c;
    public final gl0 d;
    public final String e;
    public final ii0 f;
    public final Boolean g;
    public final al0 h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final ol0 m;
    public final String n;
    public final qn0 o;
    public final cx0 p;

    public a1k(Long l, Double d, Double d2, gl0 gl0Var, String str, ii0 ii0Var, Boolean bool, al0 al0Var, String str2, String str3, String str4, String str5, ol0 ol0Var, String str6, qn0 qn0Var, cx0 cx0Var, int i) {
        d2 = (i & 4) != 0 ? null : d2;
        str = (i & 16) != 0 ? null : str;
        String str7 = (i & 8192) != 0 ? null : str6;
        qn0 qn0Var2 = (i & 16384) != 0 ? null : qn0Var;
        cx0 cx0Var2 = (i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == 0 ? cx0Var : null;
        gl0Var.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = l;
        this.b = d;
        this.c = d2;
        this.d = gl0Var;
        this.e = str;
        this.f = ii0Var;
        this.g = bool;
        this.h = al0Var;
        this.i = str2;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.m = ol0Var;
        this.n = str7;
        this.o = qn0Var2;
        this.p = cx0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("attempts", new jz0(this.a.longValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("completed fraction", new wc0(d.doubleValue()));
        }
        Double d2 = this.c;
        if (d2 != null) {
            linkedHashMapW.put("duration", new wc0(d2.doubleValue()));
        }
        linkedHashMapW.put("error", new sz0(this.d.getAnalyticsValue()));
        String str = this.e;
        if (str != null) {
            u.C(str, "error detail", linkedHashMapW);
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
        linkedHashMapW.put("map download attempt id", new sz0(this.i));
        linkedHashMapW.put("map download id", new sz0(this.j));
        linkedHashMapW.put("map id", new sz0(this.k));
        linkedHashMapW.put("map layer id", new sz0(this.l));
        ol0 ol0Var = this.m;
        if (ol0Var != null) {
            linkedHashMapW.put("map type", new sz0(ol0Var.getAnalyticsValue()));
        }
        String str2 = this.n;
        if (str2 != null) {
            u.C(str2, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.o;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        cx0 cx0Var = this.p;
        if (cx0Var != null) {
            linkedHashMapW.put("trigger", new sz0(cx0Var.getAnalyticsValue()));
        }
        gb0Var.b("map layer download failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadFailed : ", sjk.e(new Pair("attempts", this.a), new Pair("completed_fraction", this.b), new Pair("duration", this.c), new Pair("error", this.d), new Pair("error_detail", this.e), new Pair("failure_origin", this.f), new Pair("is_retry", this.g), new Pair("map_base_layer", this.h), new Pair("map_download_attempt_id", this.i), new Pair("map_download_id", this.j), new Pair("map_id", this.k), new Pair("map_layer_id", this.l), new Pair("map_type", this.m), new Pair("network_subtype", this.n), new Pair("network_type", this.o), new Pair(mcp.ParkIdAttributeKey, null), new Pair("trigger", this.p)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1k)) {
            return false;
        }
        a1k a1kVar = (a1k) obj;
        return this.a.equals(a1kVar.a) && Intrinsics.f(this.b, a1kVar.b) && Intrinsics.f(this.c, a1kVar.c) && this.d == a1kVar.d && Intrinsics.f(this.e, a1kVar.e) && this.f == a1kVar.f && this.g.equals(a1kVar.g) && this.h == a1kVar.h && Intrinsics.f(this.i, a1kVar.i) && Intrinsics.f(this.j, a1kVar.j) && this.k.equals(a1kVar.k) && Intrinsics.f(this.l, a1kVar.l) && this.m == a1kVar.m && Intrinsics.f(this.n, a1kVar.n) && this.o == a1kVar.o && this.p == a1kVar.p;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31)) * 31;
        String str = this.e;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        ii0 ii0Var = this.f;
        int iC = cy3.c(this.g, (iHashCode4 + (ii0Var == null ? 0 : ii0Var.hashCode())) * 31, 31);
        al0 al0Var = this.h;
        int iA = fbu.a(fbu.a(fbu.a(fbu.a((iC + (al0Var == null ? 0 : al0Var.hashCode())) * 31, 31, this.i), 31, this.j), 31, this.k), 31, this.l);
        ol0 ol0Var = this.m;
        int iHashCode5 = (iA + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        String str2 = this.n;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        qn0 qn0Var = this.o;
        int iHashCode7 = (iHashCode6 + (qn0Var == null ? 0 : qn0Var.hashCode())) * 961;
        cx0 cx0Var = this.p;
        return iHashCode7 + (cx0Var != null ? cx0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerDownloadFailedEvent(attempts=");
        sb.append(this.a);
        sb.append(", completed_fraction=");
        sb.append(this.b);
        sb.append(", duration=");
        sb.append(this.c);
        sb.append(", error=");
        sb.append(this.d);
        sb.append(", error_detail=");
        sb.append(this.e);
        sb.append(", failure_origin=");
        sb.append(this.f);
        sb.append(", is_retry=");
        sb.append(this.g);
        sb.append(", map_base_layer=");
        sb.append(this.h);
        sb.append(", map_download_attempt_id=");
        rr4.B(sb, this.i, ", map_download_id=", this.j, ", map_id=");
        rr4.B(sb, this.k, ", map_layer_id=", this.l, ", map_type=");
        sb.append(this.m);
        sb.append(", network_subtype=");
        sb.append(this.n);
        sb.append(", network_type=");
        sb.append(this.o);
        sb.append(", park_id=null, trigger=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
