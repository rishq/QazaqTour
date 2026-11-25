package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cqr implements sy0, xa0, kk3, bzw {
    public final String a;
    public final mq0 b;
    public final String c;

    public cqr(String str, mq0 mq0Var, String str2) {
        str2.getClass();
        this.a = str;
        this.b = mq0Var;
        this.c = str2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("user_id", new sz0(this.c));
        ((xk3) ((wk3) s0fVar.c)).a("Purchase_Canceled", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("campaign id", new sz0(this.a));
        linkedHashMapW.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("user id", new sz0(this.c));
        gb0Var.b("purchase canceled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PurchaseCanceled : ", sjk.e(new Pair("campaign_id", this.a), new Pair("phase", "google_process_purchase"), new Pair("purchase_screen_type_plan", this.b), new Pair("upsell_trigger", null), new Pair("user_id", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("campaign_id", new sz0(this.a));
        linkedHashMap.put("phase", new sz0("google_process_purchase"));
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMap.put("purchase_screen_type_plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("user_id", new sz0(this.c));
        c6jVar.x("Purchase_Canceled", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cqr)) {
            return false;
        }
        cqr cqrVar = (cqr) obj;
        return this.a.equals(cqrVar.a) && this.b == cqrVar.b && Intrinsics.f(this.c, cqrVar.c);
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + 206832151) * 31;
        mq0 mq0Var = this.b;
        return this.c.hashCode() + ((iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchaseCanceledEvent(campaign_id=");
        sb.append(this.a);
        sb.append(", phase=google_process_purchase, purchase_screen_type_plan=");
        sb.append(this.b);
        sb.append(", upsell_trigger=null, user_id=");
        return u.p(sb, this.c, ")");
    }
}
