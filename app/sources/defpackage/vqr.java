package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vqr implements sy0, xa0, bzw {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final mq0 e;
    public final String f;

    public vqr(String str, String str2, String str3, String str4, mq0 mq0Var, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = mq0Var;
        this.f = str5;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        u.C(this.a, "campaign id", linkedHashMapW);
        String str = this.b;
        if (str != null) {
            u.C(str, "error code", linkedHashMapW);
        }
        u.C(this.c, "failure type", linkedHashMapW);
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "phase", linkedHashMapW);
        }
        u.C("", "product id", linkedHashMapW);
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("transaction date", new sz0(""));
        linkedHashMapW.put("transaction id", new sz0(""));
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "user id", linkedHashMapW);
        }
        gb0Var.b("purchase failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PurchaseFailed : ", sjk.e(new Pair("campaign_id", this.a), new Pair("error_code", this.b), new Pair("failure_type", this.c), new Pair("payment_method", null), new Pair("phase", this.d), new Pair("product_id", ""), new Pair("purchase_screen_type_plan", this.e), new Pair("transaction_date", ""), new Pair("transaction_id", ""), new Pair("upsell_trigger", null), new Pair("user_id", this.f)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        u.C(this.a, "campaign_id", linkedHashMap);
        String str = this.b;
        if (str != null) {
            u.C(str, "error_code", linkedHashMap);
        }
        u.C(this.c, "failure_type", linkedHashMap);
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "phase", linkedHashMap);
        }
        u.C("", "product_id", linkedHashMap);
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("transaction_date", new sz0(""));
        linkedHashMap.put("transaction_id", new sz0(""));
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "user_id", linkedHashMap);
        }
        c6jVar.x("Purchase_Failed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vqr)) {
            return false;
        }
        vqr vqrVar = (vqr) obj;
        return this.a.equals(vqrVar.a) && Intrinsics.f(this.b, vqrVar.b) && this.c.equals(vqrVar.c) && Intrinsics.f(this.d, vqrVar.d) && this.e == vqrVar.e && Intrinsics.f(this.f, vqrVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 961, this.c);
        String str2 = this.d;
        int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 961;
        mq0 mq0Var = this.e;
        int iHashCode3 = (iHashCode2 + (mq0Var == null ? 0 : mq0Var.hashCode())) * 923521;
        String str3 = this.f;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PurchaseFailedEvent(campaign_id=", this.a, ", error_code=", this.b, ", failure_type=");
        rr4.B(sbW, this.c, ", payment_method=null, phase=", this.d, ", product_id=, purchase_screen_type_plan=");
        sbW.append(this.e);
        sbW.append(", transaction_date=, transaction_id=, upsell_trigger=null, user_id=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
