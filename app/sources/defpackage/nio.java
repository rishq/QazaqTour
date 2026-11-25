package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nio implements sy0, xa0 {
    public final ArrayList a;
    public final kl0 b;
    public final ml0 c;
    public final long d;
    public final ml0 e;
    public final long f;

    public nio(ArrayList arrayList, kl0 kl0Var, ml0 ml0Var, long j, ml0 ml0Var2, long j2) {
        kl0Var.getClass();
        ml0Var.getClass();
        ml0Var2.getClass();
        this.a = arrayList;
        this.b = kl0Var;
        this.c = ml0Var;
        this.d = j;
        this.e = ml0Var2;
        this.f = j2;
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
        linkedHashMapW.put("opacity", new jz0(this.d));
        linkedHashMapW.put("primary layer", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("primary layer opacity", new jz0(this.f));
        gb0Var.b("overlay menu viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OverlayMenuViewed : ", sjk.e(new Pair("applied_overlays", this.a), new Pair("map_location", this.b), new Pair("map_overlay", this.c), new Pair("opacity", Long.valueOf(this.d)), new Pair("primary_layer", this.e), new Pair("primary_layer_opacity", Long.valueOf(this.f)), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nio)) {
            return false;
        }
        nio nioVar = (nio) obj;
        return this.a.equals(nioVar.a) && this.b == nioVar.b && this.c == nioVar.c && this.d == nioVar.d && this.e == nioVar.e && this.f == nioVar.f;
    }

    public final int hashCode() {
        return u.b((this.e.hashCode() + u.b((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayMenuViewedEvent(applied_overlays=");
        sb.append(this.a);
        sb.append(", map_location=");
        sb.append(this.b);
        sb.append(", map_overlay=");
        sb.append(this.c);
        sb.append(", opacity=");
        sb.append(this.d);
        sb.append(", primary_layer=");
        sb.append(this.e);
        sb.append(", primary_layer_opacity=");
        return d6e.r(sb, ", trail_id=null)", this.f);
    }
}
