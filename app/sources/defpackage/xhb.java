package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xhb implements sy0, xa0 {
    public final double a;
    public final long b;
    public final long c;

    public xhb(double d, long j, long j2) {
        this.a = d;
        this.b = j;
        this.c = j2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("max position displayed", new jz0(0L));
        linkedHashMapW.put("total display time", new wc0(this.a));
        linkedHashMapW.put("total pan end events", new jz0(this.b));
        linkedHashMapW.put("total results returned", new jz0(this.c));
        gb0Var.b("explore map view exited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ExploreMapViewExited : ", sjk.e(new Pair("max_position_displayed", 0L), new Pair("total_display_time", Double.valueOf(this.a)), new Pair("total_pan_end_events", Long.valueOf(this.b)), new Pair("total_results_returned", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xhb)) {
            return false;
        }
        xhb xhbVar = (xhb) obj;
        return Double.compare(this.a, xhbVar.a) == 0 && this.b == xhbVar.b && this.c == xhbVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(jg3.a(this.a, Long.hashCode(0L) * 31, 31), 31, this.b);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("ExploreMapViewExitedEvent(max_position_displayed=0, total_display_time=", this.a, ", total_pan_end_events=");
        sbT.append(this.b);
        return hza.c(this.c, ", total_results_returned=", ")", sbT);
    }
}
