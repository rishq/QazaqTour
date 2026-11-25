package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bqr implements sy0, xa0, kk3, bzw {
    public final String a;
    public final String b;
    public final aq0 c;
    public final mq0 d;
    public final mx0 e;

    public bqr(String str, String str2, aq0 aq0Var, mq0 mq0Var, mx0 mx0Var) {
        this.a = str;
        this.b = str2;
        this.c = aq0Var;
        this.d = mq0Var;
        this.e = mx0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u.C(this.a, "campaign_id", linkedHashMap);
        u.C(this.b, "product", linkedHashMap);
        aq0 aq0Var = this.c;
        if (aq0Var != null) {
            linkedHashMap.put("product_type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.d;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        mx0 mx0Var = this.e;
        if (mx0Var != null) {
            linkedHashMap.put("upsell_trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Pro_Buy_Button_Press", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        u.C(this.a, "campaign id", linkedHashMapW);
        u.C(this.b, "product", linkedHashMapW);
        aq0 aq0Var = this.c;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.d;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        mx0 mx0Var = this.e;
        if (mx0Var != null) {
            linkedHashMapW.put("upsell trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        gb0Var.b("purchase button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PurchaseButtonTapped : ", sjk.e(new Pair("action_type", null), new Pair("campaign_id", this.a), new Pair("carousel_item", null), new Pair("carousel_type", null), new Pair("initial_carousel_item", null), new Pair("payment_method", null), new Pair("plan_duration_selected", null), new Pair("plan_durations_available", null), new Pair("product", this.b), new Pair("product_type", this.c), new Pair("purchase_screen_type", null), new Pair("purchase_screen_type_plan", this.d), new Pair("trigger", null), new Pair("upsell_trigger", this.e), new Pair("web_purchase_location", null)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u.C(this.a, "campaign_id", linkedHashMap);
        u.C(this.b, "product", linkedHashMap);
        aq0 aq0Var = this.c;
        if (aq0Var != null) {
            linkedHashMap.put("product_type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.d;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        mx0 mx0Var = this.e;
        if (mx0Var != null) {
            linkedHashMap.put("upsell_trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        c6jVar.x("Pro_Buy_Button_Press", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bqr)) {
            return false;
        }
        bqr bqrVar = (bqr) obj;
        return this.a.equals(bqrVar.a) && this.b.equals(bqrVar.b) && this.c == bqrVar.c && this.d == bqrVar.d && this.e == bqrVar.e;
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 1742810335, 31, this.b);
        aq0 aq0Var = this.c;
        int iHashCode = (iA + (aq0Var == null ? 0 : aq0Var.hashCode())) * 961;
        mq0 mq0Var = this.d;
        int iHashCode2 = (iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 961;
        mx0 mx0Var = this.e;
        return (iHashCode2 + (mx0Var != null ? mx0Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PurchaseButtonTappedEvent(action_type=null, campaign_id=", this.a, ", carousel_item=null, carousel_type=null, initial_carousel_item=null, payment_method=null, plan_duration_selected=null, plan_durations_available=null, product=", this.b, ", product_type=");
        sbW.append(this.c);
        sbW.append(", purchase_screen_type=null, purchase_screen_type_plan=");
        sbW.append(this.d);
        sbW.append(", trigger=null, upsell_trigger=");
        sbW.append(this.e);
        sbW.append(", web_purchase_location=null)");
        return sbW.toString();
    }
}
