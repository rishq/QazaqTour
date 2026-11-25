package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u77 implements sy0, xa0 {
    public final long a;
    public final qd0 b;
    public final boolean c;

    public u77(long j, qd0 qd0Var, boolean z) {
        qd0Var.getClass();
        this.a = j;
        this.b = qd0Var;
        this.c = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("custom route id", new jz0(this.a));
        linkedHashMapW.put("entry point", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.c));
        gb0Var.b("custom route details entered", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteDetailsEntered : ", sjk.e(new Pair("custom_route_id", Long.valueOf(this.a)), new Pair("entry_point", this.b), new Pair("owned_by_user", Boolean.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u77)) {
            return false;
        }
        u77 u77Var = (u77) obj;
        return this.a == u77Var.a && this.b == u77Var.b && this.c == u77Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteDetailsEnteredEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        return coi.m(sb, ", owned_by_user=", this.c, ")");
    }
}
