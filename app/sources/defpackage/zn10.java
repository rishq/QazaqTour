package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zn10 implements sy0, xa0 {
    public final cq0 a;
    public final mq0 b;
    public final Boolean c;
    public final mx0 d;

    public zn10(cq0 cq0Var, mq0 mq0Var, Boolean bool, mx0 mx0Var) {
        this.a = cq0Var;
        this.b = mq0Var;
        this.c = bool;
        this.d = mx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cq0 cq0Var = this.a;
        if (cq0Var != null) {
            linkedHashMapW.put("products available", new sz0(cq0Var.getAnalyticsValue()));
        }
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        Boolean bool = this.c;
        if (bool != null) {
            linkedHashMapW.put("session had offline period", new gc0(bool.booleanValue()));
        }
        mx0 mx0Var = this.d;
        if (mx0Var != null) {
            linkedHashMapW.put("trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        gb0Var.b("upsell shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("UpsellShown : ", sjk.e(new Pair("activity_mode", null), new Pair("plan_durations_available", null), new Pair("products_available", this.a), new Pair("purchase_screen_type_plan", this.b), new Pair("remote_image_fetch_requested", null), new Pair("remote_image_fetch_succeeded", null), new Pair("session_had_offline_period", this.c), new Pair("trail_id", null), new Pair("trigger", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn10)) {
            return false;
        }
        zn10 zn10Var = (zn10) obj;
        return this.a == zn10Var.a && this.b == zn10Var.b && Intrinsics.f(this.c, zn10Var.c) && this.d == zn10Var.d;
    }

    public final int hashCode() {
        cq0 cq0Var = this.a;
        int iHashCode = (cq0Var == null ? 0 : cq0Var.hashCode()) * 31;
        mq0 mq0Var = this.b;
        int iHashCode2 = (iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 29791;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 961;
        mx0 mx0Var = this.d;
        return iHashCode3 + (mx0Var != null ? mx0Var.hashCode() : 0);
    }

    public final String toString() {
        return "UpsellShownEvent(activity_mode=null, plan_durations_available=null, products_available=" + this.a + ", purchase_screen_type_plan=" + this.b + ", remote_image_fetch_requested=null, remote_image_fetch_succeeded=null, session_had_offline_period=" + this.c + ", trail_id=null, trigger=" + this.d + ")";
    }
}
