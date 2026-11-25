package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q8b implements sy0, xa0 {
    public final Double a;
    public final yd0 b;
    public final long c;
    public final long d;
    public final ce0 e;
    public final List f;
    public final List g;
    public final ai0 h;
    public final List i;
    public final Boolean j;
    public final Boolean k;
    public final Long l;
    public final wk0 m;
    public final al0 n;
    public final List o;
    public final long p;
    public final Double q;
    public final Double r;

    public q8b(Double d, yd0 yd0Var, long j, long j2, ce0 ce0Var, y9a y9aVar, List list, ai0 ai0Var, List list2, Boolean bool, Boolean bool2, Long l, wk0 wk0Var, al0 al0Var, List list3, long j3, Double d2, Double d3) {
        yd0Var.getClass();
        ce0Var.getClass();
        y9aVar.getClass();
        ai0Var.getClass();
        this.a = d;
        this.b = yd0Var;
        this.c = j;
        this.d = j2;
        this.e = ce0Var;
        this.f = y9aVar;
        this.g = list;
        this.h = ai0Var;
        this.i = list2;
        this.j = bool;
        this.k = bool2;
        this.l = l;
        this.m = wk0Var;
        this.n = al0Var;
        this.o = list3;
        this.p = j3;
        this.q = d2;
        this.r = d3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("bearing", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("card action", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("card id", new jz0(this.c));
        linkedHashMapW.put("card index", new jz0(this.d));
        linkedHashMapW.put("card type", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("collections available", new ez0(this.f));
        List list = this.g;
        if (list != null) {
            linkedHashMapW.put("coordinates", new ez0(list));
        }
        linkedHashMapW.put("explore view type", new sz0(this.h.getAnalyticsValue()));
        List list2 = this.i;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "filters applied");
        }
        linkedHashMapW.put("is recently viewed", new gc0(this.j.booleanValue()));
        linkedHashMapW.put("is recommended trail", new gc0(this.k.booleanValue()));
        Long l = this.l;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        wk0 wk0Var = this.m;
        if (wk0Var != null) {
            linkedHashMapW.put("location type", new sz0(wk0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.n;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list4 = this.o;
        if (list4 != null) {
            List list5 = list4;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "map overlay");
        }
        linkedHashMapW.put("num results returned", new jz0(this.p));
        Double d2 = this.q;
        if (d2 != null) {
            linkedHashMapW.put("pitch", new wc0(d2.doubleValue()));
        }
        Double d3 = this.r;
        if (d3 != null) {
            linkedHashMapW.put("zoom level", new wc0(d3.doubleValue()));
        }
        gb0Var.b("explore card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreCardClicked : ", sjk.e(new Pair("bearing", this.a), new Pair("card_action", this.b), new Pair("card_id", Long.valueOf(this.c)), new Pair("card_index", Long.valueOf(this.d)), new Pair("card_type", this.e), new Pair("collections_applied", null), new Pair("collections_available", this.f), new Pair("coordinates", this.g), new Pair("explore_view_type", this.h), new Pair("filters_applied", this.i), new Pair("is_recently_viewed", this.j), new Pair("is_recommended_trail", this.k), new Pair("location_id", this.l), new Pair("location_type", this.m), new Pair("map_base_layer", this.n), new Pair("map_overlay", this.o), new Pair("num_results_returned", Long.valueOf(this.p)), new Pair("photo_id", null), new Pair("pitch", this.q), new Pair("zoom_level", this.r)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8b)) {
            return false;
        }
        q8b q8bVar = (q8b) obj;
        return Intrinsics.f(this.a, q8bVar.a) && this.b == q8bVar.b && this.c == q8bVar.c && this.d == q8bVar.d && this.e == q8bVar.e && this.f.equals(q8bVar.f) && Intrinsics.f(this.g, q8bVar.g) && this.h == q8bVar.h && Intrinsics.f(this.i, q8bVar.i) && this.j.equals(q8bVar.j) && this.k.equals(q8bVar.k) && Intrinsics.f(this.l, q8bVar.l) && this.m == q8bVar.m && this.n == q8bVar.n && Intrinsics.f(this.o, q8bVar.o) && this.p == q8bVar.p && Intrinsics.f(this.q, q8bVar.q) && Intrinsics.f(this.r, q8bVar.r);
    }

    public final int hashCode() {
        Double d = this.a;
        int iB = fbu.b((this.e.hashCode() + u.b(u.b((this.b.hashCode() + ((d == null ? 0 : d.hashCode()) * 31)) * 31, 31, this.c), 31, this.d)) * 961, 31, this.f);
        List list = this.g;
        int iHashCode = (this.h.hashCode() + ((iB + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        List list2 = this.i;
        int iC = cy3.c(this.k, cy3.c(this.j, (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31);
        Long l = this.l;
        int iHashCode2 = (iC + (l == null ? 0 : l.hashCode())) * 31;
        wk0 wk0Var = this.m;
        int iHashCode3 = (iHashCode2 + (wk0Var == null ? 0 : wk0Var.hashCode())) * 31;
        al0 al0Var = this.n;
        int iHashCode4 = (iHashCode3 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list3 = this.o;
        int iB2 = u.b((iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31, 961, this.p);
        Double d2 = this.q;
        int iHashCode5 = (iB2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.r;
        return iHashCode5 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreCardClickedEvent(bearing=");
        sb.append(this.a);
        sb.append(", card_action=");
        sb.append(this.b);
        sb.append(", card_id=");
        sb.append(this.c);
        u.B(this.d, ", card_index=", ", card_type=", sb);
        sb.append(this.e);
        sb.append(", collections_applied=null, collections_available=");
        sb.append(this.f);
        sb.append(", coordinates=");
        sb.append(this.g);
        sb.append(", explore_view_type=");
        sb.append(this.h);
        sb.append(", filters_applied=");
        sb.append(this.i);
        sb.append(", is_recently_viewed=");
        sb.append(this.j);
        sb.append(", is_recommended_trail=");
        sb.append(this.k);
        sb.append(", location_id=");
        sb.append(this.l);
        sb.append(", location_type=");
        sb.append(this.m);
        sb.append(", map_base_layer=");
        sb.append(this.n);
        sb.append(", map_overlay=");
        sb.append(this.o);
        sb.append(", num_results_returned=");
        sb.append(this.p);
        sb.append(", photo_id=null, pitch=");
        sb.append(this.q);
        sb.append(", zoom_level=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }
}
