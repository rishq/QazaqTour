package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tfn implements sy0, xa0 {
    public final String a;
    public final co0 b;
    public final Double c;
    public final Double d;
    public final String e;
    public final op0 f;

    public tfn(String str, co0 co0Var, Double d, Double d2, String str2, op0 op0Var) {
        co0Var.getClass();
        this.a = str;
        this.b = co0Var;
        this.c = d;
        this.d = d2;
        this.e = str2;
        this.f = op0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "osm category", linkedHashMapW);
        }
        linkedHashMapW.put("osm cta", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("osm lat", new wc0(this.c.doubleValue()));
        linkedHashMapW.put("osm lng", new wc0(this.d.doubleValue()));
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "osm name", linkedHashMapW);
        }
        op0 op0Var = this.f;
        if (op0Var != null) {
            linkedHashMapW.put("poi location", new sz0(op0Var.getAnalyticsValue()));
        }
        gb0Var.b("osm cta clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OSMCTAClicked : ", sjk.e(new Pair("osm_category", this.a), new Pair("osm_cta", this.b), new Pair("osm_lat", this.c), new Pair("osm_lng", this.d), new Pair("osm_name", this.e), new Pair("poi_location", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tfn)) {
            return false;
        }
        tfn tfnVar = (tfn) obj;
        return Intrinsics.f(this.a, tfnVar.a) && this.b == tfnVar.b && this.c.equals(tfnVar.c) && this.d.equals(tfnVar.d) && Intrinsics.f(this.e, tfnVar.e) && this.f == tfnVar.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        op0 op0Var = this.f;
        return iHashCode2 + (op0Var != null ? op0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OSMCTAClickedEvent(osm_category=");
        sb.append(this.a);
        sb.append(", osm_cta=");
        sb.append(this.b);
        sb.append(", osm_lat=");
        phd.n(sb, this.c, ", osm_lng=", this.d, ", osm_name=");
        sb.append(this.e);
        sb.append(", poi_location=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
