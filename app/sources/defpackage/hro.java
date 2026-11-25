package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hro implements sy0, xa0, bzw {
    public final Double a;
    public final kp0 b;
    public final Long c;
    public final op0 d;
    public final String e;

    public hro(Double d, kp0 kp0Var, Long l, op0 op0Var, String str) {
        this.a = d;
        this.b = kp0Var;
        this.c = l;
        this.d = op0Var;
        this.e = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("distance from poi in miles", new wc0(this.a.doubleValue()));
        kp0 kp0Var = this.b;
        if (kp0Var != null) {
            linkedHashMapW.put("poi detailed location", new sz0(kp0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("poi id", new jz0(this.c.longValue()));
        op0 op0Var = this.d;
        if (op0Var != null) {
            linkedHashMapW.put("poi location", new sz0(op0Var.getAnalyticsValue()));
        }
        String str = this.e;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("poi alert shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("POIAlertShown : ", sjk.e(new Pair("distance_from_poi_in_miles", this.a), new Pair("lat", null), new Pair("lng", null), new Pair("map_base_layer", null), new Pair("map_overlay", null), new Pair("poi_detailed_location", this.b), new Pair("poi_id", this.c), new Pair("poi_location", this.d), new Pair("poi_type", null), new Pair("trail_id", this.e)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("distance_from_poi_in_miles", new wc0(this.a.doubleValue()));
        kp0 kp0Var = this.b;
        if (kp0Var != null) {
            linkedHashMap.put("poi_detailed_location", new sz0(kp0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("poi_id", new jz0(this.c.longValue()));
        op0 op0Var = this.d;
        if (op0Var != null) {
            linkedHashMap.put("poi_location", new sz0(op0Var.getAnalyticsValue()));
        }
        String str = this.e;
        if (str != null) {
            u.C(str, "trail_id", linkedHashMap);
        }
        c6jVar.x("Poi_Alert_Shown", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hro)) {
            return false;
        }
        hro hroVar = (hro) obj;
        return this.a.equals(hroVar.a) && this.b == hroVar.b && this.c.equals(hroVar.c) && this.d == hroVar.d && Intrinsics.f(this.e, hroVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 28629151;
        kp0 kp0Var = this.b;
        int iE = coi.e(this.c, (iHashCode + (kp0Var == null ? 0 : kp0Var.hashCode())) * 31, 31);
        op0 op0Var = this.d;
        int iHashCode2 = (iE + (op0Var == null ? 0 : op0Var.hashCode())) * 961;
        String str = this.e;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("POIAlertShownEvent(distance_from_poi_in_miles=");
        sb.append(this.a);
        sb.append(", lat=null, lng=null, map_base_layer=null, map_overlay=null, poi_detailed_location=");
        sb.append(this.b);
        sb.append(", poi_id=");
        sb.append(this.c);
        sb.append(", poi_location=");
        sb.append(this.d);
        sb.append(", poi_type=null, trail_id=");
        return u.p(sb, this.e, ")");
    }
}
