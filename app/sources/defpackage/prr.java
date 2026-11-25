package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class prr implements sy0, xa0, w2d {
    public final String a;
    public final String b;
    public final mq0 c;
    public final String d;
    public final String e;
    public final mx0 f;
    public final String g;

    public prr(String str, String str2, mq0 mq0Var, String str3, String str4, mx0 mx0Var, String str5) {
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = mq0Var;
        this.d = str3;
        this.e = str4;
        this.f = mx0Var;
        this.g = str5;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("product_id", new sz0(this.b));
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("transaction_date", new sz0(this.d));
        linkedHashMap.put("transaction_id", new sz0(this.e));
        mx0 mx0Var = this.f;
        if (mx0Var != null) {
            linkedHashMap.put("upsell_trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("user_id", new sz0(this.g));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Purchase_Success", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("product id", new sz0(this.b));
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("transaction date", new sz0(this.d));
        linkedHashMapW.put("transaction id", new sz0(this.e));
        mx0 mx0Var = this.f;
        if (mx0Var != null) {
            linkedHashMapW.put("upsell trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("user id", new sz0(this.g));
        gb0Var.b("purchase success", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PurchaseSuccess : ", sjk.e(new Pair("campaign_id", this.a), new Pair("payment_method", null), new Pair("pro_landing_page_experiment_variant_name", null), new Pair("pro_upsell_experiment_variant_name", null), new Pair("product_id", this.b), new Pair("purchase_screen_type", null), new Pair("purchase_screen_type_plan", this.c), new Pair("transaction_date", this.d), new Pair("transaction_id", this.e), new Pair("upsell_trigger", this.f), new Pair("user_id", this.g), new Pair("web_purchase_location", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prr)) {
            return false;
        }
        prr prrVar = (prr) obj;
        return this.a.equals(prrVar.a) && this.b.equals(prrVar.b) && this.c == prrVar.c && this.d.equals(prrVar.d) && this.e.equals(prrVar.e) && this.f == prrVar.f && Intrinsics.f(this.g, prrVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 923521, 961, this.b);
        mq0 mq0Var = this.c;
        int iA2 = fbu.a(fbu.a((iA + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31, 31, this.d), 31, this.e);
        mx0 mx0Var = this.f;
        return fbu.a((iA2 + (mx0Var != null ? mx0Var.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PurchaseSuccessEvent(campaign_id=", this.a, ", payment_method=null, pro_landing_page_experiment_variant_name=null, pro_upsell_experiment_variant_name=null, product_id=", this.b, ", purchase_screen_type=null, purchase_screen_type_plan=");
        sbW.append(this.c);
        sbW.append(", transaction_date=");
        sbW.append(this.d);
        sbW.append(", transaction_id=");
        sbW.append(this.e);
        sbW.append(", upsell_trigger=");
        sbW.append(this.f);
        sbW.append(", user_id=");
        return u.p(sbW, this.g, ", web_purchase_location=null)");
    }
}
