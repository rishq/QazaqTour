package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class es7 implements sy0, xa0, bzw {
    public final gg0 a;
    public final Long b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Boolean f;
    public final Boolean g;
    public final Long h;
    public final Long i;
    public final Long j;
    public final Long k;

    public es7(gg0 gg0Var, Long l, Long l2, Long l3, Long l4, Boolean bool, Boolean bool2, Long l5, Long l6, Long l7, Long l8) {
        this.a = gg0Var;
        this.b = l;
        this.c = l2;
        this.d = l3;
        this.e = l4;
        this.f = bool;
        this.g = bool2;
        this.h = l5;
        this.i = l6;
        this.j = l7;
        this.k = l8;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        gg0 gg0Var = this.a;
        if (gg0Var != null) {
            linkedHashMapW.put("activity type", new sz0(gg0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("description length", new jz0(this.c.longValue()));
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("elevation gain", new jz0(l2.longValue()));
        }
        Long l3 = this.e;
        if (l3 != null) {
            linkedHashMapW.put("estimated time", new jz0(l3.longValue()));
        }
        linkedHashMapW.put("has custom name", new gc0(this.f.booleanValue()));
        linkedHashMapW.put("has description", new gc0(this.g.booleanValue()));
        Long l4 = this.h;
        if (l4 != null) {
            linkedHashMapW.put("length", new jz0(l4.longValue()));
        }
        linkedHashMapW.put("number of linked segments", new jz0(this.i.longValue()));
        linkedHashMapW.put("number of segments", new jz0(this.j.longValue()));
        linkedHashMapW.put("number of waypoints", new jz0(this.k.longValue()));
        gb0Var.b("custom route saved", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteSaved : ", sjk.e(new Pair("activity_type", this.a), new Pair("custom_route_id", this.b), new Pair("description_length", this.c), new Pair("elevation_gain", this.d), new Pair("estimated_time", this.e), new Pair("has_custom_name", this.f), new Pair("has_description", this.g), new Pair("length", this.h), new Pair("map_location", null), new Pair("number_of_linked_segments", this.i), new Pair("number_of_segments", this.j), new Pair("number_of_waypoints", this.k), new Pair("split_edited", null), new Pair("split_generated", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gg0 gg0Var = this.a;
        if (gg0Var != null) {
            linkedHashMap.put("activity_type", new sz0(gg0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMap.put("custom_route_id", new jz0(l.longValue()));
        }
        linkedHashMap.put("description_length", new jz0(this.c.longValue()));
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMap.put("elevation_gain", new jz0(l2.longValue()));
        }
        Long l3 = this.e;
        if (l3 != null) {
            linkedHashMap.put("estimated_time", new jz0(l3.longValue()));
        }
        linkedHashMap.put("has_custom_name", new gc0(this.f.booleanValue()));
        linkedHashMap.put("has_description", new gc0(this.g.booleanValue()));
        Long l4 = this.h;
        if (l4 != null) {
            linkedHashMap.put("length", new jz0(l4.longValue()));
        }
        linkedHashMap.put("number_of_linked_segments", new jz0(this.i.longValue()));
        linkedHashMap.put("number_of_segments", new jz0(this.j.longValue()));
        linkedHashMap.put("number_of_waypoints", new jz0(this.k.longValue()));
        c6jVar.x("Custom_Route_Saved", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es7)) {
            return false;
        }
        es7 es7Var = (es7) obj;
        return this.a == es7Var.a && Intrinsics.f(this.b, es7Var.b) && this.c.equals(es7Var.c) && Intrinsics.f(this.d, es7Var.d) && Intrinsics.f(this.e, es7Var.e) && this.f.equals(es7Var.f) && this.g.equals(es7Var.g) && Intrinsics.f(this.h, es7Var.h) && this.i.equals(es7Var.i) && this.j.equals(es7Var.j) && this.k.equals(es7Var.k);
    }

    public final int hashCode() {
        gg0 gg0Var = this.a;
        int iHashCode = (gg0Var == null ? 0 : gg0Var.hashCode()) * 31;
        Long l = this.b;
        int iE = coi.e(this.c, (iHashCode + (l == null ? 0 : l.hashCode())) * 31, 31);
        Long l2 = this.d;
        int iHashCode2 = (iE + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        int iC = cy3.c(this.g, cy3.c(this.f, (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31, 31), 31);
        Long l4 = this.h;
        return coi.e(this.k, coi.e(this.j, coi.e(this.i, (iC + (l4 != null ? l4.hashCode() : 0)) * 961, 31), 31), 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteSavedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", custom_route_id=");
        sb.append(this.b);
        sb.append(", description_length=");
        coi.t(sb, this.c, ", elevation_gain=", this.d, ", estimated_time=");
        sb.append(this.e);
        sb.append(", has_custom_name=");
        sb.append(this.f);
        sb.append(", has_description=");
        sb.append(this.g);
        sb.append(", length=");
        sb.append(this.h);
        sb.append(", map_location=null, number_of_linked_segments=");
        coi.t(sb, this.i, ", number_of_segments=", this.j, ", number_of_waypoints=");
        return h18.m(sb, this.k, ", split_edited=null, split_generated=null)");
    }
}
