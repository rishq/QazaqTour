package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ic4 implements sy0, xa0 {
    public final Long a;
    public final Long b;

    public ic4(Long l, Long l2, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        this.a = l;
        this.b = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("park id", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("cell coverage drawer dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CellCoverageDrawerDismissed : ", sjk.e(new Pair(mcp.ParkIdAttributeKey, this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ic4)) {
            return false;
        }
        ic4 ic4Var = (ic4) obj;
        return Intrinsics.f(this.a, ic4Var.a) && Intrinsics.f(this.b, ic4Var.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "CellCoverageDrawerDismissedEvent(park_id=" + this.a + ", trail_id=" + this.b + ")";
    }
}
