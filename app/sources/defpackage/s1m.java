package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s1m implements sy0, xa0, kk3 {
    public final Long a;
    public final cn0 b;
    public final Long c;

    public s1m(Long l, cn0 cn0Var, Long l2) {
        cn0Var.getClass();
        this.a = l;
        this.b = cn0Var;
        this.c = l2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("map_id", new jz0(this.a.longValue()));
        linkedHashMap.put("selection_type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMap.put("trail_id", new jz0(this.c.longValue()));
        ((xk3) ((wk3) s0fVar.c)).a("Navigator_Activation_Route_Loaded", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map id", new jz0(this.a.longValue()));
        linkedHashMapW.put("selection type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.c.longValue()));
        gb0Var.b("navigator activation route loaded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorActivationRouteLoaded : ", sjk.e(new Pair("map_id", this.a), new Pair("navigator_controls_location", null), new Pair("navigator_session_id", null), new Pair("selection_index", null), new Pair("selection_type", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1m)) {
            return false;
        }
        s1m s1mVar = (s1m) obj;
        return this.a.equals(s1mVar.a) && this.b == s1mVar.b && this.c.equals(s1mVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 923521)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorActivationRouteLoadedEvent(map_id=");
        sb.append(this.a);
        sb.append(", navigator_controls_location=null, navigator_session_id=null, selection_index=null, selection_type=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
