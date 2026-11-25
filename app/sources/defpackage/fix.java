package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fix implements sy0, xa0 {
    public final eu0 a;
    public final cu0 b;

    public fix(eu0 eu0Var, cu0 cu0Var) {
        eu0Var.getClass();
        cu0Var.getClass();
        this.a = eu0Var;
        this.b = cu0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("banner type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put(AdRevenueScheme.PLACEMENT, new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("subscription banner viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SubscriptionBannerViewed : ", sjk.e(new Pair("banner_type", this.a), new Pair(AdRevenueScheme.PLACEMENT, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fix)) {
            return false;
        }
        fix fixVar = (fix) obj;
        return this.a == fixVar.a && this.b == fixVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SubscriptionBannerViewedEvent(banner_type=" + this.a + ", placement=" + this.b + ")";
    }
}
