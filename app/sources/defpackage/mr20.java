package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mr20 implements sy0, xa0 {
    public final cy0 a;
    public final ey0 b;
    public final gy0 c;
    public final ky0 d;
    public final Long e;

    public mr20(cy0 cy0Var, ey0 ey0Var, gy0 gy0Var, ky0 ky0Var, Long l) {
        ey0Var.getClass();
        gy0Var.getClass();
        this.a = cy0Var;
        this.b = ey0Var;
        this.c = gy0Var;
        this.d = ky0Var;
        this.e = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            linkedHashMapW.put("category", new sz0(cy0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("edit type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("entry point", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("source kind", new sz0(this.d.getAnalyticsValue()));
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("waypoint id", new jz0(l.longValue()));
        }
        gb0Var.b("waypoint edit started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("WaypointEditStarted : ", sjk.e(new Pair("category", this.a), new Pair("edit_type", this.b), new Pair("entry_point", this.c), new Pair("source_kind", this.d), new Pair("waypoint_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mr20)) {
            return false;
        }
        mr20 mr20Var = (mr20) obj;
        return this.a == mr20Var.a && this.b == mr20Var.b && this.c == mr20Var.c && this.d == mr20Var.d && Intrinsics.f(this.e, mr20Var.e);
    }

    public final int hashCode() {
        cy0 cy0Var = this.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((cy0Var == null ? 0 : cy0Var.hashCode()) * 31)) * 31)) * 31)) * 31;
        Long l = this.e;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaypointEditStartedEvent(category=");
        sb.append(this.a);
        sb.append(", edit_type=");
        sb.append(this.b);
        sb.append(", entry_point=");
        sb.append(this.c);
        sb.append(", source_kind=");
        sb.append(this.d);
        sb.append(", waypoint_id=");
        return h18.m(sb, this.e, ")");
    }
}
