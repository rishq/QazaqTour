package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tal implements sy0, xa0 {
    public final gr0 a;
    public final long b;

    public tal(long j, gr0 gr0Var) {
        gr0Var.getClass();
        this.a = gr0Var;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail difficulty", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("more about difficulty tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MoreAboutDifficultyTapped : ", sjk.e(new Pair("trail_difficulty", this.a), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tal)) {
            return false;
        }
        tal talVar = (tal) obj;
        return this.a == talVar.a && this.b == talVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "MoreAboutDifficultyTappedEvent(trail_difficulty=" + this.a + ", trail_id=" + this.b + ")";
    }
}
