package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g7k implements sy0, xa0 {
    public final ArrayList a;
    public final kl0 b;
    public final ml0 c;
    public final ml0 d;
    public final long e;

    public g7k(ArrayList arrayList, kl0 kl0Var, ml0 ml0Var, ml0 ml0Var2, long j) {
        kl0Var.getClass();
        ml0Var.getClass();
        ml0Var2.getClass();
        this.a = arrayList;
        this.b = kl0Var;
        this.c = ml0Var;
        this.d = ml0Var2;
        this.e = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ml0) it.next()).getAnalyticsValue());
        }
        linkedHashMapW.put("applied overlays", new ez0(arrayList2));
        linkedHashMapW.put("map location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("map overlay", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("primary layer", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("primary layer opacity", new jz0(this.e));
        gb0Var.b("map overlay limit shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayLimitShown : ", sjk.e(new Pair("applied_overlays", this.a), new Pair("map_location", this.b), new Pair("map_overlay", this.c), new Pair("primary_layer", this.d), new Pair("primary_layer_opacity", Long.valueOf(this.e)), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g7k)) {
            return false;
        }
        g7k g7kVar = (g7k) obj;
        return this.a.equals(g7kVar.a) && this.b == g7kVar.b && this.c == g7kVar.c && this.d == g7kVar.d && this.e == g7kVar.e;
    }

    public final int hashCode() {
        return u.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayLimitShownEvent(applied_overlays=");
        sb.append(this.a);
        sb.append(", map_location=");
        sb.append(this.b);
        sb.append(", map_overlay=");
        sb.append(this.c);
        sb.append(", primary_layer=");
        sb.append(this.d);
        sb.append(", primary_layer_opacity=");
        return d6e.r(sb, ", trail_id=null)", this.e);
    }
}
