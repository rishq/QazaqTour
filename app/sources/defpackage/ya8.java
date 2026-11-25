package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ya8 {
    public final long a;
    public final long b;
    public final double c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public ya8(double d, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = d;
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
        if (!(obj instanceof ya8)) {
            return false;
        }
        ya8 ya8Var = (ya8) obj;
        return this.a == ya8Var.a && this.b == ya8Var.b && Double.compare(this.c, ya8Var.c) == 0 && this.d == ya8Var.d && this.e == ya8Var.e && this.f == ya8Var.f && this.g == ya8Var.g && this.h == ya8Var.h;
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + u.b(u.b(u.b(u.b(jg3.a(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailRatingBreakdown(_trailRatingBreakdownId=", ", canonicalTrailId=");
        sbP.append(this.b);
        jg3.o(sbP, ", popularity=", this.c, ", numStars1=");
        sbP.append(this.d);
        u.B(this.e, ", numStars2=", ", numStars3=", sbP);
        sbP.append(this.f);
        u.B(this.g, ", numStars4=", ", numStars5=", sbP);
        return d6e.r(sbP, ")", this.h);
    }
}
