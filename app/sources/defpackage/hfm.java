package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hfm implements sy0, xa0 {
    public final om0 a;
    public final Long b;

    public hfm(om0 om0Var, Long l) {
        this.a = om0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        om0 om0Var = this.a;
        if (om0Var != null) {
            linkedHashMapW.put("action taken", new sz0(om0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(true));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("navigator free iam action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorFreeIAMActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("route_loaded", Boolean.TRUE), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hfm)) {
            return false;
        }
        hfm hfmVar = (hfm) obj;
        if (this.a != hfmVar.a) {
            return false;
        }
        Object obj2 = Boolean.TRUE;
        return obj2.equals(obj2) && Intrinsics.f(this.b, hfmVar.b);
    }

    public final int hashCode() {
        om0 om0Var = this.a;
        int iC = cy3.c(Boolean.TRUE, (om0Var == null ? 0 : om0Var.hashCode()) * 31, 31);
        Long l = this.b;
        return iC + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = Boolean.TRUE;
        StringBuilder sb = new StringBuilder("NavigatorFreeIAMActionTakenEvent(action_taken=");
        sb.append(this.a);
        sb.append(", route_loaded=");
        sb.append(bool);
        sb.append(", trail_id=");
        return h18.m(sb, this.b, ")");
    }
}
