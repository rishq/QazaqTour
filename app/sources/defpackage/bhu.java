package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bhu implements sy0, xa0 {
    public final oj0 a;
    public final qj0 b;

    public bhu(oj0 oj0Var, qj0 qj0Var) {
        oj0Var.getClass();
        qj0Var.getClass();
        this.a = oj0Var;
        this.b = qj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("dismissing action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("iam type", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("satellite mode iam dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SatelliteModeIAMDismissed : ", sjk.e(new Pair("dismissing_action", this.a), new Pair("iam_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bhu)) {
            return false;
        }
        bhu bhuVar = (bhu) obj;
        return this.a == bhuVar.a && this.b == bhuVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SatelliteModeIAMDismissedEvent(dismissing_action=" + this.a + ", iam_type=" + this.b + ")";
    }
}
