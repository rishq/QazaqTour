package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ifm implements sy0, xa0 {
    public final Boolean a;
    public final Boolean b;
    public final Long c;

    public ifm(Boolean bool, Long l, int i) {
        Boolean bool2 = (i & 1) != 0 ? null : Boolean.TRUE;
        l = (i & 4) != 0 ? null : l;
        this.a = bool2;
        this.b = bool;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Boolean bool = this.a;
        if (bool != null) {
            linkedHashMapW.put("prompted by following route", new gc0(bool.booleanValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(this.b.booleanValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("navigator free iam shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorFreeIAMShown : ", sjk.e(new Pair("prompted_by_following_route", this.a), new Pair("route_loaded", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ifm)) {
            return false;
        }
        ifm ifmVar = (ifm) obj;
        return Intrinsics.f(this.a, ifmVar.a) && this.b.equals(ifmVar.b) && Intrinsics.f(this.c, ifmVar.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iC = cy3.c(this.b, (bool == null ? 0 : bool.hashCode()) * 31, 31);
        Long l = this.c;
        return iC + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorFreeIAMShownEvent(prompted_by_following_route=");
        sb.append(this.a);
        sb.append(", route_loaded=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
