package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kro implements sy0, xa0, bzw {
    public final Long a;
    public final Double b;
    public final List c;
    public final Boolean d;
    public final al0 e;
    public final List f;
    public final mp0 g;
    public final String h;
    public final co0 i;
    public final Double j;
    public final Double k;
    public final String l;
    public final kp0 m;
    public final Long n;
    public final op0 o;
    public final up0 p;
    public final Boolean q;
    public final String r;

    public kro(Long l, Double d, ArrayList arrayList, Boolean bool, al0 al0Var, List list, mp0 mp0Var, String str, co0 co0Var, Double d2, Double d3, String str2, kp0 kp0Var, Long l2, op0 op0Var, up0 up0Var, Boolean bool2, String str3, int i) {
        Long l3 = (i & 4) != 0 ? null : l;
        Double d4 = (i & 8) != 0 ? null : d;
        ArrayList arrayList2 = (i & 16) != 0 ? null : arrayList;
        Boolean bool3 = (i & 32) != 0 ? null : bool;
        al0 al0Var2 = (i & 256) != 0 ? null : al0Var;
        List list2 = (i & 512) != 0 ? null : list;
        mp0 mp0Var2 = (i & 1024) != 0 ? null : mp0Var;
        String str4 = (i & 4096) != 0 ? null : str;
        co0 co0Var2 = (i & 8192) != 0 ? null : co0Var;
        Double d5 = (i & 16384) != 0 ? null : d2;
        Double d6 = (32768 & i) != 0 ? null : d3;
        String str5 = (65536 & i) != 0 ? null : str2;
        kp0 kp0Var2 = (131072 & i) != 0 ? null : kp0Var;
        Long l4 = (i & 262144) != 0 ? null : l2;
        up0 up0Var2 = (i & 2097152) != 0 ? null : up0Var;
        Boolean bool4 = (i & 8388608) != 0 ? null : bool2;
        String str6 = (i & 16777216) != 0 ? null : str3;
        this.a = l3;
        this.b = d4;
        this.c = arrayList2;
        this.d = bool3;
        this.e = al0Var2;
        this.f = list2;
        this.g = mp0Var2;
        this.h = str4;
        this.i = co0Var2;
        this.j = d5;
        this.k = d6;
        this.l = str5;
        this.m = kp0Var2;
        this.n = l4;
        this.o = op0Var;
        this.p = up0Var2;
        this.q = bool4;
        this.r = str6;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("distance from poi in miles", new wc0(d.doubleValue()));
        }
        List list = this.c;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "filters applied");
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMapW.put("is recording", new gc0(bool.booleanValue()));
        }
        al0 al0Var = this.e;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list3 = this.f;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMapW, "map overlay");
        }
        mp0 mp0Var = this.g;
        if (mp0Var != null) {
            linkedHashMapW.put("method of interaction", new sz0(mp0Var.getAnalyticsValue()));
        }
        String str = this.h;
        if (str != null) {
            u.C(str, "osm category", linkedHashMapW);
        }
        co0 co0Var = this.i;
        if (co0Var != null) {
            linkedHashMapW.put("osm cta", new sz0(co0Var.getAnalyticsValue()));
        }
        Double d2 = this.j;
        if (d2 != null) {
            linkedHashMapW.put("osm lat", new wc0(d2.doubleValue()));
        }
        Double d3 = this.k;
        if (d3 != null) {
            linkedHashMapW.put("osm lng", new wc0(d3.doubleValue()));
        }
        String str2 = this.l;
        if (str2 != null) {
            u.C(str2, "osm name", linkedHashMapW);
        }
        kp0 kp0Var = this.m;
        if (kp0Var != null) {
            linkedHashMapW.put("poi detailed location", new sz0(kp0Var.getAnalyticsValue()));
        }
        Long l2 = this.n;
        if (l2 != null) {
            linkedHashMapW.put("poi id", new jz0(l2.longValue()));
        }
        op0 op0Var = this.o;
        if (op0Var != null) {
            linkedHashMapW.put("poi location", new sz0(op0Var.getAnalyticsValue()));
        }
        up0 up0Var = this.p;
        if (up0Var != null) {
            linkedHashMapW.put("poi type", new sz0(up0Var.getAnalyticsValue()));
        }
        Boolean bool2 = this.q;
        if (bool2 != null) {
            linkedHashMapW.put("route loaded", new gc0(bool2.booleanValue()));
        }
        String str3 = this.r;
        if (str3 != null) {
            u.C(str3, "trail id", linkedHashMapW);
        }
        gb0Var.b("poi selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("POISelected : ", sjk.e(new Pair("collections_applied", null), new Pair("collections_available", null), new Pair("custom_route_id", this.a), new Pair("distance_from_poi_in_miles", this.b), new Pair("filters_applied", this.c), new Pair("is_recording", this.d), new Pair("lat", null), new Pair("lng", null), new Pair("map_base_layer", this.e), new Pair("map_overlay", this.f), new Pair("method_of_interaction", this.g), new Pair("navigator_search_filters_applied", null), new Pair("osm_category", this.h), new Pair("osm_cta", this.i), new Pair("osm_lat", this.j), new Pair("osm_lng", this.k), new Pair("osm_name", this.l), new Pair("poi_detailed_location", this.m), new Pair("poi_id", this.n), new Pair("poi_location", this.o), new Pair("poi_source", null), new Pair("poi_type", this.p), new Pair("poi_type_raw", null), new Pair("route_loaded", this.q), new Pair("trail_id", this.r)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = this.a;
        if (l != null) {
            linkedHashMap.put("custom_route_id", new jz0(l.longValue()));
        }
        Double d = this.b;
        if (d != null) {
            linkedHashMap.put("distance_from_poi_in_miles", new wc0(d.doubleValue()));
        }
        List list = this.c;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((oi0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "filters_applied");
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMap.put("is_recording", new gc0(bool.booleanValue()));
        }
        al0 al0Var = this.e;
        if (al0Var != null) {
            linkedHashMap.put("map_base_layer", new sz0(al0Var.getAnalyticsValue()));
        }
        List list3 = this.f;
        if (list3 != null) {
            List list4 = list3;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((ml0) it2.next()).getAnalyticsValue());
            }
            rr4.D(arrayList2, linkedHashMap, "map_overlay");
        }
        mp0 mp0Var = this.g;
        if (mp0Var != null) {
            linkedHashMap.put("method_of_interaction", new sz0(mp0Var.getAnalyticsValue()));
        }
        String str = this.h;
        if (str != null) {
            u.C(str, "osm_category", linkedHashMap);
        }
        co0 co0Var = this.i;
        if (co0Var != null) {
            linkedHashMap.put("osm_cta", new sz0(co0Var.getAnalyticsValue()));
        }
        Double d2 = this.j;
        if (d2 != null) {
            linkedHashMap.put("osm_lat", new wc0(d2.doubleValue()));
        }
        Double d3 = this.k;
        if (d3 != null) {
            linkedHashMap.put("osm_lng", new wc0(d3.doubleValue()));
        }
        String str2 = this.l;
        if (str2 != null) {
            u.C(str2, "osm_name", linkedHashMap);
        }
        kp0 kp0Var = this.m;
        if (kp0Var != null) {
            linkedHashMap.put("poi_detailed_location", new sz0(kp0Var.getAnalyticsValue()));
        }
        Long l2 = this.n;
        if (l2 != null) {
            linkedHashMap.put("poi_id", new jz0(l2.longValue()));
        }
        op0 op0Var = this.o;
        if (op0Var != null) {
            linkedHashMap.put("poi_location", new sz0(op0Var.getAnalyticsValue()));
        }
        up0 up0Var = this.p;
        if (up0Var != null) {
            linkedHashMap.put("poi_type", new sz0(up0Var.getAnalyticsValue()));
        }
        Boolean bool2 = this.q;
        if (bool2 != null) {
            linkedHashMap.put("route_loaded", new gc0(bool2.booleanValue()));
        }
        String str3 = this.r;
        if (str3 != null) {
            u.C(str3, "trail_id", linkedHashMap);
        }
        c6jVar.x("Poi_Selected", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kro)) {
            return false;
        }
        kro kroVar = (kro) obj;
        return Intrinsics.f(this.a, kroVar.a) && Intrinsics.f(this.b, kroVar.b) && Intrinsics.f(this.c, kroVar.c) && Intrinsics.f(this.d, kroVar.d) && this.e == kroVar.e && Intrinsics.f(this.f, kroVar.f) && this.g == kroVar.g && Intrinsics.f(this.h, kroVar.h) && this.i == kroVar.i && Intrinsics.f(this.j, kroVar.j) && Intrinsics.f(this.k, kroVar.k) && Intrinsics.f(this.l, kroVar.l) && this.m == kroVar.m && Intrinsics.f(this.n, kroVar.n) && this.o == kroVar.o && this.p == kroVar.p && Intrinsics.f(this.q, kroVar.q) && Intrinsics.f(this.r, kroVar.r);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        List list = this.c;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 29791;
        al0 al0Var = this.e;
        int iHashCode5 = (iHashCode4 + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        List list2 = this.f;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        mp0 mp0Var = this.g;
        int iHashCode7 = (iHashCode6 + (mp0Var == null ? 0 : mp0Var.hashCode())) * 961;
        String str = this.h;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        co0 co0Var = this.i;
        int iHashCode9 = (iHashCode8 + (co0Var == null ? 0 : co0Var.hashCode())) * 31;
        Double d2 = this.j;
        int iHashCode10 = (iHashCode9 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.k;
        int iHashCode11 = (iHashCode10 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str2 = this.l;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        kp0 kp0Var = this.m;
        int iHashCode13 = (iHashCode12 + (kp0Var == null ? 0 : kp0Var.hashCode())) * 31;
        Long l2 = this.n;
        int iHashCode14 = (iHashCode13 + (l2 == null ? 0 : l2.hashCode())) * 31;
        op0 op0Var = this.o;
        int iHashCode15 = (iHashCode14 + (op0Var == null ? 0 : op0Var.hashCode())) * 961;
        up0 up0Var = this.p;
        int iHashCode16 = (iHashCode15 + (up0Var == null ? 0 : up0Var.hashCode())) * 961;
        Boolean bool2 = this.q;
        int iHashCode17 = (iHashCode16 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.r;
        return iHashCode17 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "POISelectedEvent(collections_applied=null, collections_available=null, custom_route_id=" + this.a + ", distance_from_poi_in_miles=" + this.b + ", filters_applied=" + this.c + ", is_recording=" + this.d + ", lat=null, lng=null, map_base_layer=" + this.e + ", map_overlay=" + this.f + ", method_of_interaction=" + this.g + ", navigator_search_filters_applied=null, osm_category=" + this.h + ", osm_cta=" + this.i + ", osm_lat=" + this.j + ", osm_lng=" + this.k + ", osm_name=" + this.l + ", poi_detailed_location=" + this.m + ", poi_id=" + this.n + ", poi_location=" + this.o + ", poi_source=null, poi_type=" + this.p + ", poi_type_raw=null, route_loaded=" + this.q + ", trail_id=" + this.r + ")";
    }
}
