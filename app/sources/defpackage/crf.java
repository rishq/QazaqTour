package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class crf implements sy0, xa0 {
    public final Long a;
    public final wd0 b;

    public crf(Long l, wd0 wd0Var) {
        this.a = l;
        this.b = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("event count", new jz0(this.a.longValue()));
        wd0 wd0Var = this.b;
        if (wd0Var != null) {
            linkedHashMapW.put("tab location", new sz0(wd0Var.getAnalyticsValue()));
        }
        gb0Var.b("hike events tab viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventsTabViewed : ", sjk.e(new Pair("event_count", this.a), new Pair("tab_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof crf)) {
            return false;
        }
        crf crfVar = (crf) obj;
        return this.a.equals(crfVar.a) && this.b == crfVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wd0 wd0Var = this.b;
        return iHashCode + (wd0Var == null ? 0 : wd0Var.hashCode());
    }

    public final String toString() {
        return "HikeEventsTabViewedEvent(event_count=" + this.a + ", tab_location=" + this.b + ")";
    }
}
