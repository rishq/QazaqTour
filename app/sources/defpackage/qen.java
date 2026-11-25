package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qen implements sy0, xa0 {
    public final yn0 a;
    public final ao0 b;
    public final Long c;

    public qen(yn0 yn0Var, ao0 ao0Var, Long l, int i) {
        l = (i & 8) != 0 ? null : l;
        yn0Var.getClass();
        ao0Var.getClass();
        this.a = yn0Var;
        this.b = ao0Var;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("null location", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("null state", new sz0(this.b.getAnalyticsValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("null state viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NullStateViewed : ", sjk.e(new Pair("custom_route_id", null), new Pair("null_location", this.a), new Pair("null_state", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qen)) {
            return false;
        }
        qen qenVar = (qen) obj;
        return this.a == qenVar.a && this.b == qenVar.b && Intrinsics.f(this.c, qenVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NullStateViewedEvent(custom_route_id=null, null_location=");
        sb.append(this.a);
        sb.append(", null_state=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
