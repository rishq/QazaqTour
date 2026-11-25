package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e7m implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final long c;

    public e7m(Long l, Long l2, long j) {
        this.a = l;
        this.b = l2;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("map id", new jz0(this.b.longValue()));
        linkedHashMapW.put("num climbs on trail", new jz0(this.c));
        gb0Var.b("navigator climbs on route displayed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorClimbsOnRouteDisplayed : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("map_id", this.b), new Pair("num_climbs_on_trail", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7m)) {
            return false;
        }
        e7m e7mVar = (e7m) obj;
        return Intrinsics.f(this.a, e7mVar.a) && this.b.equals(e7mVar.b) && this.c == e7mVar.c;
    }

    public final int hashCode() {
        Long l = this.a;
        return Long.hashCode(this.c) + coi.e(this.b, (l == null ? 0 : l.hashCode()) * 31, 31);
    }

    public final String toString() {
        return d6e.r(phd.d("NavigatorClimbsOnRouteDisplayedEvent(custom_route_id=", this.a, ", map_id=", this.b, ", num_climbs_on_trail="), ")", this.c);
    }
}
