package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w500 implements sy0, xa0 {
    public final long a;
    public final yx0 b;

    public w500(long j, yx0 yx0Var) {
        yx0Var.getClass();
        this.a = j;
        this.b = yx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("trail id", new jz0(this.a));
        linkedHashMapW.put("visitation month selected", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("trail details visitation month selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsVisitationMonthSelected : ", sjk.e(new Pair("trail_id", Long.valueOf(this.a)), new Pair("visitation_month_selected", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w500)) {
            return false;
        }
        w500 w500Var = (w500) obj;
        return this.a == w500Var.a && this.b == w500Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TrailDetailsVisitationMonthSelectedEvent(trail_id=" + this.a + ", visitation_month_selected=" + this.b + ")";
    }
}
