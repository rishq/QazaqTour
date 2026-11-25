package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c7m implements sy0, xa0 {
    public final long a;
    public final long b;

    public c7m(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num climbs on trail", new jz0(this.a));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("navigator climb pill cancelled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorClimbPillCancelled : ", sjk.e(new Pair("num_climbs_on_trail", Long.valueOf(this.a)), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7m)) {
            return false;
        }
        c7m c7mVar = (c7m) obj;
        return this.a == c7mVar.a && this.b == c7mVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "NavigatorClimbPillCancelledEvent(num_climbs_on_trail=", ", trail_id="), ")", this.b);
    }
}
