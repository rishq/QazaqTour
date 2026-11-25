package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rj10 implements sy0, xa0 {
    public final gh0 a;
    public final cq0 b;
    public final mq0 c;
    public final Boolean d;
    public final mx0 e;

    public rj10(gh0 gh0Var, cq0 cq0Var, mq0 mq0Var, Boolean bool, mx0 mx0Var) {
        gh0Var.getClass();
        mx0Var.getClass();
        this.a = gh0Var;
        this.b = cq0Var;
        this.c = mq0Var;
        this.d = bool;
        this.e = mx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("dismiss action", new sz0(this.a.getAnalyticsValue()));
        cq0 cq0Var = this.b;
        if (cq0Var != null) {
            linkedHashMapW.put("products available", new sz0(cq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.c;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        Boolean bool = this.d;
        if (bool != null) {
            linkedHashMapW.put("session had offline period", new gc0(bool.booleanValue()));
        }
        linkedHashMapW.put("trigger", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("upsell dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UpsellDismissed : ", sjk.e(new Pair("dismiss_action", this.a), new Pair("products_available", this.b), new Pair("purchase_screen_type_plan", this.c), new Pair("session_had_offline_period", this.d), new Pair("trigger", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj10)) {
            return false;
        }
        rj10 rj10Var = (rj10) obj;
        return this.a == rj10Var.a && this.b == rj10Var.b && this.c == rj10Var.c && Intrinsics.f(this.d, rj10Var.d) && this.e == rj10Var.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cq0 cq0Var = this.b;
        int iHashCode2 = (iHashCode + (cq0Var == null ? 0 : cq0Var.hashCode())) * 31;
        mq0 mq0Var = this.c;
        int iHashCode3 = (iHashCode2 + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31;
        Boolean bool = this.d;
        return this.e.hashCode() + ((iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "UpsellDismissedEvent(dismiss_action=" + this.a + ", products_available=" + this.b + ", purchase_screen_type_plan=" + this.c + ", session_had_offline_period=" + this.d + ", trigger=" + this.e + ")";
    }
}
