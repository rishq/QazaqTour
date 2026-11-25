package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dy00 implements sy0, xa0 {
    public final Long a;
    public final ae0 b;
    public final Boolean c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final ArrayList h;
    public final String i;

    public dy00(Long l, ae0 ae0Var, Boolean bool, Long l2, Long l3, Long l4, Long l5, ArrayList arrayList, String str) {
        this.a = l;
        this.b = ae0Var;
        this.c = bool;
        this.d = l2;
        this.e = l3;
        this.f = l4;
        this.g = l5;
        this.h = arrayList;
        this.i = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("day count", new jz0(this.a.longValue()));
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        Boolean bool = this.c;
        if (bool != null) {
            linkedHashMapW.put("is owner", new gc0(bool.booleanValue()));
        }
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("owner user id", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("park id", new jz0(l3.longValue()));
        }
        linkedHashMapW.put("trail count", new jz0(this.g.longValue()));
        rr4.D(this.h, linkedHashMapW, "trail ids");
        String str = this.i;
        if (str != null) {
            u.C(str, "trip plan id", linkedHashMapW);
        }
        gb0Var.b("trip planner results viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TripPlannerResultsViewed : ", sjk.e(new Pair("day_count", this.a), new Pair("entry_point", this.b), new Pair("is_owner", this.c), new Pair("location_id", this.d), new Pair("owner_user_id", this.e), new Pair(mcp.ParkIdAttributeKey, this.f), new Pair("trail_count", this.g), new Pair("trail_ids", this.h), new Pair("trip_plan_id", this.i)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy00)) {
            return false;
        }
        dy00 dy00Var = (dy00) obj;
        return this.a.equals(dy00Var.a) && this.b == dy00Var.b && Intrinsics.f(this.c, dy00Var.c) && Intrinsics.f(this.d, dy00Var.d) && Intrinsics.f(this.e, dy00Var.e) && Intrinsics.f(this.f, dy00Var.f) && this.g.equals(dy00Var.g) && this.h.equals(dy00Var.h) && Intrinsics.f(this.i, dy00Var.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ae0 ae0Var = this.b;
        int iHashCode2 = (iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f;
        int iC = jwo.c(this.h, coi.e(this.g, (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31, 31), 31);
        String str = this.i;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripPlannerResultsViewedEvent(day_count=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", is_owner=");
        sb.append(this.c);
        sb.append(", location_id=");
        sb.append(this.d);
        sb.append(", owner_user_id=");
        coi.t(sb, this.e, ", park_id=", this.f, ", trail_count=");
        sb.append(this.g);
        sb.append(", trail_ids=");
        sb.append(this.h);
        sb.append(", trip_plan_id=");
        return u.p(sb, this.i, ")");
    }
}
