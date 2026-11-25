package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qlb implements sy0, xa0, bzw {
    public final uh0 a;
    public final Double b;
    public final List c;
    public final ai0 d;
    public final List e;
    public final Long f;
    public final wk0 g;
    public final al0 h;
    public final List i;
    public final Long j;
    public final long k;
    public final Double l;
    public final Double m;

    public qlb(uh0 uh0Var, Double d, List list, ai0 ai0Var, List list2, Long l, wk0 wk0Var, al0 al0Var, List list3, Long l2, long j, Double d2, Double d3) {
        ai0Var.getClass();
        this.a = uh0Var;
        this.b = d;
        this.c = list;
        this.d = ai0Var;
        this.e = list2;
        this.f = l;
        this.g = wk0Var;
        this.h = al0Var;
        this.i = list3;
        this.j = l2;
        this.k = j;
        this.l = d2;
        this.m = d3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action", new sz0(this.a.getAnalyticsValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("bearing", new wc0(d.doubleValue()));
        }
        List list = this.c;
        if (list != null) {
            linkedHashMapW.put("coordinates", new ez0(list));
        }
        linkedHashMapW.put("explore view type", new sz0(this.d.getAnalyticsValue()));
        List list2 = this.e;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "filters applied");
        }
        Long l = this.f;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        wk0 wk0Var = this.g;
        if (wk0Var != null) {
            linkedHashMapW.put("location type", new sz0(wk0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.h;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list4 = this.i;
        if (list4 != null) {
            List list5 = list4;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "map overlays");
        }
        linkedHashMapW.put("num pois", new jz0(this.j.longValue()));
        linkedHashMapW.put("num results returned", new jz0(this.k));
        Double d2 = this.l;
        if (d2 != null) {
            linkedHashMapW.put("pitch", new wc0(d2.doubleValue()));
        }
        Double d3 = this.m;
        if (d3 != null) {
            linkedHashMapW.put("zoom level", new wc0(d3.doubleValue()));
        }
        gb0Var.b("explore results returned", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreResultsReturned : ", sjk.e(new Pair("action", this.a), new Pair("bearing", this.b), new Pair("collection_applied_index", null), new Pair("collections_applied", null), new Pair("collections_available", null), new Pair("coordinates", this.c), new Pair("explore_view_type", this.d), new Pair("filters_applied", this.e), new Pair("location_id", this.f), new Pair("location_type", this.g), new Pair("map_base_layer", this.h), new Pair("map_overlays", this.i), new Pair("num_pois", this.j), new Pair("num_results_returned", Long.valueOf(this.k)), new Pair("pitch", this.l), new Pair("zoom_level", this.m)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action", new sz0(this.a.getAnalyticsValue()));
        Double d = this.b;
        if (d != null) {
            linkedHashMap.put("bearing", new wc0(d.doubleValue()));
        }
        List list = this.c;
        if (list != null) {
            linkedHashMap.put("coordinates", new ez0(list));
        }
        linkedHashMap.put("explore_view_type", new sz0(this.d.getAnalyticsValue()));
        List list2 = this.e;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "filters_applied");
        }
        Long l = this.f;
        if (l != null) {
            linkedHashMap.put("location_id", new jz0(l.longValue()));
        }
        wk0 wk0Var = this.g;
        if (wk0Var != null) {
            linkedHashMap.put("location_type", new sz0(wk0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.h;
        if (al0Var != null) {
            linkedHashMap.put("map_base_layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list4 = this.i;
        if (list4 != null) {
            List list5 = list4;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMap, "map_overlays");
        }
        linkedHashMap.put("num_pois", new jz0(this.j.longValue()));
        linkedHashMap.put("num_results_returned", new jz0(this.k));
        Double d2 = this.l;
        if (d2 != null) {
            linkedHashMap.put("pitch", new wc0(d2.doubleValue()));
        }
        Double d3 = this.m;
        if (d3 != null) {
            linkedHashMap.put("zoom_level", new wc0(d3.doubleValue()));
        }
        c6jVar.x("Explore_Results_Returned", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qlb)) {
            return false;
        }
        qlb qlbVar = (qlb) obj;
        return this.a == qlbVar.a && Intrinsics.f(this.b, qlbVar.b) && Intrinsics.f(this.c, qlbVar.c) && this.d == qlbVar.d && Intrinsics.f(this.e, qlbVar.e) && Intrinsics.f(this.f, qlbVar.f) && this.g == qlbVar.g && this.h == qlbVar.h && Intrinsics.f(this.i, qlbVar.i) && this.j.equals(qlbVar.j) && this.k == qlbVar.k && Intrinsics.f(this.l, qlbVar.l) && Intrinsics.f(this.m, qlbVar.m);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 923521;
        List list = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        List list2 = this.e;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.f;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        wk0 wk0Var = this.g;
        int iHashCode6 = (iHashCode5 + (wk0Var == null ? 0 : wk0Var.hashCode())) * 31;
        al0 al0Var = this.h;
        int iHashCode7 = (iHashCode6 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list3 = this.i;
        int iB = u.b(coi.e(this.j, (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31, 31), 31, this.k);
        Double d2 = this.l;
        int iHashCode8 = (iB + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.m;
        return iHashCode8 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreResultsReturnedEvent(action=" + this.a + ", bearing=" + this.b + ", collection_applied_index=null, collections_applied=null, collections_available=null, coordinates=" + this.c + ", explore_view_type=" + this.d + ", filters_applied=" + this.e + ", location_id=" + this.f + ", location_type=" + this.g + ", map_base_layer=" + this.h + ", map_overlays=" + this.i + ", num_pois=" + this.j + ", num_results_returned=" + this.k + ", pitch=" + this.l + ", zoom_level=" + this.m + ")";
    }
}
