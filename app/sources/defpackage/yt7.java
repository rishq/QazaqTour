package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yt7 implements sy0, xa0 {
    public final eg0 a;
    public final qg0 b;
    public final sg0 c;
    public final Boolean d;
    public final Boolean e;

    public yt7(eg0 eg0Var, qg0 qg0Var, sg0 sg0Var, Boolean bool, int i) {
        Boolean bool2 = Boolean.TRUE;
        qg0Var = (i & 2) != 0 ? null : qg0Var;
        sg0Var = (i & 8) != 0 ? null : sg0Var;
        bool = (i & 16) != 0 ? null : bool;
        bool2 = (i & 32) != 0 ? null : bool2;
        eg0Var.getClass();
        this.a = eg0Var;
        this.b = qg0Var;
        this.c = sg0Var;
        this.d = bool;
        this.e = bool2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("custom route action taken", new sz0(this.a.getAnalyticsValue()));
        qg0 qg0Var = this.b;
        if (qg0Var != null) {
            linkedHashMapW.put("custom route mode", new sz0(qg0Var.getAnalyticsValue()));
        }
        sg0 sg0Var = this.c;
        if (sg0Var != null) {
            linkedHashMapW.put("poi add location", new sz0(sg0Var.getAnalyticsValue()));
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMapW.put("smart route menu activity", new gc0(bool.booleanValue()));
        }
        Boolean bool2 = this.e;
        if (bool2 != null) {
            linkedHashMapW.put("split menu activity", new gc0(bool2.booleanValue()));
        }
        gb0Var.b("custom route updated", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteUpdated : ", sjk.e(new Pair("custom_route_action_taken", this.a), new Pair("custom_route_mode", this.b), new Pair("map_location", null), new Pair("poi_add_location", this.c), new Pair("smart_route_menu_activity", this.d), new Pair("split_menu_activity", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt7)) {
            return false;
        }
        yt7 yt7Var = (yt7) obj;
        return this.a == yt7Var.a && this.b == yt7Var.b && this.c == yt7Var.c && Intrinsics.f(this.d, yt7Var.d) && Intrinsics.f(this.e, yt7Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qg0 qg0Var = this.b;
        int iHashCode2 = (iHashCode + (qg0Var == null ? 0 : qg0Var.hashCode())) * 961;
        sg0 sg0Var = this.c;
        int iHashCode3 = (iHashCode2 + (sg0Var == null ? 0 : sg0Var.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "CustomRouteUpdatedEvent(custom_route_action_taken=" + this.a + ", custom_route_mode=" + this.b + ", map_location=null, poi_add_location=" + this.c + ", smart_route_menu_activity=" + this.d + ", split_menu_activity=" + this.e + ")";
    }
}
