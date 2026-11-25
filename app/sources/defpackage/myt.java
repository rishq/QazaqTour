package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class myt implements sy0, xa0 {
    public final il0 a;
    public final Long b;
    public final long c;

    public myt(il0 il0Var, Long l, long j) {
        il0Var.getClass();
        this.a = il0Var;
        this.b = l;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map layer type", new sz0(this.a.getAnalyticsValue()));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("num pois", new jz0(l.longValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("route card viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RouteCardViewed : ", sjk.e(new Pair("map_layer_type", this.a), new Pair("num_pois", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof myt)) {
            return false;
        }
        myt mytVar = (myt) obj;
        return this.a == mytVar.a && Intrinsics.f(this.b, mytVar.b) && this.c == mytVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return Long.hashCode(this.c) + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteCardViewedEvent(map_layer_type=");
        sb.append(this.a);
        sb.append(", num_pois=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
