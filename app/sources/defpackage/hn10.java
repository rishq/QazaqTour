package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hn10 implements sy0, xa0 {
    public final aq0 a;
    public final mq0 b;
    public final mx0 c;

    public hn10(aq0 aq0Var, mq0 mq0Var, mx0 mx0Var) {
        this.a = aq0Var;
        this.b = mq0Var;
        this.c = mx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        aq0 aq0Var = this.a;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        mx0 mx0Var = this.c;
        if (mx0Var != null) {
            linkedHashMapW.put("trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        gb0Var.b("upsell product clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UpsellProductClicked : ", sjk.e(new Pair("product_type", this.a), new Pair("purchase_screen_type_plan", this.b), new Pair("trigger", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn10)) {
            return false;
        }
        hn10 hn10Var = (hn10) obj;
        return this.a == hn10Var.a && this.b == hn10Var.b && this.c == hn10Var.c;
    }

    public final int hashCode() {
        aq0 aq0Var = this.a;
        int iHashCode = (aq0Var == null ? 0 : aq0Var.hashCode()) * 31;
        mq0 mq0Var = this.b;
        int iHashCode2 = (iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31;
        mx0 mx0Var = this.c;
        return iHashCode2 + (mx0Var != null ? mx0Var.hashCode() : 0);
    }

    public final String toString() {
        return "UpsellProductClickedEvent(product_type=" + this.a + ", purchase_screen_type_plan=" + this.b + ", trigger=" + this.c + ")";
    }
}
