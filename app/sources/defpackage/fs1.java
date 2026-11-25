package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fs1 {
    public static final fs1 g = new fs1(91.0d, 181.0d, null, null, null, null);
    public final double a;
    public final double b;
    public final Double c;
    public final Double d;
    public final Double e;
    public final Integer f;

    public fs1(double d, double d2, Double d3, Double d4, Double d5, Integer num) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs1)) {
            return false;
        }
        fs1 fs1Var = (fs1) obj;
        return Double.compare(this.a, fs1Var.a) == 0 && Double.compare(this.b, fs1Var.b) == 0 && Intrinsics.f(this.c, fs1Var.c) && Intrinsics.f(this.d, fs1Var.d) && Intrinsics.f(this.e, fs1Var.e) && Intrinsics.f(this.f, fs1Var.f);
    }

    public final int hashCode() {
        int iA = jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
        Double d = this.c;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.d;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.e;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("ArFinderAnalyticsEventData(latitude=", this.a, ", longitude=");
        sbT.append(this.b);
        sbT.append(", horizontalAccuracyMeters=");
        sbT.append(this.c);
        sbT.append(", verticalAccuracyMeters=");
        sbT.append(this.d);
        sbT.append(", headingAccuracyDegrees=");
        sbT.append(this.e);
        sbT.append(", signalStrength=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
