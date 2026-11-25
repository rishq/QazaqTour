package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v implements sy0, xa0 {
    public final double a;
    public final Double b;
    public final Double c;
    public final double d;
    public final double e;
    public final Long f;
    public final Double g;
    public final double h;

    public v(double d, Double d2, Double d3, double d4, double d5, Long l, Double d6, double d7) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = l;
        this.g = d6;
        this.h = d7;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("degrees rotated", new wc0(this.a));
        Double d = this.b;
        if (d != null) {
            linkedHashMapW.put("heading accuracy", new wc0(d.doubleValue()));
        }
        Double d2 = this.c;
        if (d2 != null) {
            linkedHashMapW.put("horizontal accuracy", new wc0(d2.doubleValue()));
        }
        linkedHashMapW.put("latitude", new wc0(this.d));
        linkedHashMapW.put("longitude", new wc0(this.e));
        Long l = this.f;
        if (l != null) {
            linkedHashMapW.put("signal strength", new jz0(l.longValue()));
        }
        Double d3 = this.g;
        if (d3 != null) {
            linkedHashMapW.put("vertical accuracy", new wc0(d3.doubleValue()));
        }
        linkedHashMapW.put("y pixels elevated", new wc0(this.h));
        gb0Var.b("ar accurate tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ARAccurateTapped : ", sjk.e(new Pair("degrees_rotated", Double.valueOf(this.a)), new Pair("heading_accuracy", this.b), new Pair("horizontal_accuracy", this.c), new Pair("latitude", Double.valueOf(this.d)), new Pair("longitude", Double.valueOf(this.e)), new Pair("signal_strength", this.f), new Pair("vertical_accuracy", this.g), new Pair("y_pixels_elevated", Double.valueOf(this.h))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Double.compare(this.a, vVar.a) == 0 && Intrinsics.f(this.b, vVar.b) && Intrinsics.f(this.c, vVar.c) && Double.compare(this.d, vVar.d) == 0 && Double.compare(this.e, vVar.e) == 0 && Intrinsics.f(this.f, vVar.f) && Intrinsics.f(this.g, vVar.g) && Double.compare(this.h, vVar.h) == 0;
    }

    public final int hashCode() {
        int iHashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iA = jg3.a(this.e, jg3.a(this.d, (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31, 31), 31);
        Long l = this.f;
        int iHashCode3 = (iA + (l == null ? 0 : l.hashCode())) * 31;
        Double d3 = this.g;
        return Double.hashCode(this.h) + ((iHashCode3 + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ARAccurateTappedEvent(degrees_rotated=");
        sb.append(this.a);
        sb.append(", heading_accuracy=");
        sb.append(this.b);
        sb.append(", horizontal_accuracy=");
        sb.append(this.c);
        sb.append(", latitude=");
        sb.append(this.d);
        jg3.o(sb, ", longitude=", this.e, ", signal_strength=");
        sb.append(this.f);
        sb.append(", vertical_accuracy=");
        sb.append(this.g);
        sb.append(", y_pixels_elevated=");
        return d6e.f(this.h, ")", sb);
    }
}
