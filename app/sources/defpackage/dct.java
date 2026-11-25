package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dct implements sy0, xa0 {
    public final aq0 a;

    public dct(aq0 aq0Var) {
        this.a = aq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        aq0 aq0Var = this.a;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        gb0Var.b("resubscribe cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ResubscribeCTAClicked : ", rjk.b(new Pair("product_type", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dct) && this.a == ((dct) obj).a;
    }

    public final int hashCode() {
        aq0 aq0Var = this.a;
        if (aq0Var == null) {
            return 0;
        }
        return aq0Var.hashCode();
    }

    public final String toString() {
        return "ResubscribeCTAClickedEvent(product_type=" + this.a + ")";
    }
}
