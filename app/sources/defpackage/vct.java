package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vct implements sy0, xa0 {
    public final cq0 a;

    public vct(cq0 cq0Var) {
        this.a = cq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cq0 cq0Var = this.a;
        if (cq0Var != null) {
            linkedHashMapW.put("products available", new sz0(cq0Var.getAnalyticsValue()));
        }
        gb0Var.b("retention screen viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RetentionScreenViewed : ", sjk.e(new Pair("has_discount", null), new Pair("products_available", this.a), new Pair("subscription_provider", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vct) && this.a == ((vct) obj).a;
    }

    public final int hashCode() {
        cq0 cq0Var = this.a;
        return (cq0Var == null ? 0 : cq0Var.hashCode()) * 31;
    }

    public final String toString() {
        return "RetentionScreenViewedEvent(has_discount=null, products_available=" + this.a + ", subscription_provider=null)";
    }
}
