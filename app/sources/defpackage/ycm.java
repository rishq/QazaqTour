package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ycm implements sy0, xa0 {
    public final Double a;
    public final um0 b;
    public final wm0 c;
    public final Boolean d;
    public final Long e;

    public ycm(Double d, um0 um0Var, wm0 wm0Var, Boolean bool, Long l) {
        um0Var.getClass();
        wm0Var.getClass();
        this.a = d;
        this.b = um0Var;
        this.c = wm0Var;
        this.d = bool;
        this.e = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("distance from trailhead", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("primary cta reason", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("primary cta text", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("route loaded", new gc0(this.d.booleanValue()));
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("navigator footer viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorFooterViewed : ", sjk.e(new Pair("distance_from_trailhead", this.a), new Pair("primary_cta_reason", this.b), new Pair("primary_cta_text", this.c), new Pair("route_loaded", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ycm)) {
            return false;
        }
        ycm ycmVar = (ycm) obj;
        return Intrinsics.f(this.a, ycmVar.a) && this.b == ycmVar.b && this.c == ycmVar.c && this.d.equals(ycmVar.d) && Intrinsics.f(this.e, ycmVar.e);
    }

    public final int hashCode() {
        Double d = this.a;
        int iC = cy3.c(this.d, (this.c.hashCode() + ((this.b.hashCode() + ((d == null ? 0 : d.hashCode()) * 31)) * 31)) * 31, 31);
        Long l = this.e;
        return iC + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorFooterViewedEvent(distance_from_trailhead=");
        sb.append(this.a);
        sb.append(", primary_cta_reason=");
        sb.append(this.b);
        sb.append(", primary_cta_text=");
        sb.append(this.c);
        sb.append(", route_loaded=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
