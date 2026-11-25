package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d7e {
    public final l8j a;
    public final double b;
    public final double c;
    public final double d;
    public final Double e;
    public final Double f;
    public final Double g;
    public final Double h;

    public d7e(double d, double d2, double d3, double d4, double d5, double d6, Double d7, Double d8, Double d9, Double d10) {
        this.a = new l8j(d, d2, d3);
        this.b = d4;
        this.c = d5;
        this.d = d6;
        this.e = d7;
        this.f = d8;
        this.g = d9;
        this.h = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d7e)) {
            return false;
        }
        d7e d7eVar = (d7e) obj;
        return this.a.equals(d7eVar.a) && Double.compare(this.b, d7eVar.b) == 0 && Double.compare(this.c, d7eVar.c) == 0 && Double.compare(this.d, d7eVar.d) == 0 && Intrinsics.f(this.e, d7eVar.e) && Intrinsics.f(this.f, d7eVar.f) && Intrinsics.f(this.g, d7eVar.g) && Intrinsics.f(this.h, d7eVar.h);
    }

    public final int hashCode() {
        int iA = jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31), 31);
        Double d = this.e;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.f;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.g;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.h;
        return iHashCode3 + (d4 != null ? d4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GPSLocation(location=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        jg3.o(sb, ", horizontalAccuracy=", this.c, ", verticalAccuracy=");
        sb.append(this.d);
        sb.append(", speed=");
        sb.append(this.e);
        sb.append(", speedAccuracy=");
        sb.append(this.f);
        sb.append(", course=");
        sb.append(this.g);
        sb.append(", courseAccuracy=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
