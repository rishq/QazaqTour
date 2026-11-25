package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dbp implements sy0, xa0, w2d {
    public final Double a;
    public final double b;
    public final al0 c;
    public final String d;
    public final qn0 e;
    public final String f;
    public final String g;

    public dbp(Double d, double d2, al0 al0Var, String str, qn0 qn0Var, String str2, String str3) {
        str2.getClass();
        str3.getClass();
        this.a = d;
        this.b = d2;
        this.c = al0Var;
        this.d = str;
        this.e = qn0Var;
        this.f = str2;
        this.g = str3;
    }

    @Override // defpackage.w2d
    public final void a(un8 un8Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Double d = this.a;
        if (d != null) {
            linkedHashMap.put("actual_download_size", new wc0(d.doubleValue()));
        }
        linkedHashMap.put("duration", new wc0(this.b));
        al0 al0Var = this.c;
        if (al0Var != null) {
            linkedHashMap.put("map_base_layer", new sz0(al0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "network_subtype", linkedHashMap);
        }
        qn0 qn0Var = this.e;
        if (qn0Var != null) {
            linkedHashMap.put("network_type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("park_download_attempt_id", new sz0(this.f));
        linkedHashMap.put(mcp.ParkIdAttributeKey, new sz0(this.g));
        linkedHashMap.put("amplitude_event", new gc0(true));
        un8Var.B("Park_Download_Package_Succeeded", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("actual download size", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("duration", new wc0(this.b));
        al0 al0Var = this.c;
        if (al0Var != null) {
            linkedHashMapW.put("map base layer", new sz0(al0Var.getAnalyticsValue()));
        }
        String str = this.d;
        if (str != null) {
            u.C(str, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.e;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("park download attempt id", new sz0(this.f));
        linkedHashMapW.put("park id", new sz0(this.g));
        gb0Var.b("park download package succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkDownloadPackageSucceeded : ", sjk.e(new Pair("actual_download_size", this.a), new Pair("attempts", null), new Pair("duration", Double.valueOf(this.b)), new Pair("is_retry", null), new Pair("map_base_layer", this.c), new Pair("network_subtype", this.d), new Pair("network_type", this.e), new Pair("park_download_attempt_id", this.f), new Pair(mcp.ParkIdAttributeKey, this.g)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dbp)) {
            return false;
        }
        dbp dbpVar = (dbp) obj;
        return Intrinsics.f(this.a, dbpVar.a) && Double.compare(this.b, dbpVar.b) == 0 && this.c == dbpVar.c && Intrinsics.f(this.d, dbpVar.d) && this.e == dbpVar.e && Intrinsics.f(this.f, dbpVar.f) && Intrinsics.f(this.g, dbpVar.g);
    }

    public final int hashCode() {
        Double d = this.a;
        int iA = jg3.a(this.b, (d == null ? 0 : d.hashCode()) * 961, 961);
        al0 al0Var = this.c;
        int iHashCode = (iA + (al0Var == null ? 0 : al0Var.hashCode())) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        qn0 qn0Var = this.e;
        return this.g.hashCode() + fbu.a((iHashCode2 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParkDownloadPackageSucceededEvent(actual_download_size=");
        sb.append(this.a);
        sb.append(", attempts=null, duration=");
        sb.append(this.b);
        sb.append(", is_retry=null, map_base_layer=");
        sb.append(this.c);
        sb.append(", network_subtype=");
        sb.append(this.d);
        sb.append(", network_type=");
        sb.append(this.e);
        sb.append(", park_download_attempt_id=");
        sb.append(this.f);
        return u.q(sb, ", park_id=", this.g, ")");
    }
}
