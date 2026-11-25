package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u500 implements sy0, xa0 {
    public final ux0 a;
    public final ux0 b;
    public final long c;

    public u500(ux0 ux0Var, ux0 ux0Var2, long j) {
        this.a = ux0Var;
        this.b = ux0Var2;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("display mode from", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("display mode to", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("trail details visitation display mode changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsVisitationDisplayModeChanged : ", sjk.e(new Pair("display_mode_from", this.a), new Pair("display_mode_to", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u500)) {
            return false;
        }
        u500 u500Var = (u500) obj;
        return this.a == u500Var.a && this.b == u500Var.b && this.c == u500Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrailDetailsVisitationDisplayModeChangedEvent(display_mode_from=");
        sb.append(this.a);
        sb.append(", display_mode_to=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
