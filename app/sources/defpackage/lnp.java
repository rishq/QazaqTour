package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lnp implements sy0, xa0 {
    public final wl0 a;
    public final String b;

    public lnp(wl0 wl0Var, String str) {
        wl0Var.getClass();
        str.getClass();
        this.a = wl0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("modal cta", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("park id", new sz0(this.b));
        gb0Var.b("park welcome modal tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkWelcomeModalTapped : ", sjk.e(new Pair("modal_cta", this.a), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lnp)) {
            return false;
        }
        lnp lnpVar = (lnp) obj;
        return this.a == lnpVar.a && Intrinsics.f(this.b, lnpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkWelcomeModalTappedEvent(modal_cta=" + this.a + ", park_id=" + this.b + ")";
    }
}
