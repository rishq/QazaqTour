package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class woz implements sy0, xa0 {
    public final cw0 a;
    public final Long b;

    public woz(cw0 cw0Var, Long l) {
        this.a = cw0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cw0 cw0Var = this.a;
        if (cw0Var != null) {
            linkedHashMapW.put("days in advance", new sz0(cw0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.b.longValue()));
        gb0Var.b("trail details date selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsDateSelected : ", sjk.e(new Pair("days_in_advance", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof woz)) {
            return false;
        }
        woz wozVar = (woz) obj;
        return this.a == wozVar.a && this.b.equals(wozVar.b);
    }

    public final int hashCode() {
        cw0 cw0Var = this.a;
        return this.b.hashCode() + ((cw0Var == null ? 0 : cw0Var.hashCode()) * 31);
    }

    public final String toString() {
        return "TrailDetailsDateSelectedEvent(days_in_advance=" + this.a + ", trail_id=" + this.b + ")";
    }
}
