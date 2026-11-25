package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gv20 implements sy0, xa0 {
    public final cy0 a;
    public final String b;
    public final gy0 c;
    public final Boolean d;
    public final ky0 e;
    public final my0 f;
    public final Long g;

    public gv20(cy0 cy0Var, String str, gy0 gy0Var, Boolean bool, ky0 ky0Var, my0 my0Var, Long l) {
        gy0Var.getClass();
        this.a = cy0Var;
        this.b = str;
        this.c = gy0Var;
        this.d = bool;
        this.e = ky0Var;
        this.f = my0Var;
        this.g = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cy0 cy0Var = this.a;
        if (cy0Var != null) {
            linkedHashMapW.put("category", new sz0(cy0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "content privacy", linkedHashMapW);
        }
        linkedHashMapW.put("entry point", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("is global", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("source kind", new sz0(this.e.getAnalyticsValue()));
        my0 my0Var = this.f;
        if (my0Var != null) {
            linkedHashMapW.put("source view", new sz0(my0Var.getAnalyticsValue()));
        }
        Long l = this.g;
        if (l != null) {
            linkedHashMapW.put("waypoint id", new jz0(l.longValue()));
        }
        gb0Var.b("waypoint viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("WaypointViewed : ", sjk.e(new Pair("category", this.a), new Pair("content_privacy", this.b), new Pair("entry_point", this.c), new Pair("is_global", this.d), new Pair("source_kind", this.e), new Pair("source_view", this.f), new Pair("waypoint_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv20)) {
            return false;
        }
        gv20 gv20Var = (gv20) obj;
        return this.a == gv20Var.a && Intrinsics.f(this.b, gv20Var.b) && this.c == gv20Var.c && this.d.equals(gv20Var.d) && this.e == gv20Var.e && this.f == gv20Var.f && Intrinsics.f(this.g, gv20Var.g);
    }

    public final int hashCode() {
        cy0 cy0Var = this.a;
        int iHashCode = (cy0Var == null ? 0 : cy0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (this.e.hashCode() + cy3.c(this.d, (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31)) * 31;
        my0 my0Var = this.f;
        int iHashCode3 = (iHashCode2 + (my0Var == null ? 0 : my0Var.hashCode())) * 31;
        Long l = this.g;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaypointViewedEvent(category=");
        sb.append(this.a);
        sb.append(", content_privacy=");
        sb.append(this.b);
        sb.append(", entry_point=");
        sb.append(this.c);
        sb.append(", is_global=");
        sb.append(this.d);
        sb.append(", source_kind=");
        sb.append(this.e);
        sb.append(", source_view=");
        sb.append(this.f);
        sb.append(", waypoint_id=");
        return h18.m(sb, this.g, ")");
    }
}
