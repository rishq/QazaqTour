package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k1k implements sy0, xa0 {
    public final Double a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public k1k(Double d, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        this.a = d;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Double d = this.a;
        if (d != null) {
            linkedHashMapW.put("duration", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("error details", new sz0(this.b));
        linkedHashMapW.put("error name", new sz0(this.c));
        String str = this.d;
        if (str != null) {
            u.C(str, "map download attempt id", linkedHashMapW);
        }
        String str2 = this.e;
        if (str2 != null) {
            u.C(str2, "map download id", linkedHashMapW);
        }
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "map id", linkedHashMapW);
        }
        String str4 = this.g;
        if (str4 != null) {
            u.C(str4, "map layer id", linkedHashMapW);
        }
        linkedHashMapW.put("source", new sz0(this.h));
        gb0Var.b("map layer download unexpected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapLayerDownloadUnexpected : ", sjk.e(new Pair("duration", this.a), new Pair("error_details", this.b), new Pair("error_name", this.c), new Pair("map_download_attempt_id", this.d), new Pair("map_download_id", this.e), new Pair("map_id", this.f), new Pair("map_layer_id", this.g), new Pair("source", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1k)) {
            return false;
        }
        k1k k1kVar = (k1k) obj;
        return Intrinsics.f(this.a, k1kVar.a) && Intrinsics.f(this.b, k1kVar.b) && Intrinsics.f(this.c, k1kVar.c) && Intrinsics.f(this.d, k1kVar.d) && Intrinsics.f(this.e, k1kVar.e) && Intrinsics.f(this.f, k1kVar.f) && Intrinsics.f(this.g, k1kVar.g) && Intrinsics.f(this.h, k1kVar.h);
    }

    public final int hashCode() {
        Double d = this.a;
        int iA = fbu.a(fbu.a((d == null ? 0 : d.hashCode()) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        return this.h.hashCode() + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapLayerDownloadUnexpectedEvent(duration=");
        sb.append(this.a);
        sb.append(", error_details=");
        sb.append(this.b);
        sb.append(", error_name=");
        rr4.B(sb, this.c, ", map_download_attempt_id=", this.d, ", map_download_id=");
        rr4.B(sb, this.e, ", map_id=", this.f, ", map_layer_id=");
        return rr4.r(sb, this.g, ", source=", this.h, ")");
    }
}
