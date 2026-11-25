package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sn10 implements sy0, xa0 {
    public final mq0 a;
    public final mx0 b;

    public sn10(mq0 mq0Var, mx0 mx0Var) {
        this.a = mq0Var;
        this.b = mx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mq0 mq0Var = this.a;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        mx0 mx0Var = this.b;
        if (mx0Var != null) {
            linkedHashMapW.put("trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        gb0Var.b("upsell scroll started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UpsellScrollStarted : ", sjk.e(new Pair("purchase_screen_type_plan", this.a), new Pair("trigger", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sn10)) {
            return false;
        }
        sn10 sn10Var = (sn10) obj;
        return this.a == sn10Var.a && this.b == sn10Var.b;
    }

    public final int hashCode() {
        mq0 mq0Var = this.a;
        int iHashCode = (mq0Var == null ? 0 : mq0Var.hashCode()) * 31;
        mx0 mx0Var = this.b;
        return iHashCode + (mx0Var != null ? mx0Var.hashCode() : 0);
    }

    public final String toString() {
        return "UpsellScrollStartedEvent(purchase_screen_type_plan=" + this.a + ", trigger=" + this.b + ")";
    }
}
