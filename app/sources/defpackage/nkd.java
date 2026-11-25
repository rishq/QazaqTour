package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nkd implements sy0, xa0 {
    public final Long a;
    public final si0 b;
    public final Long c;

    public nkd(Long l, si0 si0Var, Long l2) {
        si0Var.getClass();
        this.a = l;
        this.b = si0Var;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("source", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.c.longValue()));
        gb0Var.b("flyover replay button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FlyoverReplayButtonTapped : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("source", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkd)) {
            return false;
        }
        nkd nkdVar = (nkd) obj;
        return Intrinsics.f(this.a, nkdVar.a) && this.b == nkdVar.b && this.c.equals(nkdVar.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = l == null ? 0 : l.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlyoverReplayButtonTappedEvent(custom_route_id=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
