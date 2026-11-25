package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k5v implements sy0, xa0 {
    public final yt0 a;
    public final wd0 b;

    public k5v(yt0 yt0Var, wd0 wd0Var) {
        yt0Var.getClass();
        this.a = yt0Var;
        this.b = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("sub tab location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("tab location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("search submitted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SearchSubmitted : ", sjk.e(new Pair("sub_tab_location", this.a), new Pair("tab_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5v)) {
            return false;
        }
        k5v k5vVar = (k5v) obj;
        return this.a == k5vVar.a && this.b == k5vVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchSubmittedEvent(sub_tab_location=" + this.a + ", tab_location=" + this.b + ")";
    }
}
