package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u0u implements sy0, xa0 {
    public final Long a;
    public final ol0 b;

    public u0u(Long l, ol0 ol0Var) {
        ol0Var.getClass();
        this.a = l;
        this.b = ol0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map remote id", new jz0(this.a.longValue()));
        linkedHashMapW.put("map type", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("route export clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RouteExportClicked : ", sjk.e(new Pair("map_remote_id", this.a), new Pair("map_type", this.b), new Pair("owned_by_user", null), new Pair("trail_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0u)) {
            return false;
        }
        u0u u0uVar = (u0u) obj;
        return this.a.equals(u0uVar.a) && this.b == u0uVar.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.a.hashCode() * 31)) * 961;
    }

    public final String toString() {
        return "RouteExportClickedEvent(map_remote_id=" + this.a + ", map_type=" + this.b + ", owned_by_user=null, trail_id=null)";
    }
}
