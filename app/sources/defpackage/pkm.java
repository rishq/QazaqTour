package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pkm implements sy0, xa0 {
    public final cn0 a;
    public final an0 b;

    public pkm(cn0 cn0Var, an0 an0Var) {
        cn0Var.getClass();
        an0Var.getClass();
        this.a = cn0Var;
        this.b = an0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("route selection section", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("route selection source", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("navigator route selection show all", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorRouteSelectionShowAllSelected : ", sjk.e(new Pair("route_selection_section", this.a), new Pair("route_selection_source", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pkm)) {
            return false;
        }
        pkm pkmVar = (pkm) obj;
        return this.a == pkmVar.a && this.b == pkmVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavigatorRouteSelectionShowAllSelectedEvent(route_selection_section=" + this.a + ", route_selection_source=" + this.b + ")";
    }
}
