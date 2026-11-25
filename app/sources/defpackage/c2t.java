package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c2t implements sy0, xa0 {
    public final Long a;
    public final aq0 b;
    public final eq0 c;
    public final wd0 d;

    public c2t(Long l, aq0 aq0Var, eq0 eq0Var, wd0 wd0Var) {
        eq0Var.getClass();
        wd0Var.getClass();
        this.a = l;
        this.b = aq0Var;
        this.c = eq0Var;
        this.d = wd0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("days until expiry", new jz0(l.longValue()));
        }
        aq0 aq0Var = this.b;
        if (aq0Var != null) {
            linkedHashMapW.put("member tier", new sz0(aq0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("profile subscreen", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("tab", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("renewal banner dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RenewalBannerDismissed : ", sjk.e(new Pair("days_until_expiry", this.a), new Pair("member_tier", this.b), new Pair("profile_subscreen", this.c), new Pair("tab", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2t)) {
            return false;
        }
        c2t c2tVar = (c2t) obj;
        return Intrinsics.f(this.a, c2tVar.a) && this.b == c2tVar.b && this.c == c2tVar.c && this.d == c2tVar.d;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        aq0 aq0Var = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (aq0Var != null ? aq0Var.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "RenewalBannerDismissedEvent(days_until_expiry=" + this.a + ", member_tier=" + this.b + ", profile_subscreen=" + this.c + ", tab=" + this.d + ")";
    }
}
