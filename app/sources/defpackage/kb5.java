package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kb5 implements sy0, xa0 {
    public final wf0 a;
    public final Double b;

    public kb5(wf0 wf0Var, Double d) {
        wf0Var.getClass();
        this.a = wf0Var;
        this.b = d;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("suggestion location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("total display time", new wc0(this.b.doubleValue()));
        gb0Var.b("community suggested list exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunitySuggestedListExited : ", sjk.e(new Pair("suggestion_location", this.a), new Pair("total_display_time", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kb5)) {
            return false;
        }
        kb5 kb5Var = (kb5) obj;
        return this.a == kb5Var.a && this.b.equals(kb5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommunitySuggestedListExitedEvent(suggestion_location=" + this.a + ", total_display_time=" + this.b + ")";
    }
}
