package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dar implements sy0, xa0 {
    public final Boolean a;
    public final mq0 b;

    public dar(Boolean bool, mq0 mq0Var) {
        this.a = bool;
        this.b = mq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("free 7 day trial", new gc0(this.a.booleanValue()));
        mq0 mq0Var = this.b;
        if (mq0Var != null) {
            linkedHashMapW.put("purchase screen type plan", new sz0(mq0Var.getAnalyticsValue()));
        }
        gb0Var.b("pro upsell fun fact shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProUpsellFunFactShown : ", sjk.e(new Pair("is_free_7_day_trial", this.a), new Pair("purchase_screen_type_plan", this.b), new Pair("trigger", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dar)) {
            return false;
        }
        dar darVar = (dar) obj;
        return this.a.equals(darVar.a) && this.b == darVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mq0 mq0Var = this.b;
        return (iHashCode + (mq0Var == null ? 0 : mq0Var.hashCode())) * 31;
    }

    public final String toString() {
        return "ProUpsellFunFactShownEvent(is_free_7_day_trial=" + this.a + ", purchase_screen_type_plan=" + this.b + ", trigger=null)";
    }
}
