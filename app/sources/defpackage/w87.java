package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w87 implements sy0, xa0 {
    public final kg0 a;
    public final long b;
    public final boolean c;

    public w87(kg0 kg0Var, long j, boolean z) {
        kg0Var.getClass();
        this.a = kg0Var;
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("custom route details section", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("custom route id", new jz0(this.b));
        linkedHashMapW.put("owned by user", new gc0(this.c));
        gb0Var.b("custom route details section viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteDetailsSectionViewed : ", sjk.e(new Pair("custom_route_details_section", this.a), new Pair("custom_route_id", Long.valueOf(this.b)), new Pair("owned_by_user", Boolean.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w87)) {
            return false;
        }
        w87 w87Var = (w87) obj;
        return this.a == w87Var.a && this.b == w87Var.b && this.c == w87Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteDetailsSectionViewedEvent(custom_route_details_section=");
        sb.append(this.a);
        sb.append(", custom_route_id=");
        sb.append(this.b);
        return coi.m(sb, ", owned_by_user=", this.c, ")");
    }
}
