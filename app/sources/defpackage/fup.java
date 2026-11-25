package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fup implements sy0, xa0 {
    public final mq0 a;

    public fup(mq0 mq0Var) {
        this.a = mq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mq0 mq0Var = this.a;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        gb0Var.b("peak module cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PeakModuleCTATapped : ", rjk.b(new Pair("purchase_screen_type_plan", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fup) && this.a == ((fup) obj).a;
    }

    public final int hashCode() {
        mq0 mq0Var = this.a;
        if (mq0Var == null) {
            return 0;
        }
        return mq0Var.hashCode();
    }

    public final String toString() {
        return "PeakModuleCTATappedEvent(purchase_screen_type_plan=" + this.a + ")";
    }
}
