package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sz00 implements sy0, xa0 {
    public final ae0 a;
    public final Long b;
    public final Long c;

    public sz00(ae0 ae0Var, Long l, Long l2) {
        this.a = ae0Var;
        this.b = l;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ae0 ae0Var = this.a;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("park id", new jz0(l2.longValue()));
        }
        gb0Var.b("trip planner trail types field tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TripPlannerTrailTypesFieldTapped : ", sjk.e(new Pair("entry_point", this.a), new Pair("location_id", this.b), new Pair(mcp.ParkIdAttributeKey, this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz00)) {
            return false;
        }
        sz00 sz00Var = (sz00) obj;
        return this.a == sz00Var.a && Intrinsics.f(this.b, sz00Var.b) && Intrinsics.f(this.c, sz00Var.c);
    }

    public final int hashCode() {
        ae0 ae0Var = this.a;
        int iHashCode = (ae0Var == null ? 0 : ae0Var.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripPlannerTrailTypesFieldTappedEvent(entry_point=");
        sb.append(this.a);
        sb.append(", location_id=");
        sb.append(this.b);
        sb.append(", park_id=");
        return h18.m(sb, this.c, ")");
    }
}
