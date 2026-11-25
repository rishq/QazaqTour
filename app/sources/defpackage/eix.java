package defpackage;

import com.appsflyer.AdRevenueScheme;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eix implements sy0, xa0 {
    public final au0 a;
    public final eu0 b;
    public final cu0 c;

    public eix(au0 au0Var, eu0 eu0Var, cu0 cu0Var) {
        au0Var.getClass();
        eu0Var.getClass();
        cu0Var.getClass();
        this.a = au0Var;
        this.b = eu0Var;
        this.c = cu0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("banner type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put(AdRevenueScheme.PLACEMENT, new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("subscription banner action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("SubscriptionBannerActionTaken : ", sjk.e(new Pair("action", this.a), new Pair("banner_type", this.b), new Pair(AdRevenueScheme.PLACEMENT, this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eix)) {
            return false;
        }
        eix eixVar = (eix) obj;
        return this.a == eixVar.a && this.b == eixVar.b && this.c == eixVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SubscriptionBannerActionTakenEvent(action=" + this.a + ", banner_type=" + this.b + ", placement=" + this.c + ")";
    }
}
