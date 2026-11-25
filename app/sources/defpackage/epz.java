package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class epz implements sy0, xa0, bzw {
    public final gr0 a;
    public final long b;

    public epz(long j, gr0 gr0Var) {
        this.a = gr0Var;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail difficulty", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details difficulty tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsDifficultyTapped : ", sjk.e(new Pair("trail_difficulty", this.a), new Pair("trail_id", Long.valueOf(this.b)), new Pair("trail_page_type", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("trail_difficulty", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("trail_id", new jz0(this.b));
        c6jVar.x("Trail_Details_Difficulty_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof epz)) {
            return false;
        }
        epz epzVar = (epz) obj;
        return this.a == epzVar.a && this.b == epzVar.b;
    }

    public final int hashCode() {
        return u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "TrailDetailsDifficultyTappedEvent(trail_difficulty=" + this.a + ", trail_id=" + this.b + ", trail_page_type=null)";
    }
}
