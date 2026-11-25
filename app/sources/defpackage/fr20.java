package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fr20 implements sy0, xa0 {
    public final cy0 a;
    public final String b;
    public final gy0 c;
    public final Boolean d;
    public final Boolean e;
    public final ky0 f;
    public final my0 g;
    public final Long h;

    public fr20(cy0 cy0Var, String str, gy0 gy0Var, Boolean bool, Boolean bool2, ky0 ky0Var, my0 my0Var, Long l) {
        gy0Var.getClass();
        this.a = cy0Var;
        this.b = str;
        this.c = gy0Var;
        this.d = bool;
        this.e = bool2;
        this.f = ky0Var;
        this.g = my0Var;
        this.h = l;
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
        linkedHashMapW.put("has custom name", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("is global", new gc0(this.e.booleanValue()));
        linkedHashMapW.put("source kind", new sz0(this.f.getAnalyticsValue()));
        my0 my0Var = this.g;
        if (my0Var != null) {
            linkedHashMapW.put("source view", new sz0(my0Var.getAnalyticsValue()));
        }
        Long l = this.h;
        if (l != null) {
            linkedHashMapW.put("waypoint id", new jz0(l.longValue()));
        }
        gb0Var.b("waypoint created", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("WaypointCreated : ", sjk.e(new Pair("category", this.a), new Pair("content_privacy", this.b), new Pair("entry_point", this.c), new Pair("has_custom_name", this.d), new Pair("is_global", this.e), new Pair("source_kind", this.f), new Pair("source_view", this.g), new Pair("waypoint_id", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr20)) {
            return false;
        }
        fr20 fr20Var = (fr20) obj;
        return this.a == fr20Var.a && Intrinsics.f(this.b, fr20Var.b) && this.c == fr20Var.c && this.d.equals(fr20Var.d) && this.e.equals(fr20Var.e) && this.f == fr20Var.f && this.g == fr20Var.g && Intrinsics.f(this.h, fr20Var.h);
    }

    public final int hashCode() {
        cy0 cy0Var = this.a;
        int iHashCode = (cy0Var == null ? 0 : cy0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (this.f.hashCode() + cy3.c(this.e, cy3.c(this.d, (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31)) * 31;
        my0 my0Var = this.g;
        int iHashCode3 = (iHashCode2 + (my0Var == null ? 0 : my0Var.hashCode())) * 31;
        Long l = this.h;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "WaypointCreatedEvent(category=" + this.a + ", content_privacy=" + this.b + ", entry_point=" + this.c + ", has_custom_name=" + this.d + ", is_global=" + this.e + ", source_kind=" + this.f + ", source_view=" + this.g + ", waypoint_id=" + this.h + ")";
    }
}
