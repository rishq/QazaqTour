package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bbm implements sy0, xa0, kk3, bzw {
    public final gm0 a;
    public final boolean b;
    public final Long c;
    public final Long d;

    public bbm(gm0 gm0Var, boolean z, Long l, Long l2) {
        gm0Var.getClass();
        this.a = gm0Var;
        this.b = z;
        this.c = l;
        this.d = l2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("direction_screen_type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("is_recording", new gc0(this.b));
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("map_id", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMap.put("trail_id", new jz0(l2.longValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Navigator_Directions_Screen_Viewed", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("direction screen type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("is recording", new gc0(this.b));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("navigator directions screen viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorDirectionsScreenViewed : ", sjk.e(new Pair("direction_screen_type", this.a), new Pair("is_recording", Boolean.valueOf(this.b)), new Pair("map_id", this.c), new Pair("trail_id", this.d)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("direction_screen_type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("is_recording", new gc0(this.b));
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("map_id", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMap.put("trail_id", new jz0(l2.longValue()));
        }
        c6jVar.x("Navigator_Directions_Screen_Viewed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bbm)) {
            return false;
        }
        bbm bbmVar = (bbm) obj;
        return this.a == bbmVar.a && this.b == bbmVar.b && Intrinsics.f(this.c, bbmVar.c) && Intrinsics.f(this.d, bbmVar.d);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        int iHashCode = (iB + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorDirectionsScreenViewedEvent(direction_screen_type=" + this.a + ", is_recording=" + this.b + ", map_id=" + this.c + ", trail_id=" + this.d + ")";
    }
}
