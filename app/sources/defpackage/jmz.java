package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jmz implements sy0, xa0 {
    public final long a;
    public final long b;

    public jmz(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("alert count", new jz0(this.a));
        linkedHashMapW.put("trail id", new jz0(this.b));
        gb0Var.b("trail details alerts viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsAlertsViewed : ", sjk.e(new Pair("alert_count", Long.valueOf(this.a)), new Pair("trail_id", Long.valueOf(this.b))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmz)) {
            return false;
        }
        jmz jmzVar = (jmz) obj;
        return this.a == jmzVar.a && this.b == jmzVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.a, "TrailDetailsAlertsViewedEvent(alert_count=", ", trail_id="), ")", this.b);
    }
}
