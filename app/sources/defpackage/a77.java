package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a77 implements sy0, xa0 {
    public final ig0 a;
    public final long b;
    public final boolean c;
    public final ug0 d;
    public final Long e;

    public a77(ig0 ig0Var, long j, boolean z, ug0 ug0Var, Long l) {
        ig0Var.getClass();
        this.a = ig0Var;
        this.b = j;
        this.c = z;
        this.d = ug0Var;
        this.e = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("custom route id", new jz0(this.b));
        linkedHashMapW.put("owned by user", new gc0(this.c));
        ug0 ug0Var = this.d;
        if (ug0Var != null) {
            linkedHashMapW.put("privacy level changed", new sz0(ug0Var.getAnalyticsValue()));
        }
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("waypoint id", new jz0(l.longValue()));
        }
        gb0Var.b("custom route details action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteDetailsActionTaken : ", sjk.e(new Pair("action", this.a), new Pair("custom_route_id", Long.valueOf(this.b)), new Pair("owned_by_user", Boolean.valueOf(this.c)), new Pair("poi_id", null), new Pair("privacy_level_changed", this.d), new Pair("waypoint_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a77)) {
            return false;
        }
        a77 a77Var = (a77) obj;
        return this.a == a77Var.a && this.b == a77Var.b && this.c == a77Var.c && this.d == a77Var.d && Intrinsics.f(this.e, a77Var.e);
    }

    public final int hashCode() {
        int iB = jg3.b(u.b(this.a.hashCode() * 31, 31, this.b), 961, this.c);
        ug0 ug0Var = this.d;
        int iHashCode = (iB + (ug0Var == null ? 0 : ug0Var.hashCode())) * 31;
        Long l = this.e;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "CustomRouteDetailsActionTakenEvent(action=" + this.a + ", custom_route_id=" + this.b + ", owned_by_user=" + this.c + ", poi_id=null, privacy_level_changed=" + this.d + ", waypoint_id=" + this.e + ")";
    }
}
