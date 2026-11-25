package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uct implements sy0, xa0 {
    public final er0 a;

    public uct(er0 er0Var) {
        er0Var.getClass();
        this.a = er0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("retention discount screen action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RetentionDiscountScreenActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("products_available", null), new Pair("subscription_provider", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uct) && this.a == ((uct) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return "RetentionDiscountScreenActionTakenEvent(action_taken=" + this.a + ", products_available=null, subscription_provider=null)";
    }
}
