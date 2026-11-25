package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9k implements sy0, xa0 {
    public final Boolean a;
    public final Boolean b;
    public final double c;
    public final double d;
    public final kl0 e;
    public final av0 f;
    public final el0 g;
    public final String h;

    public j9k(Boolean bool, Boolean bool2, double d, double d2, kl0 kl0Var, av0 av0Var, el0 el0Var, String str) {
        this.a = bool;
        this.b = bool2;
        this.c = d;
        this.d = d2;
        this.e = kl0Var;
        this.f = av0Var;
        this.g = el0Var;
        this.h = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is online", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("is recording", new gc0(this.b.booleanValue()));
        linkedHashMapW.put("lat", new wc0(this.c));
        linkedHashMapW.put("lng", new wc0(this.d));
        kl0 kl0Var = this.e;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        av0 av0Var = this.f;
        if (av0Var != null) {
            linkedHashMapW.put("point type", new sz0(av0Var.getAnalyticsValue()));
        }
        el0 el0Var = this.g;
        if (el0Var != null) {
            linkedHashMapW.put("source", new sz0(el0Var.getAnalyticsValue()));
        }
        String str = this.h;
        if (str != null) {
            u.C(str, "source id", linkedHashMapW);
        }
        gb0Var.b("map point tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapPointTapped : ", sjk.e(new Pair("custom_route_id", null), new Pair("is_qazaqtour_feature", null), new Pair("is_online", this.a), new Pair("is_recording", this.b), new Pair("lat", Double.valueOf(this.c)), new Pair("lng", Double.valueOf(this.d)), new Pair("map_base_layer", null), new Pair("map_id", null), new Pair("map_location", this.e), new Pair("map_style_id", null), new Pair("point_type", this.f), new Pair("source", this.g), new Pair("source_id", this.h), new Pair("tapped_layer_id", null), new Pair("tapped_source_id", null), new Pair("trail_id", null), new Pair("zoom_level", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9k)) {
            return false;
        }
        j9k j9kVar = (j9k) obj;
        return this.a.equals(j9kVar.a) && this.b.equals(j9kVar.b) && Double.compare(this.c, j9kVar.c) == 0 && Double.compare(this.d, j9kVar.d) == 0 && this.e == j9kVar.e && this.f == j9kVar.f && this.g == j9kVar.g && Intrinsics.f(this.h, j9kVar.h);
    }

    public final int hashCode() {
        int iA = jg3.a(this.d, jg3.a(this.c, cy3.c(this.b, this.a.hashCode() * 31, 31), 31), 29791);
        kl0 kl0Var = this.e;
        int iHashCode = (iA + (kl0Var == null ? 0 : kl0Var.hashCode())) * 961;
        av0 av0Var = this.f;
        int iHashCode2 = (iHashCode + (av0Var == null ? 0 : av0Var.hashCode())) * 31;
        el0 el0Var = this.g;
        int iHashCode3 = (iHashCode2 + (el0Var == null ? 0 : el0Var.hashCode())) * 31;
        String str = this.h;
        return (iHashCode3 + (str != null ? str.hashCode() : 0)) * 923521;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapPointTappedEvent(custom_route_id=null, is_qazaqtour_feature=null, is_online=");
        sb.append(this.a);
        sb.append(", is_recording=");
        sb.append(this.b);
        sb.append(", lat=");
        sb.append(this.c);
        jg3.o(sb, ", lng=", this.d, ", map_base_layer=null, map_id=null, map_location=");
        sb.append(this.e);
        sb.append(", map_style_id=null, point_type=");
        sb.append(this.f);
        sb.append(", source=");
        sb.append(this.g);
        sb.append(", source_id=");
        sb.append(this.h);
        sb.append(", tapped_layer_id=null, tapped_source_id=null, trail_id=null, zoom_level=null)");
        return sb.toString();
    }
}
