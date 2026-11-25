package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kx00 implements sy0, xa0 {
    public final Long a;
    public final List b;
    public final ae0 c;
    public final Long d;
    public final Long e;
    public final ArrayList f;

    public kx00(Long l, List list, ae0 ae0Var, Long l2, Long l3, ArrayList arrayList) {
        this.a = l;
        this.b = list;
        this.c = ae0Var;
        this.d = l2;
        this.e = l3;
        this.f = arrayList;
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
        ae0 ae0Var = this.c;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("location id", new jz0(l2.longValue()));
        }
        Long l3 = this.e;
        if (l3 != null) {
            linkedHashMapW.put("park id", new jz0(l3.longValue()));
        }
        ArrayList arrayList2 = this.f;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((ix0) it2.next()).getAnalyticsValue());
        }
        rr4.D(arrayList3, linkedHashMapW, "trail type selected");
        gb0Var.b("trip planner generate clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TripPlannerGenerateClicked : ", sjk.e(new Pair("comment_length", this.a), new Pair("date_field_selected", this.b), new Pair("entry_point", this.c), new Pair("location_id", this.d), new Pair(mcp.ParkIdAttributeKey, this.e), new Pair("trail_type_selected", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx00)) {
            return false;
        }
        kx00 kx00Var = (kx00) obj;
        return Intrinsics.f(this.a, kx00Var.a) && Intrinsics.f(this.b, kx00Var.b) && this.c == kx00Var.c && Intrinsics.f(this.d, kx00Var.d) && Intrinsics.f(this.e, kx00Var.e) && this.f.equals(kx00Var.f);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ae0 ae0Var = this.c;
        int iHashCode3 = (iHashCode2 + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        Long l2 = this.d;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.e;
        return this.f.hashCode() + ((iHashCode4 + (l3 != null ? l3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TripPlannerGenerateClickedEvent(comment_length=" + this.a + ", date_field_selected=" + this.b + ", entry_point=" + this.c + ", location_id=" + this.d + ", park_id=" + this.e + ", trail_type_selected=" + this.f + ")";
    }
}
