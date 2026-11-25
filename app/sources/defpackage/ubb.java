package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ubb implements sy0, xa0, w2d {
    public final String a;
    public final List b;
    public final ArrayList c;
    public final Long d;
    public final String e;
    public final List f;
    public final qi0 g;
    public final String h;
    public final Boolean i;
    public final String j;
    public final String k;
    public final Long l;
    public final long m;
    public final long n;
    public final Long o;
    public final ArrayList p;
    public final es0 q;
    public final is0 r;
    public final List s;
    public final ArrayList t;
    public final ArrayList u;

    public ubb(String str, List list, ArrayList arrayList, Long l, String str2, List list2, qi0 qi0Var, String str3, Boolean bool, String str4, String str5, Long l2, long j, long j2, Long l3, ArrayList arrayList2, es0 es0Var, is0 is0Var, List list3, ArrayList arrayList3, ArrayList arrayList4) {
        es0Var.getClass();
        this.a = str;
        this.b = list;
        this.c = arrayList;
        this.d = l;
        this.e = str2;
        this.f = list2;
        this.g = qi0Var;
        this.h = str3;
        this.i = bool;
        this.j = str4;
        this.k = str5;
        this.l = l2;
        this.m = j;
        this.n = j2;
        this.o = l3;
        this.p = arrayList2;
        this.q = es0Var;
        this.r = is0Var;
        this.s = list3;
        this.t = arrayList3;
        this.u = arrayList4;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        if (str != null) {
            u.C(str, "activity_type_filters", linkedHashMap);
        }
        List list = this.b;
        if (list != null) {
            linkedHashMap.put("attractions_filters", new ez0(list));
        }
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((as0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMap, "difficulty_filters");
        }
        Long l = this.d;
        if (l != null) {
            linkedHashMap.put("distance_away_filter", new jz0(l.longValue()));
        }
        u.C(this.e, "elevation_filters", linkedHashMap);
        List list2 = this.f;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ki0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList3, linkedHashMap, "filter_application_method");
        }
        qi0 qi0Var = this.g;
        if (qi0Var != null) {
            linkedHashMap.put("filter_sheet_type", new sz0(qi0Var.getAnalyticsValue()));
        }
        u.C(this.h, "highest_point_filter", linkedHashMap);
        linkedHashMap.put("is_metric_user", new gc0(this.i.booleanValue()));
        linkedHashMap.put("is_saved_filter_set", new gc0(false));
        u.C(this.j, "length_filters", linkedHashMap);
        u.C(this.k, "location_filters", linkedHashMap);
        linkedHashMap.put("num_filter_items_selected", new jz0(this.l.longValue()));
        linkedHashMap.put("num_filters_selected", new jz0(this.m));
        linkedHashMap.put("num_results_returned", new jz0(this.n));
        Long l2 = this.o;
        if (l2 != null) {
            linkedHashMap.put("rating_filters", new jz0(l2.longValue()));
        }
        ArrayList arrayList4 = this.p;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((gs0) it3.next()).getAnalyticsValue());
            }
            rr4.D(arrayList5, linkedHashMap, "route_type_filters");
        }
        linkedHashMap.put("search_origin", new sz0(this.q.getAnalyticsValue()));
        is0 is0Var = this.r;
        if (is0Var != null) {
            linkedHashMap.put("sort_filters", new sz0(is0Var.getAnalyticsValue()));
        }
        List list4 = this.s;
        if (list4 != null) {
            linkedHashMap.put("suitability_filters", new ez0(list4));
        }
        ArrayList arrayList6 = this.t;
        if (arrayList6 != null) {
            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                arrayList7.add(((ms0) it4.next()).getAnalyticsValue());
            }
            rr4.D(arrayList7, linkedHashMap, "trail_completion_filters");
        }
        ArrayList arrayList8 = this.u;
        if (arrayList8 != null) {
            ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
            Iterator it5 = arrayList8.iterator();
            while (it5.hasNext()) {
                arrayList9.add(((os0) it5.next()).getAnalyticsValue());
            }
            rr4.D(arrayList9, linkedHashMap, "trail_traffic_filters");
        }
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Explore_Filters_Applied", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity type filters", linkedHashMapW);
        }
        List list = this.b;
        if (list != null) {
            linkedHashMapW.put("attractions filters", new ez0(list));
        }
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((as0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "difficulty filters");
        }
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("distance away filter", new jz0(l.longValue()));
        }
        u.C(this.e, "elevation filters", linkedHashMapW);
        List list2 = this.f;
        if (list2 != null) {
            List list3 = list2;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((ki0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList3, linkedHashMapW, "filter application method");
        }
        qi0 qi0Var = this.g;
        if (qi0Var != null) {
            linkedHashMapW.put("filter sheet type", new sz0(qi0Var.getAnalyticsValue()));
        }
        u.C(this.h, "highest point filter", linkedHashMapW);
        linkedHashMapW.put("is metric user", new gc0(this.i.booleanValue()));
        linkedHashMapW.put("is saved filter set", new gc0(false));
        u.C(this.j, "length filters", linkedHashMapW);
        u.C(this.k, "location filters", linkedHashMapW);
        linkedHashMapW.put("num filter items selected", new jz0(this.l.longValue()));
        linkedHashMapW.put("num filters selected", new jz0(this.m));
        linkedHashMapW.put("num results returned", new jz0(this.n));
        Long l2 = this.o;
        if (l2 != null) {
            linkedHashMapW.put("rating filters", new jz0(l2.longValue()));
        }
        ArrayList arrayList4 = this.p;
        if (arrayList4 != null) {
            ArrayList arrayList5 = new ArrayList(jz4.q(10, arrayList4));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(((gs0) it3.next()).getAnalyticsValue());
            }
            rr4.D(arrayList5, linkedHashMapW, "route type filters");
        }
        linkedHashMapW.put("search origin", new sz0(this.q.getAnalyticsValue()));
        is0 is0Var = this.r;
        if (is0Var != null) {
            linkedHashMapW.put("sort filters", new sz0(is0Var.getAnalyticsValue()));
        }
        List list4 = this.s;
        if (list4 != null) {
            linkedHashMapW.put("suitability filters", new ez0(list4));
        }
        ArrayList arrayList6 = this.t;
        if (arrayList6 != null) {
            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
            Iterator it4 = arrayList6.iterator();
            while (it4.hasNext()) {
                arrayList7.add(((ms0) it4.next()).getAnalyticsValue());
            }
            rr4.D(arrayList7, linkedHashMapW, "trail completion filters");
        }
        ArrayList arrayList8 = this.u;
        if (arrayList8 != null) {
            ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList8));
            Iterator it5 = arrayList8.iterator();
            while (it5.hasNext()) {
                arrayList9.add(((os0) it5.next()).getAnalyticsValue());
            }
            rr4.D(arrayList9, linkedHashMapW, "trail traffic filters");
        }
        gb0Var.b("explore filters applied", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreFiltersApplied : ", sjk.e(new Pair("activity_type_filters", this.a), new Pair("attractions_filters", this.b), new Pair("difficulty_filters", this.c), new Pair("distance_away_filter", this.d), new Pair("elevation_filters", this.e), new Pair("filter_application_method", this.f), new Pair("filter_id", null), new Pair("filter_sheet_type", this.g), new Pair("highest_point_filter", this.h), new Pair("is_metric_user", this.i), new Pair("is_saved_filter_set", Boolean.FALSE), new Pair("length_filters", this.j), new Pair("limit_filters", null), new Pair("location_filters", this.k), new Pair("num_filter_items_selected", this.l), new Pair("num_filters_selected", Long.valueOf(this.m)), new Pair("num_results_returned", Long.valueOf(this.n)), new Pair("rating_filters", this.o), new Pair("route_type_filters", this.p), new Pair("search_origin", this.q), new Pair("sort_filters", this.r), new Pair("suitability_filters", this.s), new Pair("trail_completion_filters", this.t), new Pair("trail_traffic_filters", this.u)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ubb)) {
            return false;
        }
        ubb ubbVar = (ubb) obj;
        if (!Intrinsics.f(this.a, ubbVar.a) || !Intrinsics.f(this.b, ubbVar.b) || !Intrinsics.f(this.c, ubbVar.c) || !Intrinsics.f(this.d, ubbVar.d) || !this.e.equals(ubbVar.e) || !Intrinsics.f(this.f, ubbVar.f) || this.g != ubbVar.g || !this.h.equals(ubbVar.h) || !this.i.equals(ubbVar.i)) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2) && this.j.equals(ubbVar.j) && this.k.equals(ubbVar.k) && this.l.equals(ubbVar.l) && this.m == ubbVar.m && this.n == ubbVar.n && Intrinsics.f(this.o, ubbVar.o) && Intrinsics.f(this.p, ubbVar.p) && this.q == ubbVar.q && this.r == ubbVar.r && Intrinsics.f(this.s, ubbVar.s) && Intrinsics.f(this.t, ubbVar.t) && Intrinsics.f(this.u, ubbVar.u);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ArrayList arrayList = this.c;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Long l = this.d;
        int iA = fbu.a((iHashCode3 + (l == null ? 0 : l.hashCode())) * 31, 31, this.e);
        List list2 = this.f;
        int iHashCode4 = (iA + (list2 == null ? 0 : list2.hashCode())) * 961;
        qi0 qi0Var = this.g;
        int iB = u.b(u.b(coi.e(this.l, fbu.a(fbu.a(cy3.c(Boolean.FALSE, cy3.c(this.i, fbu.a((iHashCode4 + (qi0Var == null ? 0 : qi0Var.hashCode())) * 31, 31, this.h), 31), 31), 961, this.j), 31, this.k), 31), 31, this.m), 31, this.n);
        Long l2 = this.o;
        int iHashCode5 = (iB + (l2 == null ? 0 : l2.hashCode())) * 31;
        ArrayList arrayList2 = this.p;
        int iHashCode6 = (this.q.hashCode() + ((iHashCode5 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31)) * 31;
        is0 is0Var = this.r;
        int iHashCode7 = (iHashCode6 + (is0Var == null ? 0 : is0Var.hashCode())) * 31;
        List list3 = this.s;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ArrayList arrayList3 = this.t;
        int iHashCode9 = (iHashCode8 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList arrayList4 = this.u;
        return iHashCode9 + (arrayList4 != null ? arrayList4.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = Boolean.FALSE;
        StringBuilder sb = new StringBuilder("ExploreFiltersAppliedEvent(activity_type_filters=");
        sb.append(this.a);
        sb.append(", attractions_filters=");
        sb.append(this.b);
        sb.append(", difficulty_filters=");
        sb.append(this.c);
        sb.append(", distance_away_filter=");
        sb.append(this.d);
        sb.append(", elevation_filters=");
        yjx.w(sb, this.e, ", filter_application_method=", this.f, ", filter_id=null, filter_sheet_type=");
        sb.append(this.g);
        sb.append(", highest_point_filter=");
        sb.append(this.h);
        sb.append(", is_metric_user=");
        coi.s(sb, this.i, ", is_saved_filter_set=", bool, ", length_filters=");
        rr4.B(sb, this.j, ", limit_filters=null, location_filters=", this.k, ", num_filter_items_selected=");
        sb.append(this.l);
        sb.append(", num_filters_selected=");
        sb.append(this.m);
        u.B(this.n, ", num_results_returned=", ", rating_filters=", sb);
        sb.append(this.o);
        sb.append(", route_type_filters=");
        sb.append(this.p);
        sb.append(", search_origin=");
        sb.append(this.q);
        sb.append(", sort_filters=");
        sb.append(this.r);
        sb.append(", suitability_filters=");
        sb.append(this.s);
        sb.append(", trail_completion_filters=");
        sb.append(this.t);
        sb.append(", trail_traffic_filters=");
        return jwo.k(")", sb, this.u);
    }
}
