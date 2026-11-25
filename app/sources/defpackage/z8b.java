package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z8b implements sy0, xa0 {
    public final Double a;
    public final long b;
    public final long c;
    public final ce0 d;
    public final List e;
    public final ai0 f;
    public final List g;
    public final Boolean h;
    public final Boolean i;
    public final Long j;
    public final wk0 k;
    public final al0 l;
    public final List m;
    public final long n;
    public final Double o;
    public final Double p;

    public z8b(Double d, long j, long j2, ce0 ce0Var, List list, ai0 ai0Var, List list2, Boolean bool, Boolean bool2, Long l, wk0 wk0Var, al0 al0Var, List list3, long j3, Double d2, Double d3) {
        ce0Var.getClass();
        ai0Var.getClass();
        this.a = d;
        this.b = j;
        this.c = j2;
        this.d = ce0Var;
        this.e = list;
        this.f = ai0Var;
        this.g = list2;
        this.h = bool;
        this.i = bool2;
        this.j = l;
        this.k = wk0Var;
        this.l = al0Var;
        this.m = list3;
        this.n = j3;
        this.o = d2;
        this.p = d3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("bearing", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("card id", new jz0(this.b));
        linkedHashMapW.put("card index", new jz0(this.c));
        linkedHashMapW.put("card type", new sz0(this.d.getAnalyticsValue()));
        List list = this.e;
        if (list != null) {
            linkedHashMapW.put("coordinates", new ez0(list));
        }
        linkedHashMapW.put("explore view type", new sz0(this.f.getAnalyticsValue()));
        List list2 = this.g;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList = new ArrayList(jz4.q(10, list3));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "filters applied");
        }
        linkedHashMapW.put("is recently viewed", new gc0(this.h.booleanValue()));
        linkedHashMapW.put("is recommended trail", new gc0(this.i.booleanValue()));
        Long l = this.j;
        if (l != null) {
            linkedHashMapW.put("location id", new jz0(l.longValue()));
        }
        wk0 wk0Var = this.k;
        if (wk0Var != null) {
            linkedHashMapW.put("location type", new sz0(wk0Var.getAnalyticsValue()));
        }
        al0 al0Var = this.l;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list4 = this.m;
        if (list4 != null) {
            List list5 = list4;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list5));
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "map overlays");
        }
        linkedHashMapW.put("num results returned", new jz0(this.n));
        Double d2 = this.o;
        if (d2 != null) {
            linkedHashMapW.put("pitch", new wc0(d2.doubleValue()));
        }
        Double d3 = this.p;
        if (d3 != null) {
            linkedHashMapW.put("zoom level", new wc0(d3.doubleValue()));
        }
        gb0Var.b("explore card viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreCardViewed : ", sjk.e(new Pair("bearing", this.a), new Pair("card_id", Long.valueOf(this.b)), new Pair("card_index", Long.valueOf(this.c)), new Pair("card_type", this.d), new Pair("collections_applied", null), new Pair("collections_available", null), new Pair("coordinates", this.e), new Pair("explore_view_type", this.f), new Pair("filters_applied", this.g), new Pair("is_recently_viewed", this.h), new Pair("is_recommended_trail", this.i), new Pair("location_id", this.j), new Pair("location_type", this.k), new Pair("map_base_layer", this.l), new Pair("map_overlays", this.m), new Pair("num_results_returned", Long.valueOf(this.n)), new Pair("photo_id", null), new Pair("pitch", this.o), new Pair("ugc_badge_count", null), new Pair("ugc_badge_shown", null), new Pair("zoom_level", this.p)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z8b)) {
            return false;
        }
        z8b z8bVar = (z8b) obj;
        return Intrinsics.f(this.a, z8bVar.a) && this.b == z8bVar.b && this.c == z8bVar.c && this.d == z8bVar.d && Intrinsics.f(this.e, z8bVar.e) && this.f == z8bVar.f && Intrinsics.f(this.g, z8bVar.g) && this.h.equals(z8bVar.h) && this.i.equals(z8bVar.i) && Intrinsics.f(this.j, z8bVar.j) && this.k == z8bVar.k && this.l == z8bVar.l && Intrinsics.f(this.m, z8bVar.m) && this.n == z8bVar.n && Intrinsics.f(this.o, z8bVar.o) && Intrinsics.f(this.p, z8bVar.p);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (this.d.hashCode() + u.b(u.b((d == null ? 0 : d.hashCode()) * 31, 31, this.b), 31, this.c)) * 29791;
        List list = this.e;
        int iHashCode2 = (this.f.hashCode() + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        List list2 = this.g;
        int iC = cy3.c(this.i, cy3.c(this.h, (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31, 31), 31);
        Long l = this.j;
        int iHashCode3 = (iC + (l == null ? 0 : l.hashCode())) * 31;
        wk0 wk0Var = this.k;
        int iHashCode4 = (iHashCode3 + (wk0Var == null ? 0 : wk0Var.hashCode())) * 31;
        al0 al0Var = this.l;
        int iHashCode5 = (iHashCode4 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list3 = this.m;
        int iB = u.b((iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31, 961, this.n);
        Double d2 = this.o;
        int iHashCode6 = (iB + (d2 == null ? 0 : d2.hashCode())) * 29791;
        Double d3 = this.p;
        return iHashCode6 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExploreCardViewedEvent(bearing=");
        sb.append(this.a);
        sb.append(", card_id=");
        sb.append(this.b);
        u.B(this.c, ", card_index=", ", card_type=", sb);
        sb.append(this.d);
        sb.append(", collections_applied=null, collections_available=null, coordinates=");
        sb.append(this.e);
        sb.append(", explore_view_type=");
        sb.append(this.f);
        sb.append(", filters_applied=");
        sb.append(this.g);
        sb.append(", is_recently_viewed=");
        coi.s(sb, this.h, ", is_recommended_trail=", this.i, ", location_id=");
        sb.append(this.j);
        sb.append(", location_type=");
        sb.append(this.k);
        sb.append(", map_base_layer=");
        sb.append(this.l);
        sb.append(", map_overlays=");
        sb.append(this.m);
        sb.append(", num_results_returned=");
        sb.append(this.n);
        sb.append(", photo_id=null, pitch=");
        sb.append(this.o);
        sb.append(", ugc_badge_count=null, ugc_badge_shown=null, zoom_level=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
