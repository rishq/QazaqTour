package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g8x implements sy0, xa0, bzw {
    public final boolean a;
    public final String b;
    public final st0 c;

    public g8x(boolean z, String str, st0 st0Var) {
        this.a = z;
        this.b = str;
        this.c = st0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("owned by user", new gc0(this.a));
        String str = this.b;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        st0 st0Var = this.c;
        if (st0Var != null) {
            linkedHashMapW.put("screen type", new sz0(st0Var.getAnalyticsValue()));
        }
        gb0Var.b("stats viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("StatsViewed : ", sjk.e(new Pair("owned_by_user", Boolean.valueOf(this.a)), new Pair("owner_id", this.b), new Pair("screen_type", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("owned_by_user", new gc0(this.a));
        String str = this.b;
        if (str != null) {
            u.C(str, "owner_id", linkedHashMap);
        }
        st0 st0Var = this.c;
        if (st0Var != null) {
            linkedHashMap.put("screen_type", new sz0(st0Var.getAnalyticsValue()));
        }
        c6jVar.x("Stats_View", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g8x)) {
            return false;
        }
        g8x g8xVar = (g8x) obj;
        return this.a == g8xVar.a && Intrinsics.f(this.b, g8xVar.b) && this.c == g8xVar.c;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        st0 st0Var = this.c;
        return iHashCode2 + (st0Var != null ? st0Var.hashCode() : 0);
    }

    public final String toString() {
        return "StatsViewedEvent(owned_by_user=" + this.a + ", owner_id=" + this.b + ", screen_type=" + this.c + ")";
    }
}
