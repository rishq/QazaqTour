package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i5a implements sy0, xa0, w2d {
    public final String a;
    public final qh0 b;
    public final String c;
    public final mq0 d;
    public final String e;
    public final String f;
    public final String g;

    public i5a(String str, qh0 qh0Var, String str2, mq0 mq0Var, String str3, String str4, String str5) {
        qh0Var.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = qh0Var;
        this.c = str2;
        this.d = mq0Var;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMap.put("product_id", new sz0(this.c));
        mq0 mq0Var = this.d;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("transaction_date", new sz0(this.e));
        linkedHashMap.put("transaction_id", new sz0(this.f));
        linkedHashMap.put("user_id", new sz0(this.g));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Embedded_Purchase_Success", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("embedded upsell trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("product id", new sz0(this.c));
        mq0 mq0Var = this.d;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("transaction date", new sz0(this.e));
        linkedHashMapW.put("transaction id", new sz0(this.f));
        linkedHashMapW.put("user id", new sz0(this.g));
        gb0Var.b("embedded purchase success", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EmbeddedPurchaseSuccess : ", sjk.e(new Pair("campaign_id", this.a), new Pair("embedded_upsell_trigger", this.b), new Pair("payment_method", null), new Pair("product_id", this.c), new Pair("purchase_screen_type", null), new Pair("purchase_screen_type_plan", this.d), new Pair("transaction_date", this.e), new Pair("transaction_id", this.f), new Pair("user_id", this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5a)) {
            return false;
        }
        i5a i5aVar = (i5a) obj;
        return this.a.equals(i5aVar.a) && this.b == i5aVar.b && Intrinsics.f(this.c, i5aVar.c) && this.d == i5aVar.d && Intrinsics.f(this.e, i5aVar.e) && this.f.equals(i5aVar.f) && Intrinsics.f(this.g, i5aVar.g);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 961, 961, this.c);
        mq0 mq0Var = this.d;
        return this.g.hashCode() + fbu.a(fbu.a((iA + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmbeddedPurchaseSuccessEvent(campaign_id=");
        sb.append(this.a);
        sb.append(", embedded_upsell_trigger=");
        sb.append(this.b);
        sb.append(", payment_method=null, product_id=");
        sb.append(this.c);
        sb.append(", purchase_screen_type=null, purchase_screen_type_plan=");
        sb.append(this.d);
        sb.append(", transaction_date=");
        rr4.B(sb, this.e, ", transaction_id=", this.f, ", user_id=");
        return u.p(sb, this.g, ")");
    }
}
