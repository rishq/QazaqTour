package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lb5 implements sy0, xa0 {
    public final wf0 a;

    public lb5(wf0 wf0Var) {
        wf0Var.getClass();
        this.a = wf0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("suggestion location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("community suggested list viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunitySuggestedListViewed : ", rjk.b(new Pair("suggestion_location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lb5) && this.a == ((lb5) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CommunitySuggestedListViewedEvent(suggestion_location=" + this.a + ")";
    }
}
