package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g5a implements sy0, xa0, kk3, bzw {
    public final String a;
    public final qh0 b;
    public final mq0 c;
    public final String d;

    public g5a(String str, qh0 qh0Var, mq0 mq0Var, String str2) {
        qh0Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = qh0Var;
        this.c = mq0Var;
        this.d = str2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMap.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("user_id", new sz0(this.d));
        ((xk3) ((wk3) s0fVar.c)).a("Embedded_Purchase_Canceled", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("embedded upsell trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("user id", new sz0(this.d));
        gb0Var.b("embedded purchase canceled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EmbeddedPurchaseCanceled : ", sjk.e(new Pair("campaign_id", this.a), new Pair("embedded_upsell_trigger", this.b), new Pair("phase", "google_process_purchase"), new Pair("purchase_screen_type_plan", this.c), new Pair("user_id", this.d)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMap.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("user_id", new sz0(this.d));
        c6jVar.x("Embedded_Purchase_Canceled", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5a)) {
            return false;
        }
        g5a g5aVar = (g5a) obj;
        return this.a.equals(g5aVar.a) && this.b == g5aVar.b && this.c == g5aVar.c && Intrinsics.f(this.d, g5aVar.d);
    }

    public final int hashCode() {
        int iHashCode = (((this.b.hashCode() + (this.a.hashCode() * 31)) * 31) + 206832151) * 31;
        mq0 mq0Var = this.c;
        return this.d.hashCode() + ((iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31);
    }

    public final String toString() {
        return "EmbeddedPurchaseCanceledEvent(campaign_id=" + this.a + ", embedded_upsell_trigger=" + this.b + ", phase=google_process_purchase, purchase_screen_type_plan=" + this.c + ", user_id=" + this.d + ")";
    }
}
