package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i57 implements sy0, xa0 {
    public final cg0 a;
    public final Long b;
    public final Boolean c;

    public i57(cg0 cg0Var, Long l, Boolean bool) {
        this.a = cg0Var;
        this.b = l;
        this.c = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cg0 cg0Var = this.a;
        if (cg0Var != null) {
            linkedHashMapW.put("action", new sz0(cg0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("owned by user", new gc0(this.c.booleanValue()));
        gb0Var.b("custom route action clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteActionClicked : ", sjk.e(new Pair("action", this.a), new Pair("custom_route_id", this.b), new Pair("owned_by_user", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i57)) {
            return false;
        }
        i57 i57Var = (i57) obj;
        return this.a == i57Var.a && Intrinsics.f(this.b, i57Var.b) && this.c.equals(i57Var.c);
    }

    public final int hashCode() {
        cg0 cg0Var = this.a;
        int iHashCode = (cg0Var == null ? 0 : cg0Var.hashCode()) * 31;
        Long l = this.b;
        return this.c.hashCode() + ((iHashCode + (l != null ? l.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CustomRouteActionClickedEvent(action=" + this.a + ", custom_route_id=" + this.b + ", owned_by_user=" + this.c + ")";
    }
}
