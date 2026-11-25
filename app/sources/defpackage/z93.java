package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z93 implements sy0, xa0 {
    public final aq0 a;

    public z93(aq0 aq0Var) {
        this.a = aq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        aq0 aq0Var = this.a;
        if (aq0Var != null) {
            linkedHashMapW.put("member tier", new sz0(aq0Var.getAnalyticsValue()));
        }
        gb0Var.b("benefits screen viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("BenefitsScreenViewed : ", rjk.b(new Pair("member_tier", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z93) && this.a == ((z93) obj).a;
    }

    public final int hashCode() {
        aq0 aq0Var = this.a;
        if (aq0Var == null) {
            return 0;
        }
        return aq0Var.hashCode();
    }

    public final String toString() {
        return "BenefitsScreenViewedEvent(member_tier=" + this.a + ")";
    }
}
