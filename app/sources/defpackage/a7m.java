package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a7m implements sy0, xa0 {
    public final Long a;
    public final cm0 b;
    public final Long c;

    public a7m(Long l, cm0 cm0Var, Long l2) {
        cm0Var.getClass();
        this.a = l;
        this.b = cm0Var;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("navigator controls location", new sz0(this.b.getAnalyticsValue()));
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("navigator clear route button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorClearRouteButtonTapped : ", sjk.e(new Pair("map_id", this.a), new Pair("navigator_controls_location", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7m)) {
            return false;
        }
        a7m a7mVar = (a7m) obj;
        return Intrinsics.f(this.a, a7mVar.a) && this.b == a7mVar.b && Intrinsics.f(this.c, a7mVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31;
        Long l2 = this.c;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorClearRouteButtonTappedEvent(map_id=");
        sb.append(this.a);
        sb.append(", navigator_controls_location=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
