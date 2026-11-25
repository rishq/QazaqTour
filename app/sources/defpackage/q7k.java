package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q7k implements sy0, xa0, w2d, bzw {
    public final Long a;
    public final List b;
    public final boolean c;
    public final Boolean d;
    public final cl0 e;
    public final kl0 f;
    public final ml0 g;
    public final ml0 h;
    public final Long i;

    public q7k(Long l, ArrayList arrayList, boolean z, Boolean bool, cl0 cl0Var, kl0 kl0Var, ml0 ml0Var, ml0 ml0Var2, Long l2, int i) {
        l = (i & 1) != 0 ? null : l;
        arrayList = (i & 2) != 0 ? null : arrayList;
        bool = (i & 16) != 0 ? null : bool;
        cl0Var = (i & 32) != 0 ? null : cl0Var;
        ml0Var2 = (i & 256) != 0 ? null : ml0Var2;
        l2 = (i & 512) != 0 ? null : l2;
        kl0Var.getClass();
        ml0Var.getClass();
        this.a = l;
        this.b = arrayList;
        this.c = z;
        this.d = bool;
        this.e = cl0Var;
        this.f = kl0Var;
        this.g = ml0Var;
        this.h = ml0Var2;
        this.i = l2;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = this.a;
        if (l != null) {
            linkedHashMap.put("applied_overlay_count", new jz0(l.longValue()));
        }
        List list = this.b;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ml0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "applied_overlays");
        }
        linkedHashMap.put("is_addition", new gc0(this.c));
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMap.put("is_authorized", new gc0(bool.booleanValue()));
        }
        cl0 cl0Var = this.e;
        if (cl0Var != null) {
            linkedHashMap.put("map_drawer_location", new sz0(cl0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("map_location", new sz0(this.f.getAnalyticsValue()));
        linkedHashMap.put("map_overlay", new sz0(this.g.getAnalyticsValue()));
        ml0 ml0Var = this.h;
        if (ml0Var != null) {
            linkedHashMap.put("primary_layer", new sz0(ml0Var.getAnalyticsValue()));
        }
        Long l2 = this.i;
        if (l2 != null) {
            linkedHashMap.put("primary_layer_opacity", new jz0(l2.longValue()));
        }
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Map_Overlay_Tapped", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("applied overlay count", new jz0(l.longValue()));
        }
        List list = this.b;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ml0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "applied overlays");
        }
        linkedHashMapW.put("is addition", new gc0(this.c));
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMapW.put("is authorized", new gc0(bool.booleanValue()));
        }
        cl0 cl0Var = this.e;
        if (cl0Var != null) {
            linkedHashMapW.put("map drawer location", new sz0(cl0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("map location", new sz0(this.f.getAnalyticsValue()));
        linkedHashMapW.put("map overlay", new sz0(this.g.getAnalyticsValue()));
        ml0 ml0Var = this.h;
        if (ml0Var != null) {
            linkedHashMapW.put("primary layer", new sz0(ml0Var.getAnalyticsValue()));
        }
        Long l2 = this.i;
        if (l2 != null) {
            linkedHashMapW.put("primary layer opacity", new jz0(l2.longValue()));
        }
        gb0Var.b("map overlay tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayTapped : ", sjk.e(new Pair("applied_overlay_count", this.a), new Pair("applied_overlays", this.b), new Pair("entry_menu", null), new Pair("is_addition", Boolean.valueOf(this.c)), new Pair("is_authorized", this.d), new Pair("map_drawer_location", this.e), new Pair("map_location", this.f), new Pair("map_overlay", this.g), new Pair("primary_layer", this.h), new Pair("primary_layer_opacity", this.i)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = this.a;
        if (l != null) {
            linkedHashMap.put("applied_overlay_count", new jz0(l.longValue()));
        }
        List list = this.b;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ml0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "applied_overlays");
        }
        linkedHashMap.put("is_addition", new gc0(this.c));
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMap.put("is_authorized", new gc0(bool.booleanValue()));
        }
        cl0 cl0Var = this.e;
        if (cl0Var != null) {
            linkedHashMap.put("map_drawer_location", new sz0(cl0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("map_location", new sz0(this.f.getAnalyticsValue()));
        linkedHashMap.put("map_overlay", new sz0(this.g.getAnalyticsValue()));
        ml0 ml0Var = this.h;
        if (ml0Var != null) {
            linkedHashMap.put("primary_layer", new sz0(ml0Var.getAnalyticsValue()));
        }
        Long l2 = this.i;
        if (l2 != null) {
            linkedHashMap.put("primary_layer_opacity", new jz0(l2.longValue()));
        }
        c6jVar.x("Map_Overlay_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q7k)) {
            return false;
        }
        q7k q7kVar = (q7k) obj;
        return Intrinsics.f(this.a, q7kVar.a) && Intrinsics.f(this.b, q7kVar.b) && this.c == q7kVar.c && Intrinsics.f(this.d, q7kVar.d) && this.e == q7kVar.e && this.f == q7kVar.f && this.g == q7kVar.g && this.h == q7kVar.h && Intrinsics.f(this.i, q7kVar.i);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List list = this.b;
        int iB = jg3.b((iHashCode + (list == null ? 0 : list.hashCode())) * 961, 31, this.c);
        Boolean bool = this.d;
        int iHashCode2 = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
        cl0 cl0Var = this.e;
        int iHashCode3 = (this.g.hashCode() + ((this.f.hashCode() + ((iHashCode2 + (cl0Var == null ? 0 : cl0Var.hashCode())) * 31)) * 31)) * 31;
        ml0 ml0Var = this.h;
        int iHashCode4 = (iHashCode3 + (ml0Var == null ? 0 : ml0Var.hashCode())) * 31;
        Long l2 = this.i;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayTappedEvent(applied_overlay_count=");
        sb.append(this.a);
        sb.append(", applied_overlays=");
        sb.append(this.b);
        sb.append(", entry_menu=null, is_addition=");
        sb.append(this.c);
        sb.append(", is_authorized=");
        sb.append(this.d);
        sb.append(", map_drawer_location=");
        sb.append(this.e);
        sb.append(", map_location=");
        sb.append(this.f);
        sb.append(", map_overlay=");
        sb.append(this.g);
        sb.append(", primary_layer=");
        sb.append(this.h);
        sb.append(", primary_layer_opacity=");
        return h18.m(sb, this.i, ")");
    }
}
