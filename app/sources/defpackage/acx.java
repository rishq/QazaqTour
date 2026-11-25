package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class acx implements sy0, xa0 {
    public final Boolean a;
    public final Long b;
    public final ut0 c;
    public final wt0 d;

    public acx(Boolean bool, Long l, ut0 ut0Var, wt0 wt0Var) {
        this.a = bool;
        this.b = l;
        this.c = ut0Var;
        this.d = wt0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Boolean bool = this.a;
        if (bool != null) {
            linkedHashMapW.put("is claimed", new gc0(bool.booleanValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("streak length", new jz0(l.longValue()));
        }
        ut0 ut0Var = this.c;
        if (ut0Var != null) {
            linkedHashMapW.put("tapped element", new sz0(ut0Var.getAnalyticsValue()));
        }
        wt0 wt0Var = this.d;
        if (wt0Var != null) {
            linkedHashMapW.put("tile month type", new sz0(wt0Var.getAnalyticsValue()));
        }
        gb0Var.b("streak tile tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("StreakTileTapped : ", sjk.e(new Pair("is_claimed", this.a), new Pair("streak_length", this.b), new Pair("tapped_element", this.c), new Pair("tile_month_type", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acx)) {
            return false;
        }
        acx acxVar = (acx) obj;
        return Intrinsics.f(this.a, acxVar.a) && Intrinsics.f(this.b, acxVar.b) && this.c == acxVar.c && this.d == acxVar.d;
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        ut0 ut0Var = this.c;
        int iHashCode3 = (iHashCode2 + (ut0Var == null ? 0 : ut0Var.hashCode())) * 31;
        wt0 wt0Var = this.d;
        return iHashCode3 + (wt0Var != null ? wt0Var.hashCode() : 0);
    }

    public final String toString() {
        return "StreakTileTappedEvent(is_claimed=" + this.a + ", streak_length=" + this.b + ", tapped_element=" + this.c + ", tile_month_type=" + this.d + ")";
    }
}
