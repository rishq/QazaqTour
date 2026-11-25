package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z1w implements sy0, xa0 {
    public final ad0 a;
    public final ws0 b;
    public final ys0 c;

    public z1w(ad0 ad0Var, ws0 ws0Var, ys0 ys0Var) {
        this.a = ad0Var;
        this.b = ws0Var;
        this.c = ys0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ad0 ad0Var = this.a;
        if (ad0Var != null) {
            linkedHashMapW.put("share layout", new sz0(ad0Var.getAnalyticsValue()));
        }
        ws0 ws0Var = this.b;
        if (ws0Var != null) {
            linkedHashMapW.put("share option", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.c;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        gb0Var.b("share option tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareOptionTapped : ", sjk.e(new Pair("pet_stats_customized", null), new Pair("share_layout", this.a), new Pair("share_option", this.b), new Pair("source", this.c), new Pair("source_id", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1w)) {
            return false;
        }
        z1w z1wVar = (z1w) obj;
        return this.a == z1wVar.a && this.b == z1wVar.b && this.c == z1wVar.c;
    }

    public final int hashCode() {
        ad0 ad0Var = this.a;
        int iHashCode = (ad0Var == null ? 0 : ad0Var.hashCode()) * 31;
        ws0 ws0Var = this.b;
        int iHashCode2 = (iHashCode + (ws0Var == null ? 0 : ws0Var.hashCode())) * 31;
        ys0 ys0Var = this.c;
        return (iHashCode2 + (ys0Var != null ? ys0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "ShareOptionTappedEvent(pet_stats_customized=null, share_layout=" + this.a + ", share_option=" + this.b + ", source=" + this.c + ", source_id=null)";
    }
}
