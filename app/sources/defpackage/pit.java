package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pit implements sy0, xa0, kk3 {
    public final String a;
    public final kr0 b;
    public final Long c;

    public pit(String str, kr0 kr0Var, Long l, int i) {
        l = (i & 16) != 0 ? null : l;
        this.a = str;
        this.b = kr0Var;
        this.c = l;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        if (str != null) {
            u.C(str, "activity_client_id", linkedHashMap);
        }
        kr0 kr0Var = this.b;
        if (kr0Var != null) {
            linkedHashMap.put("screen_index", new sz0(kr0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("trail_id", new jz0(l.longValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Review_Flow_Drawer_Dismissed", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity client id", linkedHashMapW);
        }
        kr0 kr0Var = this.b;
        if (kr0Var != null) {
            linkedHashMapW.put("screen index", new sz0(kr0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review flow drawer dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowDrawerDismissed : ", sjk.e(new Pair("abandoned_fields", null), new Pair("activity_client_id", this.a), new Pair("is_verified_route", null), new Pair("screen_index", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pit)) {
            return false;
        }
        pit pitVar = (pit) obj;
        return Intrinsics.f(this.a, pitVar.a) && this.b == pitVar.b && Intrinsics.f(this.c, pitVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 961;
        kr0 kr0Var = this.b;
        int iHashCode2 = (iHashCode + (kr0Var == null ? 0 : kr0Var.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowDrawerDismissedEvent(abandoned_fields=null, activity_client_id=");
        sb.append(this.a);
        sb.append(", is_verified_route=null, screen_index=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
