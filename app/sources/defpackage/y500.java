package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y500 implements sy0, xa0 {
    public final sx0 a;
    public final ux0 b;
    public final wx0 c;
    public final yx0 d;
    public final long e;

    public y500(sx0 sx0Var, ux0 ux0Var, wx0 wx0Var, yx0 yx0Var, long j) {
        sx0Var.getClass();
        wx0Var.getClass();
        yx0Var.getClass();
        this.a = sx0Var;
        this.b = ux0Var;
        this.c = wx0Var;
        this.d = yx0Var;
        this.e = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("default day selected", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("default display mode", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("default hour selected", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("default month selected", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.e));
        gb0Var.b("trail details visitation viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsVisitationViewed : ", sjk.e(new Pair("default_day_selected", this.a), new Pair("default_display_mode", this.b), new Pair("default_hour_selected", this.c), new Pair("default_month_selected", this.d), new Pair("trail_id", Long.valueOf(this.e))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y500)) {
            return false;
        }
        y500 y500Var = (y500) obj;
        return this.a == y500Var.a && this.b == y500Var.b && this.c == y500Var.c && this.d == y500Var.d && this.e == y500Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsVisitationViewedEvent(default_day_selected=");
        sb.append(this.a);
        sb.append(", default_display_mode=");
        sb.append(this.b);
        sb.append(", default_hour_selected=");
        sb.append(this.c);
        sb.append(", default_month_selected=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.e);
    }
}
