package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lyt implements sy0, xa0 {
    public final boolean a;
    public final long b;

    public lyt(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("refresh succeeded", new gc0(this.a));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("route card refresh tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RouteCardRefreshTapped : ", sjk.e(new Pair("refresh_succeeded", Boolean.valueOf(this.a)), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lyt)) {
            return false;
        }
        lyt lytVar = (lyt) obj;
        return this.a == lytVar.a && this.b == lytVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RouteCardRefreshTappedEvent(refresh_succeeded=" + this.a + ", trail_id=" + this.b + ")";
    }
}
