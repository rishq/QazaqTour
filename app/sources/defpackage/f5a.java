package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f5a implements sy0, xa0, kk3, bzw {
    public final String a;
    public final qh0 b;
    public final String c;
    public final aq0 d;
    public final mq0 e;

    public f5a(String str, qh0 qh0Var, String str2, aq0 aq0Var, mq0 mq0Var) {
        qh0Var.getClass();
        this.a = str;
        this.b = qh0Var;
        this.c = str2;
        this.d = aq0Var;
        this.e = mq0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "product", linkedHashMap);
        }
        aq0 aq0Var = this.d;
        if (aq0Var != null) {
            linkedHashMap.put("product_type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Embedded_Purchase_Button_Tapped", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("embedded upsell trigger", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "product", linkedHashMapW);
        }
        aq0 aq0Var = this.d;
        if (aq0Var != null) {
            linkedHashMapW.put("product type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        gb0Var.b("embedded purchase button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EmbeddedPurchaseButtonTapped : ", sjk.e(new Pair("action_type", null), new Pair("campaign_id", this.a), new Pair("embedded_upsell_trigger", this.b), new Pair("product", this.c), new Pair("product_type", this.d), new Pair("purchase_screen_type_plan", this.e)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "product", linkedHashMap);
        }
        aq0 aq0Var = this.d;
        if (aq0Var != null) {
            linkedHashMap.put("product_type", new sz0(aq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.e;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        c6jVar.x("Embedded_Purchase_Button_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5a)) {
            return false;
        }
        f5a f5aVar = (f5a) obj;
        return this.a.equals(f5aVar.a) && this.b == f5aVar.b && Intrinsics.f(this.c, f5aVar.c) && this.d == f5aVar.d && this.e == f5aVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        aq0 aq0Var = this.d;
        int iHashCode3 = (iHashCode2 + (aq0Var == null ? 0 : aq0Var.hashCode())) * 31;
        mq0 mq0Var = this.e;
        return iHashCode3 + (mq0Var != null ? mq0Var.hashCode() : 0);
    }

    public final String toString() {
        return "EmbeddedPurchaseButtonTappedEvent(action_type=null, campaign_id=" + this.a + ", embedded_upsell_trigger=" + this.b + ", product=" + this.c + ", product_type=" + this.d + ", purchase_screen_type_plan=" + this.e + ")";
    }
}
