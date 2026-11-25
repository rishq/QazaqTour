package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class smq {
    public final double a;
    public final double b;
    public final Double c;

    public smq(double d, double d2, Double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smq)) {
            return false;
        }
        smq smqVar = (smq) obj;
        return Double.compare(this.a, smqVar.a) == 0 && Double.compare(this.b, smqVar.b) == 0 && Intrinsics.f(this.c, smqVar.c);
    }

    public final int hashCode() {
        int iA = jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
        Double d = this.c;
        return iA + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("PoiGeoCoordinate(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        sbT.append(", altitude=");
        sbT.append(this.c);
        sbT.append(")");
        return sbT.toString();
    }
}
