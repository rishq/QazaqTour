package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y93 implements sy0, xa0 {
    public final sd0 a;
    public final aq0 b;

    public y93(sd0 sd0Var, aq0 aq0Var) {
        sd0Var.getClass();
        this.a = sd0Var;
        this.b = aq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        aq0 aq0Var = this.b;
        if (aq0Var != null) {
            linkedHashMapW.put("member tier", new sz0(aq0Var.getAnalyticsValue()));
        }
        gb0Var.b("benefits screen action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BenefitsScreenActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("days_until_expiry", null), new Pair("member_tier", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y93)) {
            return false;
        }
        y93 y93Var = (y93) obj;
        return this.a == y93Var.a && this.b == y93Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        aq0 aq0Var = this.b;
        return iHashCode + (aq0Var == null ? 0 : aq0Var.hashCode());
    }

    public final String toString() {
        return "BenefitsScreenActionTakenEvent(action_taken=" + this.a + ", days_until_expiry=null, member_tier=" + this.b + ")";
    }
}
