package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iro implements sy0, xa0, kk3 {
    public final gh0 a;
    public final String b;
    public final Long c;
    public final op0 d;
    public final qo0 e;
    public final up0 f;

    public iro(gh0 gh0Var, String str, Long l, op0 op0Var, qo0 qo0Var, up0 up0Var, int i) {
        str = (i & 2) != 0 ? null : str;
        l = (i & 4) != 0 ? null : l;
        op0Var = (i & 8) != 0 ? null : op0Var;
        qo0Var = (i & 16) != 0 ? null : qo0Var;
        up0Var = (i & 32) != 0 ? null : up0Var;
        this.a = gh0Var;
        this.b = str;
        this.c = l;
        this.d = op0Var;
        this.e = qo0Var;
        this.f = up0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gh0 gh0Var = this.a;
        if (gh0Var != null) {
            linkedHashMap.put("dismiss_action", new sz0(gh0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "osm_category", linkedHashMap);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("poi_id", new jz0(l.longValue()));
        }
        op0 op0Var = this.d;
        if (op0Var != null) {
            linkedHashMap.put("poi_location", new sz0(op0Var.getAnalyticsValue()));
        }
        qo0 qo0Var = this.e;
        if (qo0Var != null) {
            linkedHashMap.put("poi_source", new sz0(qo0Var.getAnalyticsValue()));
        }
        up0 up0Var = this.f;
        if (up0Var != null) {
            linkedHashMap.put("poi_type", new sz0(up0Var.getAnalyticsValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Poi_Drawer_Dismissed", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        gh0 gh0Var = this.a;
        if (gh0Var != null) {
            linkedHashMapW.put("dismiss action", new sz0(gh0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "osm category", linkedHashMapW);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("poi id", new jz0(l.longValue()));
        }
        op0 op0Var = this.d;
        if (op0Var != null) {
            linkedHashMapW.put("poi location", new sz0(op0Var.getAnalyticsValue()));
        }
        qo0 qo0Var = this.e;
        if (qo0Var != null) {
            linkedHashMapW.put("poi source", new sz0(qo0Var.getAnalyticsValue()));
        }
        up0 up0Var = this.f;
        if (up0Var != null) {
            linkedHashMapW.put("poi type", new sz0(up0Var.getAnalyticsValue()));
        }
        gb0Var.b("poi drawer dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("POIDrawerDismissed : ", sjk.e(new Pair("dismiss_action", this.a), new Pair("osm_category", this.b), new Pair("poi_id", this.c), new Pair("poi_location", this.d), new Pair("poi_source", this.e), new Pair("poi_type", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iro)) {
            return false;
        }
        iro iroVar = (iro) obj;
        return this.a == iroVar.a && Intrinsics.f(this.b, iroVar.b) && Intrinsics.f(this.c, iroVar.c) && this.d == iroVar.d && this.e == iroVar.e && this.f == iroVar.f;
    }

    public final int hashCode() {
        gh0 gh0Var = this.a;
        int iHashCode = (gh0Var == null ? 0 : gh0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        op0 op0Var = this.d;
        int iHashCode4 = (iHashCode3 + (op0Var == null ? 0 : op0Var.hashCode())) * 31;
        qo0 qo0Var = this.e;
        int iHashCode5 = (iHashCode4 + (qo0Var == null ? 0 : qo0Var.hashCode())) * 31;
        up0 up0Var = this.f;
        return iHashCode5 + (up0Var != null ? up0Var.hashCode() : 0);
    }

    public final String toString() {
        return "POIDrawerDismissedEvent(dismiss_action=" + this.a + ", osm_category=" + this.b + ", poi_id=" + this.c + ", poi_location=" + this.d + ", poi_source=" + this.e + ", poi_type=" + this.f + ")";
    }
}
