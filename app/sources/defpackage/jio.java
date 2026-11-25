package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jio implements sy0, xa0 {
    public final ArrayList a;
    public final kl0 b;
    public final ml0 c;
    public final Long d;
    public final oo0 e;
    public final ml0 f;
    public final long g;

    public jio(ArrayList arrayList, kl0 kl0Var, ml0 ml0Var, Long l, oo0 oo0Var, ml0 ml0Var2, long j) {
        kl0Var.getClass();
        ml0Var.getClass();
        oo0Var.getClass();
        ml0Var2.getClass();
        this.a = arrayList;
        this.b = kl0Var;
        this.c = ml0Var;
        this.d = l;
        this.e = oo0Var;
        this.f = ml0Var2;
        this.g = j;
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
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("opacity", new jz0(l.longValue()));
        }
        linkedHashMapW.put("overlay menu action", new sz0(this.e.getAnalyticsValue()));
        linkedHashMapW.put("primary layer", new sz0(this.f.getAnalyticsValue()));
        linkedHashMapW.put("primary layer opacity", new jz0(this.g));
        gb0Var.b("overlay menu action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OverlayMenuActionTaken : ", sjk.e(new Pair("applied_overlays", this.a), new Pair("map_location", this.b), new Pair("map_overlay", this.c), new Pair("opacity", this.d), new Pair("overlay_menu_action", this.e), new Pair("primary_layer", this.f), new Pair("primary_layer_opacity", Long.valueOf(this.g)), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jio)) {
            return false;
        }
        jio jioVar = (jio) obj;
        return this.a.equals(jioVar.a) && this.b == jioVar.b && this.c == jioVar.c && Intrinsics.f(this.d, jioVar.d) && this.e == jioVar.e && this.f == jioVar.f && this.g == jioVar.g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        Long l = this.d;
        return u.b((this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayMenuActionTakenEvent(applied_overlays=");
        sb.append(this.a);
        sb.append(", map_location=");
        sb.append(this.b);
        sb.append(", map_overlay=");
        sb.append(this.c);
        sb.append(", opacity=");
        sb.append(this.d);
        sb.append(", overlay_menu_action=");
        sb.append(this.e);
        sb.append(", primary_layer=");
        sb.append(this.f);
        sb.append(", primary_layer_opacity=");
        return d6e.r(sb, ", trail_id=null)", this.g);
    }
}
