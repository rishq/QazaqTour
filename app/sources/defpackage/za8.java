package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class za8 {
    public final long a;
    public final long b;
    public final long c;
    public final int d;
    public final double e;
    public final int f;
    public final int g;
    public final double h;
    public final int i;

    public za8(long j, long j2, long j3, double d, double d2, int i, int i2, int i3, int i4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = i;
        this.e = d;
        this.f = i2;
        this.g = i3;
        this.h = d2;
        this.i = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof za8)) {
            return false;
        }
        za8 za8Var = (za8) obj;
        return this.a == za8Var.a && this.b == za8Var.b && this.c == za8Var.c && this.d == za8Var.d && Double.compare(this.e, za8Var.e) == 0 && this.f == za8Var.f && this.g == za8Var.g && Double.compare(this.h, za8Var.h) == 0 && this.i == za8Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + jg3.a(this.h, d6e.a(this.g, d6e.a(this.f, jg3.a(this.e, d6e.a(this.d, u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityTrailStatsActivity(_statsActivityId=", ", activityId=");
        sbP.append(this.b);
        u.B(this.c, ", canonicalTrailId=", ", difficulty=", sbP);
        sbP.append(this.d);
        sbP.append(", durationInMinutes=");
        sbP.append(this.e);
        fbu.r(this.f, this.g, ", seasonStartMonth=", ", seasonEndMonth=", sbP);
        jg3.o(sbP, ", rating=", this.h, ", visitorUsage=");
        return d6e.q(sbP, ")", this.i);
    }
}
