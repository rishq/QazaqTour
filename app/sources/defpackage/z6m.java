package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z6m implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final Long c;

    public z6m(Long l, Long l2, Long l3) {
        this.a = l;
        this.b = l2;
        this.c = l3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("intended interval", new jz0(this.a.longValue()));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("navigator clear route auto cleared", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorClearRouteAutoCleared : ", sjk.e(new Pair("intended_interval", this.a), new Pair("map_id", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6m)) {
            return false;
        }
        z6m z6mVar = (z6m) obj;
        return this.a.equals(z6mVar.a) && Intrinsics.f(this.b, z6mVar.b) && Intrinsics.f(this.c, z6mVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return h18.m(phd.d("NavigatorClearRouteAutoClearedEvent(intended_interval=", this.a, ", map_id=", this.b, ", trail_id="), this.c, ")");
    }
}
