package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h1k implements sy0, xa0, w2d {
    public final Long a;
    public final double b;
    public final Boolean c;
    public final al0 d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final ol0 i;
    public final String j;
    public final qn0 k;
    public final cx0 l;

    public h1k(Long l, double d, Boolean bool, al0 al0Var, String str, String str2, String str3, String str4, ol0 ol0Var, String str5, qn0 qn0Var, cx0 cx0Var) {
        d6e.y(str, str2, str4);
        this.a = l;
        this.b = d;
        this.c = bool;
        this.d = al0Var;
        this.e = str;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = ol0Var;
        this.j = str5;
        this.k = qn0Var;
        this.l = cx0Var;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("attempts", new jz0(this.a.longValue()));
        linkedHashMap.put("duration", new wc0(this.b));
        linkedHashMap.put("is_retry", new gc0(this.c.booleanValue()));
        al0 al0Var = this.d;
        if (al0Var != null) {
            linkedHashMap.put("map_base_layer", new sz0(al0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("map_download_attempt_id", new sz0(this.e));
        linkedHashMap.put("map_download_id", new sz0(this.f));
        linkedHashMap.put("map_id", new sz0(this.g));
        linkedHashMap.put("map_layer_id", new sz0(this.h));
        ol0 ol0Var = this.i;
        if (ol0Var != null) {
            linkedHashMap.put("map_type", new sz0(ol0Var.getAnalyticsValue()));
        }
        String str = this.j;
        if (str != null) {
            u.C(str, "network_subtype", linkedHashMap);
        }
        qn0 qn0Var = this.k;
        if (qn0Var != null) {
            linkedHashMap.put("network_type", new sz0(qn0Var.getAnalyticsValue()));
        }
        cx0 cx0Var = this.l;
        if (cx0Var != null) {
            linkedHashMap.put("trigger", new sz0(cx0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Map_Layer_Download_Succeeded", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("attempts", new jz0(this.a.longValue()));
        linkedHashMapW.put("duration", new wc0(this.b));
        linkedHashMapW.put("is retry", new gc0(this.c.booleanValue()));
        al0 al0Var = this.d;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map download attempt id", new sz0(this.e));
        linkedHashMapW.put("map download id", new sz0(this.f));
        linkedHashMapW.put("map id", new sz0(this.g));
        linkedHashMapW.put("map layer id", new sz0(this.h));
        ol0 ol0Var = this.i;
        if (ol0Var != null) {
            linkedHashMapW.put("map type", new sz0(ol0Var.getAnalyticsValue()));
        }
        String str = this.j;
        if (str != null) {
            u.C(str, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.k;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        cx0 cx0Var = this.l;
        if (cx0Var != null) {
            linkedHashMapW.put("trigger", new sz0(cx0Var.getAnalyticsValue()));
        }
        gb0Var.b("map layer download succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadSucceeded : ", sjk.e(new Pair("actual_download_size", null), new Pair("attempts", this.a), new Pair("duration", Double.valueOf(this.b)), new Pair("is_retry", this.c), new Pair("map_base_layer", this.d), new Pair("map_download_attempt_id", this.e), new Pair("map_download_id", this.f), new Pair("map_id", this.g), new Pair("map_layer_id", this.h), new Pair("map_type", this.i), new Pair("network_subtype", this.j), new Pair("network_type", this.k), new Pair(mcp.ParkIdAttributeKey, null), new Pair("trigger", this.l)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1k)) {
            return false;
        }
        h1k h1kVar = (h1k) obj;
        return this.a.equals(h1kVar.a) && Double.compare(this.b, h1kVar.b) == 0 && this.c.equals(h1kVar.c) && this.d == h1kVar.d && Intrinsics.f(this.e, h1kVar.e) && Intrinsics.f(this.f, h1kVar.f) && this.g.equals(h1kVar.g) && Intrinsics.f(this.h, h1kVar.h) && this.i == h1kVar.i && Intrinsics.f(this.j, h1kVar.j) && this.k == h1kVar.k && this.l == h1kVar.l;
    }

    public final int hashCode() {
        int iC = cy3.c(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31);
        al0 al0Var = this.d;
        int iA = fbu.a(fbu.a(fbu.a(fbu.a((iC + (al0Var == null ? 0 : al0Var.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        ol0 ol0Var = this.i;
        int iHashCode = (iA + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        String str = this.j;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qn0 qn0Var = this.k;
        int iHashCode3 = (iHashCode2 + (qn0Var == null ? 0 : qn0Var.hashCode())) * 961;
        cx0 cx0Var = this.l;
        return iHashCode3 + (cx0Var != null ? cx0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerDownloadSucceededEvent(actual_download_size=null, attempts=");
        sb.append(this.a);
        sb.append(", duration=");
        sb.append(this.b);
        sb.append(", is_retry=");
        sb.append(this.c);
        sb.append(", map_base_layer=");
        sb.append(this.d);
        rr4.B(sb, ", map_download_attempt_id=", this.e, ", map_download_id=", this.f);
        rr4.B(sb, ", map_id=", this.g, ", map_layer_id=", this.h);
        sb.append(", map_type=");
        sb.append(this.i);
        sb.append(", network_subtype=");
        sb.append(this.j);
        sb.append(", network_type=");
        sb.append(this.k);
        sb.append(", park_id=null, trigger=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
