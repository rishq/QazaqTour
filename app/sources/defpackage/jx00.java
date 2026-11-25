package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jx00 implements sy0, xa0 {
    public final Long a;
    public final ae0 b;
    public final String c;
    public final boolean d;
    public final Long e;
    public final Long f;
    public final String g;

    public jx00(Long l, ae0 ae0Var, String str, boolean z, Long l2, Long l3, String str2) {
        this.a = l;
        this.b = ae0Var;
        this.c = str;
        this.d = z;
        this.e = l2;
        this.f = l3;
        this.g = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("day count", new jz0(l.longValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("feedback", new sz0(this.c));
        linkedHashMapW.put("helpful rating", new gc0(this.d));
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("location id", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("park id", new jz0(l3.longValue()));
        }
        String str = this.g;
        if (str != null) {
            u.C(str, "trip plan id", linkedHashMapW);
        }
        gb0Var.b("trip planner feedback submitted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TripPlannerFeedbackSubmitted : ", sjk.e(new Pair("day_count", this.a), new Pair("entry_point", this.b), new Pair("feedback", this.c), new Pair("helpful_rating", Boolean.valueOf(this.d)), new Pair("location_id", this.e), new Pair(mcp.ParkIdAttributeKey, this.f), new Pair("trip_plan_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx00)) {
            return false;
        }
        jx00 jx00Var = (jx00) obj;
        return Intrinsics.f(this.a, jx00Var.a) && this.b == jx00Var.b && this.c.equals(jx00Var.c) && this.d == jx00Var.d && Intrinsics.f(this.e, jx00Var.e) && Intrinsics.f(this.f, jx00Var.f) && Intrinsics.f(this.g, jx00Var.g);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ae0 ae0Var = this.b;
        int iB = jg3.b(fbu.a((iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31, 31, this.c), 31, this.d);
        Long l2 = this.e;
        int iHashCode2 = (iB + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.g;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripPlannerFeedbackSubmittedEvent(day_count=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", feedback=");
        hza.j(this.c, ", helpful_rating=", ", location_id=", sb, this.d);
        coi.t(sb, this.e, ", park_id=", this.f, ", trip_plan_id=");
        return u.p(sb, this.g, ")");
    }
}
