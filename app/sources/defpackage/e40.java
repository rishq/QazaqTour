package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e40 {
    public final long a;
    public final double b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public e40(double d, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = d;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e40)) {
            return false;
        }
        e40 e40Var = (e40) obj;
        return this.a == e40Var.a && Double.compare(this.b, e40Var.b) == 0 && this.c == e40Var.c && this.d == e40Var.d && this.e == e40Var.e && this.f == e40Var.f && this.g == e40Var.g && this.h == e40Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + u.b(u.b(u.b(u.b(u.b(jg3.a(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "GeoStatsRowId(id=", ")");
        String strH = u.h("DistanceTotal(value=", this.b, ")");
        String strJ2 = d6e.j(this.c, "ElevationGain(value=", ")");
        String strJ3 = d6e.j(this.d, "ElevationLoss(value=", ")");
        String strJ4 = d6e.j(this.e, "ElevationMin(value=", ")");
        String strJ5 = d6e.j(this.f, "ElevationMax(value=", ")");
        String strJ6 = d6e.j(this.g, "ElevationStart(value=", ")");
        String strJ7 = d6e.j(this.h, "ElevationEnd(value=", ")");
        StringBuilder sbW = rr4.w("GeoStats(localId=", strJ, ", distanceTotal=", strH, ", elevationGain=");
        rr4.B(sbW, strJ2, ", elevationLoss=", strJ3, ", elevationMin=");
        rr4.B(sbW, strJ4, ", elevationMax=", strJ5, ", elevationStart=");
        return rr4.r(sbW, strJ6, ", elevationEnd=", strJ7, ")");
    }
}
