package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bnw implements sy0, xa0 {
    public final boolean a;
    public final eg0 b;

    public bnw(boolean z, eg0 eg0Var) {
        eg0Var.getClass();
        this.a = z;
        this.b = eg0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("route was changed", new gc0(this.a));
        linkedHashMapW.put("smart routing event", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("smart routing result toast shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SmartRoutingResultToastShown : ", sjk.e(new Pair("route_was_changed", Boolean.valueOf(this.a)), new Pair("smart_routing_event", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bnw)) {
            return false;
        }
        bnw bnwVar = (bnw) obj;
        return this.a == bnwVar.a && this.b == bnwVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SmartRoutingResultToastShownEvent(route_was_changed=" + this.a + ", smart_routing_event=" + this.b + ")";
    }
}
