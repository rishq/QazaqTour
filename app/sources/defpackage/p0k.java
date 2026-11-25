package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p0k implements sy0, xa0, w2d {
    public final List a;
    public final o0k b;
    public final kl0 c;

    public p0k(ArrayList arrayList, o0k o0kVar, kl0 kl0Var, int i) {
        arrayList = (i & 1) != 0 ? null : arrayList;
        o0kVar = (i & 2) != 0 ? null : o0kVar;
        kl0Var.getClass();
        this.a = arrayList;
        this.b = o0kVar;
        this.c = kl0Var;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list = this.a;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ml0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMap, "applied_overlays");
        }
        o0k o0kVar = this.b;
        if (o0kVar != null) {
            linkedHashMap.put("layer_menu_entry", new sz0(o0kVar.getAnalyticsValue()));
        }
        linkedHashMap.put("map_location", new sz0(this.c.getAnalyticsValue()));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Map_Layer_Button_Tapped", linkedHashMap);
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
                arrayList.add(((ml0) it.next()).getAnalyticsValue());
            }
            rr4.D(arrayList, linkedHashMapW, "applied overlays");
        }
        o0k o0kVar = this.b;
        if (o0kVar != null) {
            linkedHashMapW.put("layer menu entry", new sz0(o0kVar.getAnalyticsValue()));
        }
        linkedHashMapW.put("map location", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("map layer button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerButtonTapped : ", sjk.e(new Pair("applied_overlays", this.a), new Pair("layer_menu_entry", this.b), new Pair("map_location", this.c), new Pair("navigator_controls_location", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0k)) {
            return false;
        }
        p0k p0kVar = (p0k) obj;
        return Intrinsics.f(this.a, p0kVar.a) && this.b == p0kVar.b && this.c == p0kVar.c;
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        o0k o0kVar = this.b;
        return (this.c.hashCode() + ((iHashCode + (o0kVar != null ? o0kVar.hashCode() : 0)) * 31)) * 31;
    }

    public final String toString() {
        return "MapLayerButtonTappedEvent(applied_overlays=" + this.a + ", layer_menu_entry=" + this.b + ", map_location=" + this.c + ", navigator_controls_location=null)";
    }
}
