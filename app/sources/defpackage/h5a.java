package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h5a implements sy0, xa0, bzw {
    public final String a;
    public final qh0 b;
    public final String c;
    public final String d;
    public final mq0 e;
    public final String f;

    public h5a(String str, qh0 qh0Var, String str2, String str3, mq0 mq0Var, String str4) {
        qh0Var.getClass();
        this.a = str;
        this.b = qh0Var;
        this.c = str2;
        this.d = str3;
        this.e = mq0Var;
        this.f = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("embedded upsell trigger", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "error code", linkedHashMapW);
        }
        linkedHashMapW.put("failure type", new sz0(this.d));
        linkedHashMapW.put("product id", new sz0(""));
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("transaction date", new sz0(""));
        linkedHashMapW.put("transaction id", new sz0(""));
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "user id", linkedHashMapW);
        }
        gb0Var.b("embedded purchase failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EmbeddedPurchaseFailed : ", sjk.e(new Pair("campaign_id", this.a), new Pair("embedded_upsell_trigger", this.b), new Pair("error_code", this.c), new Pair("failure_type", this.d), new Pair("payment_method", null), new Pair("product_id", ""), new Pair("purchase_screen_type_plan", this.e), new Pair("transaction_date", ""), new Pair("transaction_id", ""), new Pair("user_id", this.f)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "error_code", linkedHashMap);
        }
        linkedHashMap.put("failure_type", new sz0(this.d));
        linkedHashMap.put("product_id", new sz0(""));
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("transaction_date", new sz0(""));
        linkedHashMap.put("transaction_id", new sz0(""));
        String str2 = this.f;
        if (str2 != null) {
            u.C(str2, "user_id", linkedHashMap);
        }
        c6jVar.x("Embedded_Purchase_Failed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h5a)) {
            return false;
        }
        h5a h5aVar = (h5a) obj;
        return this.a.equals(h5aVar.a) && this.b == h5aVar.b && Intrinsics.f(this.c, h5aVar.c) && this.d.equals(h5aVar.d) && this.e == h5aVar.e && Intrinsics.f(this.f, h5aVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iA = fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 29791, this.d);
        mq0 mq0Var = this.e;
        int iHashCode2 = (iA + (mq0Var == null ? 0 : mq0Var.hashCode())) * 29791;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmbeddedPurchaseFailedEvent(campaign_id=");
        sb.append(this.a);
        sb.append(", embedded_upsell_trigger=");
        sb.append(this.b);
        sb.append(", error_code=");
        rr4.B(sb, this.c, ", failure_type=", this.d, ", payment_method=null, product_id=, purchase_screen_type_plan=");
        sb.append(this.e);
        sb.append(", transaction_date=, transaction_id=, user_id=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
