package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v3z implements sy0, xa0 {
    public final long a;
    public final kv0 b;
    public final mv0 c;

    public v3z(long j, kv0 kv0Var, mv0 mv0Var) {
        kv0Var.getClass();
        mv0Var.getClass();
        this.a = j;
        this.b = kv0Var;
        this.c = mv0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("duration", new jz0(this.a));
        linkedHashMapW.put(ggz.FEATURE, new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("tooltip location", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("tooltip dwell time", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TooltipDwellTime : ", sjk.e(new Pair("duration", Long.valueOf(this.a)), new Pair(ggz.FEATURE, this.b), new Pair("tooltip_location", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3z)) {
            return false;
        }
        v3z v3zVar = (v3z) obj;
        return this.a == v3zVar.a && this.b == v3zVar.b && this.c == v3zVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "TooltipDwellTimeEvent(duration=" + this.a + ", feature=" + this.b + ", tooltip_location=" + this.c + ")";
    }
}
