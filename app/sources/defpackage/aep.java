package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aep implements sy0, xa0 {
    public final yr0 a;
    public final Long b;

    public aep(yr0 yr0Var, Long l, int i) {
        yr0Var = (i & 1) != 0 ? null : yr0Var;
        l = (i & 2) != 0 ? null : l;
        this.a = yr0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        yr0 yr0Var = this.a;
        if (yr0Var != null) {
            linkedHashMapW.put("location", new sz0(yr0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        gb0Var.b("park get pass tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkGetPassTapped : ", sjk.e(new Pair("location", this.a), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aep)) {
            return false;
        }
        aep aepVar = (aep) obj;
        return this.a == aepVar.a && Intrinsics.f(this.b, aepVar.b);
    }

    public final int hashCode() {
        yr0 yr0Var = this.a;
        int iHashCode = (yr0Var == null ? 0 : yr0Var.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ParkGetPassTappedEvent(location=" + this.a + ", park_id=" + this.b + ")";
    }
}
