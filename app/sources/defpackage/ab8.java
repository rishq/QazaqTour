package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ab8 {
    public final long a;
    public final long b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final Double g;
    public final String h;
    public final String i;

    public ab8(long j, long j2, double d, double d2, double d3, double d4, Double d5, String str, String str2) {
        this.a = j;
        this.b = j2;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
        this.h = str;
        this.i = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab8)) {
            return false;
        }
        ab8 ab8Var = (ab8) obj;
        return this.a == ab8Var.a && this.b == ab8Var.b && Double.compare(this.c, ab8Var.c) == 0 && Double.compare(this.d, ab8Var.d) == 0 && Double.compare(this.e, ab8Var.e) == 0 && Double.compare(this.f, ab8Var.f) == 0 && Intrinsics.f(this.g, ab8Var.g) && Intrinsics.f(this.h, ab8Var.h) && Intrinsics.f(this.i, ab8Var.i);
    }

    public final int hashCode() {
        int iA = jg3.a(this.f, jg3.a(this.e, jg3.a(this.d, jg3.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31), 31);
        Double d = this.g;
        int iHashCode = (iA + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailStatsGeo(_statsGeoId=", ", canonicalTrailId=");
        sbP.append(this.b);
        jg3.o(sbP, ", lengthInMeters=", this.c, ", elevationStartInMeters=");
        sbP.append(this.d);
        jg3.o(sbP, ", elevationMaxInMeters=", this.e, ", elevationGainInMeters=");
        sbP.append(this.f);
        sbP.append(", durationInMinutes=");
        sbP.append(this.g);
        rr4.B(sbP, ", averageTimeToComplete=", this.h, ", averageTimeToCompleteUnit=", this.i);
        sbP.append(")");
        return sbP.toString();
    }
}
