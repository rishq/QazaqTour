package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vqf implements sy0, xa0 {
    public final Long a;
    public final ae0 b;
    public final Long c;

    public vqf(ae0 ae0Var, Long l, Long l2) {
        this.a = l;
        this.b = ae0Var;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        ae0 ae0Var = this.b;
        if (ae0Var != null) {
            linkedHashMapW.put("entry point", new sz0(ae0Var.getAnalyticsValue()));
        }
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event create started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventCreateStarted : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("entry_point", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vqf)) {
            return false;
        }
        vqf vqfVar = (vqf) obj;
        return Intrinsics.f(this.a, vqfVar.a) && this.b == vqfVar.b && Intrinsics.f(this.c, vqfVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        ae0 ae0Var = this.b;
        int iHashCode2 = (iHashCode + (ae0Var == null ? 0 : ae0Var.hashCode())) * 31;
        Long l2 = this.c;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HikeEventCreateStartedEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", entry_point=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
