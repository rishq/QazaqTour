package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t3c implements sy0, xa0 {
    public final Double a;
    public final List b;
    public final ai0 c;
    public final List d;
    public final Long e;
    public final wk0 f;
    public final al0 g;
    public final List h;
    public final String i;
    public final ai0 j;
    public final Long k;
    public final Long l;
    public final Double m;
    public final ai0 n;
    public final Double o;

    public t3c(Double d, List list, ai0 ai0Var, List list2, Long l, wk0 wk0Var, al0 al0Var, List list3, String str, ai0 ai0Var2, Long l2, Long l3, Double d2, ai0 ai0Var3, Double d3) {
        ai0Var.getClass();
        str.getClass();
        ai0Var2.getClass();
        ai0Var3.getClass();
        this.a = d;
        this.b = list;
        this.c = ai0Var;
        this.d = list2;
        this.e = l;
        this.f = wk0Var;
        this.g = al0Var;
        this.h = list3;
        this.i = str;
        this.j = ai0Var2;
        this.k = l2;
        this.l = l3;
        this.m = d2;
        this.n = ai0Var3;
        this.o = d3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("bearing", new wc0(d.doubleValue()));
        }
        List list = this.b;
        if (list != null) {
            linkedHashMapW.put("coordinates", new ez0(list));
        }
        linkedHashMapW.put("explore view type", new sz0(this.c.getAnalyticsValue()));
        List list2 = this.d;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "filters applied");
        }
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        wk0 wk0Var = this.f;
        if (wk0Var != null) {
            linkedHashMapW.put("location type", new sz0(wk0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.g;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list4 = this.h;
        if (list4 != null) {
            List list5 = list4;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "map overlays");
        }
        linkedHashMapW.put("method", new sz0(this.i));
        linkedHashMapW.put("new state", new sz0(this.j.getAnalyticsValue()));
        linkedHashMapW.put("num pois", new jz0(this.k.longValue()));
        linkedHashMapW.put("num results returned", new jz0(this.l.longValue()));
        Double d2 = this.m;
        if (d2 != null) {
            linkedHashMapW.put("pitch", new wc0(d2.doubleValue()));
        }
        linkedHashMapW.put("previous state", new sz0(this.n.getAnalyticsValue()));
        Double d3 = this.o;
        if (d3 != null) {
            linkedHashMapW.put("zoom level", new wc0(d3.doubleValue()));
        }
        gb0Var.b("explore view switched", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreViewSwitched : ", sjk.e(new Pair("bearing", this.a), new Pair("collections_applied", null), new Pair("collections_available", null), new Pair("coordinates", this.b), new Pair("explore_view_type", this.c), new Pair("filters_applied", this.d), new Pair("location_id", this.e), new Pair("location_type", this.f), new Pair("map_base_layer", this.g), new Pair("map_overlays", this.h), new Pair("method", this.i), new Pair("new_state", this.j), new Pair("num_pois", this.k), new Pair("num_results_returned", this.l), new Pair(mcp.ParkIdAttributeKey, null), new Pair("pitch", this.m), new Pair("previous_state", this.n), new Pair("zoom_level", this.o)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t3c)) {
            return false;
        }
        t3c t3cVar = (t3c) obj;
        return Intrinsics.f(this.a, t3cVar.a) && Intrinsics.f(this.b, t3cVar.b) && this.c == t3cVar.c && Intrinsics.f(this.d, t3cVar.d) && Intrinsics.f(this.e, t3cVar.e) && this.f == t3cVar.f && this.g == t3cVar.g && Intrinsics.f(this.h, t3cVar.h) && Intrinsics.f(this.i, t3cVar.i) && this.j == t3cVar.j && this.k.equals(t3cVar.k) && this.l.equals(t3cVar.l) && Intrinsics.f(this.m, t3cVar.m) && this.n == t3cVar.n && Intrinsics.f(this.o, t3cVar.o);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 29791;
        List list = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        List list2 = this.d;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.e;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        wk0 wk0Var = this.f;
        int iHashCode5 = (iHashCode4 + (wk0Var == null ? 0 : wk0Var.hashCode())) * 31;
        al0 al0Var = this.g;
        int iHashCode6 = (iHashCode5 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list3 = this.h;
        int iE = coi.e(this.l, coi.e(this.k, (this.j.hashCode() + fbu.a((iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31, 31, this.i)) * 31, 31), 961);
        Double d2 = this.m;
        int iHashCode7 = (this.n.hashCode() + ((iE + (d2 == null ? 0 : d2.hashCode())) * 31)) * 31;
        Double d3 = this.o;
        return iHashCode7 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreViewSwitchedEvent(bearing=");
        sb.append(this.a);
        sb.append(", collections_applied=null, collections_available=null, coordinates=");
        sb.append(this.b);
        sb.append(", explore_view_type=");
        sb.append(this.c);
        sb.append(", filters_applied=");
        sb.append(this.d);
        sb.append(", location_id=");
        sb.append(this.e);
        sb.append(", location_type=");
        sb.append(this.f);
        sb.append(", map_base_layer=");
        sb.append(this.g);
        sb.append(", map_overlays=");
        sb.append(this.h);
        sb.append(", method=");
        sb.append(this.i);
        sb.append(", new_state=");
        sb.append(this.j);
        sb.append(", num_pois=");
        coi.t(sb, this.k, ", num_results_returned=", this.l, ", park_id=null, pitch=");
        sb.append(this.m);
        sb.append(", previous_state=");
        sb.append(this.n);
        sb.append(", zoom_level=");
        sb.append(this.o);
        sb.append(")");
        return sb.toString();
    }
}
