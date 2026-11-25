package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class chu implements sy0, xa0 {
    public final qj0 a;

    public chu(qj0 qj0Var) {
        qj0Var.getClass();
        this.a = qj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("iam type", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("satellite mode iam viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SatelliteModeIAMViewed : ", rjk.b(new Pair("iam_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof chu) && this.a == ((chu) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SatelliteModeIAMViewedEvent(iam_type=" + this.a + ")";
    }
}
