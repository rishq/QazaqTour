package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y1m implements sy0, xa0 {
    public final ed0 a;
    public final ed0 b;

    public y1m(ed0 ed0Var, ed0 ed0Var2) {
        this.a = ed0Var;
        this.b = ed0Var2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ed0 ed0Var = this.a;
        if (ed0Var != null) {
            linkedHashMapW.put("from type", new sz0(ed0Var.getAnalyticsValue()));
        }
        ed0 ed0Var2 = this.b;
        if (ed0Var2 != null) {
            linkedHashMapW.put("to type", new sz0(ed0Var2.getAnalyticsValue()));
        }
        gb0Var.b("navigator activity changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorActivityChanged : ", sjk.e(new Pair("from_type", this.a), new Pair("to_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1m)) {
            return false;
        }
        y1m y1mVar = (y1m) obj;
        return this.a == y1mVar.a && this.b == y1mVar.b;
    }

    public final int hashCode() {
        ed0 ed0Var = this.a;
        int iHashCode = (ed0Var == null ? 0 : ed0Var.hashCode()) * 31;
        ed0 ed0Var2 = this.b;
        return iHashCode + (ed0Var2 != null ? ed0Var2.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorActivityChangedEvent(from_type=" + this.a + ", to_type=" + this.b + ")";
    }
}
