package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyz implements sy0, xa0 {
    public final kyz a;
    public final long b;

    public lyz(kyz kyzVar, long j) {
        this.a = kyzVar;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details permit interstitial action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsPermitInterstitialActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyz)) {
            return false;
        }
        lyz lyzVar = (lyz) obj;
        return this.a == lyzVar.a && this.b == lyzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailDetailsPermitInterstitialActionTakenEvent(action_taken=" + this.a + ", trail_id=" + this.b + ")";
    }
}
