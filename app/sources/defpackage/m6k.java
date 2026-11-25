package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m6k implements sy0, xa0 {
    public final kl0 a;
    public final ml0 b;
    public final String c;

    public m6k(kl0 kl0Var, ml0 ml0Var, String str) {
        kl0Var.getClass();
        ml0Var.getClass();
        this.a = kl0Var;
        this.b = ml0Var;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("map overlay", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("map overlay drawer viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapOverlayDrawerViewed : ", sjk.e(new Pair("map_location", this.a), new Pair("map_overlay", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m6k)) {
            return false;
        }
        m6k m6kVar = (m6k) obj;
        return this.a == m6kVar.a && this.b == m6kVar.b && Intrinsics.f(this.c, m6kVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapOverlayDrawerViewedEvent(map_location=");
        sb.append(this.a);
        sb.append(", map_overlay=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return u.p(sb, this.c, ")");
    }
}
