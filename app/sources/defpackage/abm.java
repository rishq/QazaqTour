package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class abm implements sy0, xa0 {
    public final em0 a;
    public final gm0 b;
    public final boolean c;
    public final Long d;
    public final Long e;

    public abm(em0 em0Var, gm0 gm0Var, boolean z, Long l, Long l2) {
        em0Var.getClass();
        gm0Var.getClass();
        this.a = em0Var;
        this.b = gm0Var;
        this.c = z;
        this.d = l;
        this.e = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("direction screen type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("is recording", new gc0(this.c));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("navigator directions screen action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorDirectionsScreenActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("direction_screen_type", this.b), new Pair("is_recording", Boolean.valueOf(this.c)), new Pair("map_id", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof abm)) {
            return false;
        }
        abm abmVar = (abm) obj;
        return this.a == abmVar.a && this.b == abmVar.b && this.c == abmVar.c && Intrinsics.f(this.d, abmVar.d) && Intrinsics.f(this.e, abmVar.e);
    }

    public final int hashCode() {
        int iB = jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        Long l = this.d;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorDirectionsScreenActionTakenEvent(action_taken=");
        sb.append(this.a);
        sb.append(", direction_screen_type=");
        sb.append(this.b);
        sb.append(", is_recording=");
        sb.append(this.c);
        sb.append(", map_id=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
