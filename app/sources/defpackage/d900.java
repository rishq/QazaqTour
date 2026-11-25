package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d900 {
    public final long a;
    public final long b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;

    public d900(double d, double d2, double d3, double d4, double d5, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = d;
        this.d = d2;
        this.e = d3;
        this.f = d4;
        this.g = d5;
    }

    public final double a() {
        return this.g;
    }

    public final double b() {
        return this.e;
    }

    public final double c() {
        return this.f;
    }

    public final double d() {
        return this.d;
    }

    public final double e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d900.class != obj.getClass()) {
            return false;
        }
        d900 d900Var = (d900) obj;
        return Double.doubleToLongBits(this.e) == Double.doubleToLongBits(d900Var.e) && Double.doubleToLongBits(this.f) == Double.doubleToLongBits(d900Var.f) && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(d900Var.d) && this.a == d900Var.a && Double.doubleToLongBits(this.c) == Double.doubleToLongBits(d900Var.c) && this.b == d900Var.b;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.e);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.f);
        int i = ((((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) + 31) * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.d);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long j = this.a;
        int i3 = i2 + ((int) (j ^ (j >>> 32)));
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.c);
        int i4 = ((i3 * 31) + ((int) (jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32)))) * 31;
        long j2 = this.b;
        return i4 + ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DbTrailGeoStats [localId=");
        sb.append(this.a);
        sb.append(", trailLocalId=");
        sb.append(this.b);
        sb.append(", length=");
        sb.append(this.c);
        sb.append(", elevationStart=");
        sb.append(this.d);
        sb.append(", elevationGain=");
        sb.append(this.e);
        sb.append(", elevationMax=");
        sb.append(this.f);
        sb.append(", durationMinutes=");
        return d6e.f(this.g, "]", sb);
    }
}
