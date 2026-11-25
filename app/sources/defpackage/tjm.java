package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tjm implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final cm0 c;
    public final cn0 d;
    public final Long e;

    public tjm(Long l, Long l2, cm0 cm0Var, cn0 cn0Var, Long l3, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        cm0Var = (i & 4) != 0 ? null : cm0Var;
        l3 = (i & 32) != 0 ? null : l3;
        cn0Var.getClass();
        this.a = l;
        this.b = l2;
        this.c = cm0Var;
        this.d = cn0Var;
        this.e = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMapW.put("map id", new jz0(l2.longValue()));
        }
        cm0 cm0Var = this.c;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("selection type", new sz0(this.d.getAnalyticsValue()));
        Long l3 = this.e;
        if (l3 != null) {
            linkedHashMapW.put("trail id", new jz0(l3.longValue()));
        }
        gb0Var.b("navigator route changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorRouteChanged : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("map_id", this.b), new Pair("navigator_controls_location", this.c), new Pair("selection_index", null), new Pair("selection_type", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tjm)) {
            return false;
        }
        tjm tjmVar = (tjm) obj;
        return Intrinsics.f(this.a, tjmVar.a) && Intrinsics.f(this.b, tjmVar.b) && this.c == tjmVar.c && this.d == tjmVar.d && Intrinsics.f(this.e, tjmVar.e);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        cm0 cm0Var = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (cm0Var == null ? 0 : cm0Var.hashCode())) * 961)) * 31;
        Long l3 = this.e;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("NavigatorRouteChangedEvent(custom_route_id=", this.a, ", map_id=", this.b, ", navigator_controls_location=");
        sbD.append(this.c);
        sbD.append(", selection_index=null, selection_type=");
        sbD.append(this.d);
        sbD.append(", trail_id=");
        return h18.m(sbD, this.e, ")");
    }
}
