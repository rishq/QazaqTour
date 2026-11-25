package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uo implements sy0, xa0 {
    public final gd0 a;

    public uo(gd0 gd0Var) {
        gd0Var.getClass();
        this.a = gd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("ad served", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AdServed : ", sjk.e(new Pair(AdRevenueScheme.AD_TYPE, null), new Pair("adunitpath", null), new Pair("advertiser", null), new Pair("advertiser_id", null), new Pair("full_page_ad_count", null), new Pair("location", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uo) && this.a == ((uo) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AdServedEvent(ad_type=null, adunitpath=null, advertiser=null, advertiser_id=null, full_page_ad_count=null, location=" + this.a + ")";
    }
}
