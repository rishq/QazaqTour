package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l70 {
    public final double a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public l70(double d, long j, long j2, long j3, long j4, long j5) {
        this.a = d;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l70)) {
            return false;
        }
        l70 l70Var = (l70) obj;
        return Double.compare(this.a, l70Var.a) == 0 && this.b == l70Var.b && this.c == l70Var.c && this.d == l70Var.d && this.e == l70Var.e && this.f == l70Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + u.b(u.b(u.b(u.b(Double.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("RatingsBreakdown(popularity=", this.a, ", numStars1=");
        sbT.append(this.b);
        u.B(this.c, ", numStars2=", ", numStars3=", sbT);
        sbT.append(this.d);
        u.B(this.e, ", numStars4=", ", numStars5=", sbT);
        return d6e.r(sbT, ")", this.f);
    }
}
