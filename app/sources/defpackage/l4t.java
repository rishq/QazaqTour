package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l4t implements sy0, xa0 {
    public final List a;
    public final ArrayList b;
    public final String c;
    public final Long d;
    public final yf0 e;
    public final Boolean f;
    public final Boolean g;
    public final Double h;
    public final Double i;
    public final Long j;
    public final long k;
    public final long l;
    public final Boolean m;
    public final Long n;

    public l4t(ArrayList arrayList, ArrayList arrayList2, String str, Long l, yf0 yf0Var, Boolean bool, Boolean bool2, Double d, Double d2, Long l2, long j, long j2, Boolean bool3, Long l3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = str;
        this.d = l;
        this.e = yf0Var;
        this.f = bool;
        this.g = bool2;
        this.h = d;
        this.i = d2;
        this.j = l2;
        this.k = j;
        this.l = j2;
        this.m = bool3;
        this.n = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        List list = this.a;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((gr0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "chips displayed");
        }
        ArrayList arrayList2 = this.b;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((gr0) it2.next()).getAnalyticsValue());
        }
        rr4.D(arrayList3, linkedHashMapW, "chips selected");
        String str = this.c;
        if (str != null) {
            u.C(str, "condition report id", linkedHashMapW);
        }
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("distance from user meters", new jz0(l.longValue()));
        }
        yf0 yf0Var = this.e;
        if (yf0Var != null) {
            linkedHashMapW.put("entry point", new sz0(yf0Var.getAnalyticsValue()));
        }
        Boolean bool = this.f;
        if (bool != null) {
            linkedHashMapW.put("is online", new gc0(bool.booleanValue()));
        }
        Boolean bool2 = this.g;
        if (bool2 != null) {
            linkedHashMapW.put("is recording", new gc0(bool2.booleanValue()));
        }
        Double d = this.h;
        if (d != null) {
            linkedHashMapW.put("lat", new wc0(d.doubleValue()));
        }
        Double d2 = this.i;
        if (d2 != null) {
            linkedHashMapW.put("lng", new wc0(d2.doubleValue()));
        }
        Long l2 = this.j;
        if (l2 != null) {
            linkedHashMapW.put("map id", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("num chips displayed", new jz0(this.k));
        linkedHashMapW.put("num chips tapped", new jz0(this.l));
        Boolean bool3 = this.m;
        if (bool3 != null) {
            linkedHashMapW.put("route loaded", new gc0(bool3.booleanValue()));
        }
        Long l3 = this.n;
        if (l3 != null) {
            linkedHashMapW.put("trail id", new jz0(l3.longValue()));
        }
        gb0Var.b("report conditions saved", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReportConditionsSaved : ", sjk.e(new Pair("chips_displayed", this.a), new Pair("chips_selected", this.b), new Pair("condition_report_id", this.c), new Pair("distance_from_user_meters", this.d), new Pair("entry_point", this.e), new Pair("is_online", this.f), new Pair("is_recording", this.g), new Pair("lat", this.h), new Pair("lng", this.i), new Pair("map_id", this.j), new Pair("num_chips_displayed", Long.valueOf(this.k)), new Pair("num_chips_tapped", Long.valueOf(this.l)), new Pair("route_loaded", this.m), new Pair("trail_id", this.n)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l4t)) {
            return false;
        }
        l4t l4tVar = (l4t) obj;
        return Intrinsics.f(this.a, l4tVar.a) && this.b.equals(l4tVar.b) && Intrinsics.f(this.c, l4tVar.c) && Intrinsics.f(this.d, l4tVar.d) && this.e == l4tVar.e && Intrinsics.f(this.f, l4tVar.f) && Intrinsics.f(this.g, l4tVar.g) && Intrinsics.f(this.h, l4tVar.h) && Intrinsics.f(this.i, l4tVar.i) && Intrinsics.f(this.j, l4tVar.j) && this.k == l4tVar.k && this.l == l4tVar.l && Intrinsics.f(this.m, l4tVar.m) && Intrinsics.f(this.n, l4tVar.n);
    }

    public final int hashCode() {
        List list = this.a;
        int iC = jwo.c(this.b, (list == null ? 0 : list.hashCode()) * 31, 31);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        yf0 yf0Var = this.e;
        int iHashCode3 = (iHashCode2 + (yf0Var == null ? 0 : yf0Var.hashCode())) * 31;
        Boolean bool = this.f;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Double d = this.h;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.i;
        int iHashCode7 = (iHashCode6 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Long l2 = this.j;
        int iB = u.b(u.b((iHashCode7 + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.k), 31, this.l);
        Boolean bool3 = this.m;
        int iHashCode8 = (iB + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l3 = this.n;
        return iHashCode8 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportConditionsSavedEvent(chips_displayed=");
        sb.append(this.a);
        sb.append(", chips_selected=");
        sb.append(this.b);
        sb.append(", condition_report_id=");
        sb.append(this.c);
        sb.append(", distance_from_user_meters=");
        sb.append(this.d);
        sb.append(", entry_point=");
        sb.append(this.e);
        sb.append(", is_online=");
        sb.append(this.f);
        sb.append(", is_recording=");
        sb.append(this.g);
        sb.append(", lat=");
        sb.append(this.h);
        sb.append(", lng=");
        sb.append(this.i);
        sb.append(", map_id=");
        sb.append(this.j);
        sb.append(", num_chips_displayed=");
        sb.append(this.k);
        u.B(this.l, ", num_chips_tapped=", ", route_loaded=", sb);
        sb.append(this.m);
        sb.append(", trail_id=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }
}
