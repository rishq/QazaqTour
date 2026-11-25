package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rkb implements sy0, xa0 {
    public final ArrayList a;
    public final al0 b;
    public final List c;
    public final Long d;
    public final Long e;
    public final Long f;

    public rkb(ArrayList arrayList, al0 al0Var, List list, Long l, Long l2, Long l3) {
        this.a = arrayList;
        this.b = al0Var;
        this.c = list;
        this.d = l;
        this.e = l2;
        this.f = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ArrayList arrayList = this.a;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "filters applied");
        }
        al0 al0Var = this.b;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list = this.c;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList3, linkedHashMapW, "map overlay");
        }
        linkedHashMapW.put("num results returned", new jz0(this.d.longValue()));
        linkedHashMapW.put("poi id", new jz0(this.e.longValue()));
        linkedHashMapW.put("zoom level", new jz0(this.f.longValue()));
        gb0Var.b("explore poi view viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExplorePOIViewViewed : ", sjk.e(new Pair("collections_applied", null), new Pair("collections_available", null), new Pair("filters_applied", this.a), new Pair("lat", null), new Pair("lng", null), new Pair("map_base_layer", this.b), new Pair("map_overlay", this.c), new Pair("num_results_returned", this.d), new Pair("poi_id", this.e), new Pair("zoom_level", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rkb)) {
            return false;
        }
        rkb rkbVar = (rkb) obj;
        return Intrinsics.f(this.a, rkbVar.a) && this.b == rkbVar.b && Intrinsics.f(this.c, rkbVar.c) && this.d.equals(rkbVar.d) && this.e.equals(rkbVar.e) && this.f.equals(rkbVar.f);
    }

    public final int hashCode() {
        ArrayList arrayList = this.a;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 29791;
        al0 al0Var = this.b;
        int iHashCode2 = (iHashCode + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list = this.c;
        return this.f.hashCode() + coi.e(this.e, coi.e(this.d, (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        return "ExplorePOIViewViewedEvent(collections_applied=null, collections_available=null, filters_applied=" + this.a + ", lat=null, lng=null, map_base_layer=" + this.b + ", map_overlay=" + this.c + ", num_results_returned=" + this.d + ", poi_id=" + this.e + ", zoom_level=" + this.f + ")";
    }
}
