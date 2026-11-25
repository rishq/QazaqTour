package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d2t implements sy0, xa0 {
    public final yq0 a;
    public final eq0 b;
    public final wd0 c;

    public d2t(yq0 yq0Var, eq0 eq0Var, wd0 wd0Var) {
        wd0Var.getClass();
        this.a = yq0Var;
        this.b = eq0Var;
        this.c = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        yq0 yq0Var = this.a;
        if (yq0Var != null) {
            linkedHashMapW.put("cta tapped", new sz0(yq0Var.getAnalyticsValue()));
        }
        eq0 eq0Var = this.b;
        if (eq0Var != null) {
            linkedHashMapW.put("profile subscreen", new sz0(eq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("tab", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("renewal banner tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RenewalBannerTapped : ", sjk.e(new Pair("cta_tapped", this.a), new Pair("days_until_expiry", null), new Pair("member_tier", null), new Pair("profile_subscreen", this.b), new Pair("tab", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2t)) {
            return false;
        }
        d2t d2tVar = (d2t) obj;
        return this.a == d2tVar.a && this.b == d2tVar.b && this.c == d2tVar.c;
    }

    public final int hashCode() {
        yq0 yq0Var = this.a;
        int iHashCode = (yq0Var == null ? 0 : yq0Var.hashCode()) * 29791;
        eq0 eq0Var = this.b;
        return this.c.hashCode() + ((iHashCode + (eq0Var != null ? eq0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "RenewalBannerTappedEvent(cta_tapped=" + this.a + ", days_until_expiry=null, member_tier=null, profile_subscreen=" + this.b + ", tab=" + this.c + ")";
    }
}
