package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v0u implements sy0, xa0 {
    public final Long a;
    public final ol0 b;
    public final Long c;

    public v0u(Long l, ol0 ol0Var, Long l2) {
        ol0Var.getClass();
        this.a = l;
        this.b = ol0Var;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map remote id", new jz0(this.a.longValue()));
        linkedHashMapW.put("map type", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("route exported", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RouteExported : ", sjk.e(new Pair("map_remote_id", this.a), new Pair("map_type", this.b), new Pair("owned_by_user", null), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0u)) {
            return false;
        }
        v0u v0uVar = (v0u) obj;
        return this.a.equals(v0uVar.a) && this.b == v0uVar.b && Intrinsics.f(this.c, v0uVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 961;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteExportedEvent(map_remote_id=");
        sb.append(this.a);
        sb.append(", map_type=");
        sb.append(this.b);
        sb.append(", owned_by_user=null, trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
