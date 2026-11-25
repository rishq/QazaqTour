package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n7k implements sy0, xa0 {
    public final long a;
    public final ArrayList b;
    public final kl0 c;
    public final ml0 d;
    public final long e;

    public n7k(long j, ArrayList arrayList, kl0 kl0Var, ml0 ml0Var, long j2) {
        kl0Var.getClass();
        ml0Var.getClass();
        this.a = j;
        this.b = arrayList;
        this.c = kl0Var;
        this.d = ml0Var;
        this.e = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("applied overlay count", new jz0(this.a));
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ml0) it.next()).getAnalyticsValue());
        }
        linkedHashMapW.put("applied overlays", new ez0(arrayList2));
        linkedHashMapW.put("map location", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("primary layer", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("primary layer opacity", new jz0(this.e));
        gb0Var.b("map overlay stack tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayStackTapped : ", sjk.e(new Pair("applied_overlay_count", Long.valueOf(this.a)), new Pair("applied_overlays", this.b), new Pair("map_location", this.c), new Pair("primary_layer", this.d), new Pair("primary_layer_opacity", Long.valueOf(this.e)), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7k)) {
            return false;
        }
        n7k n7kVar = (n7k) obj;
        return this.a == n7kVar.a && this.b.equals(n7kVar.b) && this.c == n7kVar.c && this.d == n7kVar.d && this.e == n7kVar.e;
    }

    public final int hashCode() {
        return u.b((this.d.hashCode() + ((this.c.hashCode() + jwo.c(this.b, Long.hashCode(this.a) * 31, 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayStackTappedEvent(applied_overlay_count=");
        sb.append(this.a);
        sb.append(", applied_overlays=");
        sb.append(this.b);
        sb.append(", map_location=");
        sb.append(this.c);
        sb.append(", primary_layer=");
        sb.append(this.d);
        return hza.c(this.e, ", primary_layer_opacity=", ", trail_id=null)", sb);
    }
}
