package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z9r implements sy0, xa0 {
    public final mo0 a;
    public final Long b;

    public z9r(mo0 mo0Var, Long l) {
        this.a = mo0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mo0 mo0Var = this.a;
        if (mo0Var != null) {
            linkedHashMapW.put("onboarding feature", new sz0(mo0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("page number", new jz0(this.b.longValue()));
        gb0Var.b("pro onboarding profile individual page viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProOnboardingProfileIndividualPageViewed : ", sjk.e(new Pair("onboarding_feature", this.a), new Pair("page_number", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z9r)) {
            return false;
        }
        z9r z9rVar = (z9r) obj;
        return this.a == z9rVar.a && this.b.equals(z9rVar.b);
    }

    public final int hashCode() {
        mo0 mo0Var = this.a;
        return this.b.hashCode() + ((mo0Var == null ? 0 : mo0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "ProOnboardingProfileIndividualPageViewedEvent(onboarding_feature=" + this.a + ", page_number=" + this.b + ")";
    }
}
