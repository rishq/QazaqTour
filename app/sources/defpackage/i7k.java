package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i7k implements sy0, xa0 {
    public final ArrayList a;
    public final long b;
    public final kl0 c;
    public final ml0 d;
    public final ml0 e;
    public final long f;
    public final long g;

    public i7k(ArrayList arrayList, long j, kl0 kl0Var, ml0 ml0Var, ml0 ml0Var2, long j2, long j3) {
        kl0Var.getClass();
        ml0Var.getClass();
        ml0Var2.getClass();
        this.a = arrayList;
        this.b = j;
        this.c = kl0Var;
        this.d = ml0Var;
        this.e = ml0Var2;
        this.f = j2;
        this.g = j3;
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
        linkedHashMapW.put("from position", new jz0(this.b));
        linkedHashMapW.put("map location", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("map overlay", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("primary layer", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("primary layer opacity", new jz0(this.f));
        linkedHashMapW.put("to position", new jz0(this.g));
        gb0Var.b("map overlay reordered", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayReordered : ", sjk.e(new Pair("applied_overlays", this.a), new Pair("from_position", Long.valueOf(this.b)), new Pair("map_location", this.c), new Pair("map_overlay", this.d), new Pair("primary_layer", this.e), new Pair("primary_layer_opacity", Long.valueOf(this.f)), new Pair("to_position", Long.valueOf(this.g)), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7k)) {
            return false;
        }
        i7k i7kVar = (i7k) obj;
        return this.a.equals(i7kVar.a) && this.b == i7kVar.b && this.c == i7kVar.c && this.d == i7kVar.d && this.e == i7kVar.e && this.f == i7kVar.f && this.g == i7kVar.g;
    }

    public final int hashCode() {
        return u.b(u.b((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + u.b(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31, 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayReorderedEvent(applied_overlays=");
        sb.append(this.a);
        sb.append(", from_position=");
        sb.append(this.b);
        sb.append(", map_location=");
        sb.append(this.c);
        sb.append(", map_overlay=");
        sb.append(this.d);
        sb.append(", primary_layer=");
        sb.append(this.e);
        sb.append(", primary_layer_opacity=");
        sb.append(this.f);
        return hza.c(this.g, ", to_position=", ", trail_id=null)", sb);
    }
}
