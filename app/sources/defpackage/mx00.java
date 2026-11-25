package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mx00 implements sy0, xa0 {
    public final Long a;
    public final List b;
    public final Long c;
    public final ae0 d;
    public final Long e;
    public final Long f;
    public final Long g;
    public final Long h;
    public final ArrayList i;
    public final String j;

    public mx00(Long l, List list, Long l2, ae0 ae0Var, Long l3, Long l4, Long l5, Long l6, ArrayList arrayList, String str) {
        this.a = l;
        this.b = list;
        this.c = l2;
        this.d = ae0Var;
        this.e = l3;
        this.f = l4;
        this.g = l5;
        this.h = l6;
        this.i = arrayList;
        this.j = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("comment length", new jz0(l.longValue()));
        }
        List list = this.b;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ex0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "date field selected");
        }
        linkedHashMapW.put("day count", new jz0(this.c.longValue()));
        ae0 ae0Var = this.d;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("generation load time ms", new jz0(l2.longValue()));
        }
        Long l3 = this.f;
        if (l3 != null) {
            linkedHashMapW.put("location id", new jz0(l3.longValue()));
        }
        Long l4 = this.g;
        if (l4 != null) {
            linkedHashMapW.put("park id", new jz0(l4.longValue()));
        }
        linkedHashMapW.put("trail count", new jz0(this.h.longValue()));
        ArrayList arrayList2 = this.i;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ix0) it2.next()).getAnalyticsValue());
        }
        rr4.D(arrayList3, linkedHashMapW, "trail type selected");
        String str = this.j;
        if (str != null) {
            u.C(str, "trip plan id", linkedHashMapW);
        }
        gb0Var.b("trip planner generate succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TripPlannerGenerateSucceeded : ", sjk.e(new Pair("comment_length", this.a), new Pair("date_field_selected", this.b), new Pair("day_count", this.c), new Pair("entry_point", this.d), new Pair("generation_load_time_ms", this.e), new Pair("location_id", this.f), new Pair(mcp.ParkIdAttributeKey, this.g), new Pair("trail_count", this.h), new Pair("trail_type_selected", this.i), new Pair("trip_plan_id", this.j)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mx00)) {
            return false;
        }
        mx00 mx00Var = (mx00) obj;
        return Intrinsics.f(this.a, mx00Var.a) && Intrinsics.f(this.b, mx00Var.b) && this.c.equals(mx00Var.c) && this.d == mx00Var.d && Intrinsics.f(this.e, mx00Var.e) && Intrinsics.f(this.f, mx00Var.f) && Intrinsics.f(this.g, mx00Var.g) && this.h.equals(mx00Var.h) && this.i.equals(mx00Var.i) && Intrinsics.f(this.j, mx00Var.j);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List list = this.b;
        int iE = coi.e(this.c, (iHashCode + (list == null ? 0 : list.hashCode())) * 31, 31);
        ae0 ae0Var = this.d;
        int iHashCode2 = (iE + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.g;
        int iC = jwo.c(this.i, coi.e(this.h, (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31, 31), 31);
        String str = this.j;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripPlannerGenerateSucceededEvent(comment_length=");
        sb.append(this.a);
        sb.append(", date_field_selected=");
        sb.append(this.b);
        sb.append(", day_count=");
        sb.append(this.c);
        sb.append(", entry_point=");
        sb.append(this.d);
        sb.append(", generation_load_time_ms=");
        coi.t(sb, this.e, ", location_id=", this.f, ", park_id=");
        coi.t(sb, this.g, ", trail_count=", this.h, ", trail_type_selected=");
        sb.append(this.i);
        sb.append(", trip_plan_id=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }
}
