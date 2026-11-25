package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbb implements sy0, xa0 {
    public final mi0 a;
    public final es0 b;

    public pbb(mi0 mi0Var, es0 es0Var) {
        es0Var.getClass();
        this.a = mi0Var;
        this.b = es0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mi0 mi0Var = this.a;
        if (mi0Var != null) {
            linkedHashMapW.put("filter chip", new sz0(mi0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("search origin", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("explore filter sheet viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreFilterSheetViewed : ", sjk.e(new Pair("filter_chip", this.a), new Pair("search_origin", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pbb)) {
            return false;
        }
        pbb pbbVar = (pbb) obj;
        return this.a == pbbVar.a && this.b == pbbVar.b;
    }

    public final int hashCode() {
        mi0 mi0Var = this.a;
        return this.b.hashCode() + ((mi0Var == null ? 0 : mi0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ExploreFilterSheetViewedEvent(filter_chip=" + this.a + ", search_origin=" + this.b + ")";
    }
}
