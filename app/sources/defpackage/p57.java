package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p57 implements sy0, xa0 {
    public final Long a;
    public final ci0 b;
    public final Boolean c;
    public final Long d;

    public p57(Long l, ci0 ci0Var, Boolean bool, Long l2, int i) {
        l = (i & 1) != 0 ? null : l;
        bool = (i & 8) != 0 ? null : bool;
        l2 = (i & 32) != 0 ? null : l2;
        ci0Var.getClass();
        this.a = l;
        this.b = ci0Var;
        this.c = bool;
        this.d = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("location", new sz0(this.b.getAnalyticsValue()));
        Boolean bool = this.c;
        if (bool != null) {
            linkedHashMapW.put("route loaded", new gc0(bool.booleanValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("custom route button clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteButtonClicked : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("location", this.b), new Pair("multi_day_route_type", null), new Pair("route_loaded", this.c), new Pair("segment_count", null), new Pair("trail_id", this.d), new Pair("trail_page_type", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p57)) {
            return false;
        }
        p57 p57Var = (p57) obj;
        return Intrinsics.f(this.a, p57Var.a) && this.b == p57Var.b && Intrinsics.f(this.c, p57Var.c) && Intrinsics.f(this.d, p57Var.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 961;
        Boolean bool = this.c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 961;
        Long l2 = this.d;
        return (iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "CustomRouteButtonClickedEvent(custom_route_id=" + this.a + ", location=" + this.b + ", multi_day_route_type=null, route_loaded=" + this.c + ", segment_count=null, trail_id=" + this.d + ", trail_page_type=null)";
    }
}
