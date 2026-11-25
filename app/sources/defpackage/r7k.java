package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r7k implements sy0, xa0 {
    public final kl0 a;
    public final ml0 b;
    public final ev0 c;
    public final String d;

    public r7k(kl0 kl0Var, ml0 ml0Var, ev0 ev0Var, String str) {
        this.a = kl0Var;
        this.b = ml0Var;
        this.c = ev0Var;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        ml0 ml0Var = this.b;
        if (ml0Var != null) {
            linkedHashMapW.put("map overlay", new sz0(ml0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("time drawer action", new sz0(this.c.getAnalyticsValue()));
        String str = this.d;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("map overlay time drawer action tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayTimeDrawerActionTapped : ", sjk.e(new Pair("custom_route_id", null), new Pair("map_location", this.a), new Pair("map_overlay", this.b), new Pair("period_offset", null), new Pair("time_drawer_action", this.c), new Pair("to_overlay", null), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r7k)) {
            return false;
        }
        r7k r7kVar = (r7k) obj;
        return this.a == r7kVar.a && this.b == r7kVar.b && this.c == r7kVar.c && Intrinsics.f(this.d, r7kVar.d);
    }

    public final int hashCode() {
        kl0 kl0Var = this.a;
        int iHashCode = (kl0Var == null ? 0 : kl0Var.hashCode()) * 31;
        ml0 ml0Var = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (ml0Var == null ? 0 : ml0Var.hashCode())) * 961)) * 961;
        String str = this.d;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MapOverlayTimeDrawerActionTappedEvent(custom_route_id=null, map_location=" + this.a + ", map_overlay=" + this.b + ", period_offset=null, time_drawer_action=" + this.c + ", to_overlay=null, trail_id=" + this.d + ")";
    }
}
