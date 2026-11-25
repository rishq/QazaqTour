package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iyz implements sy0, xa0 {
    public final boolean a;
    public final hyz b;
    public final Boolean c;
    public final long d;

    public iyz(boolean z, hyz hyzVar, Boolean bool, long j) {
        this.a = z;
        this.b = hyzVar;
        this.c = bool;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is peak", new gc0(this.a));
        linkedHashMapW.put("permit availability shown", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("reminder set shown", new gc0(this.c.booleanValue()));
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("trail details permit info viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsPermitInfoViewed : ", sjk.e(new Pair("is_peak", Boolean.valueOf(this.a)), new Pair("permit_availability_shown", this.b), new Pair("reminder_set_shown", this.c), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iyz)) {
            return false;
        }
        iyz iyzVar = (iyz) obj;
        return this.a == iyzVar.a && this.b == iyzVar.b && this.c.equals(iyzVar.c) && this.d == iyzVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + cy3.c(this.c, (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "TrailDetailsPermitInfoViewedEvent(is_peak=" + this.a + ", permit_availability_shown=" + this.b + ", reminder_set_shown=" + this.c + ", trail_id=" + this.d + ")";
    }
}
