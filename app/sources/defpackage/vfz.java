package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vfz {
    public final long a;
    public final long b;
    public final long c;
    public final double d;
    public final double e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public vfz(long j, long j2, long j3, double d, double d2, int i, int i2, int i3, int i4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = d;
        this.e = d2;
        this.f = i;
        this.g = i2;
        this.h = i3;
        this.i = i4;
    }

    public final int a() {
        return this.f;
    }

    public final double b() {
        return this.d;
    }

    public final double c() {
        return this.e;
    }

    public final int d() {
        return this.i;
    }

    public final int e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof vfz)) {
            return false;
        }
        vfz vfzVar = (vfz) obj;
        return this.c == vfzVar.c && this.f == vfzVar.f && Double.doubleToLongBits(this.d) == Double.doubleToLongBits(vfzVar.d) && this.a == vfzVar.a && this.e == vfzVar.e && this.i == vfzVar.i && this.h == vfzVar.h && this.b == vfzVar.b && this.g == vfzVar.g;
    }

    public final int f() {
        return this.g;
    }

    public final int hashCode() {
        long j = this.c;
        int i = ((((int) (j ^ (j >>> 32))) + 31) * 31) + this.f;
        long jDoubleToLongBits = Double.doubleToLongBits(this.d);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j2 = this.a;
        int i3 = i2 + ((int) (j2 ^ (j2 >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.e);
        int i4 = ((((((i3 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + this.i) * 31) + this.h) * 31;
        long j3 = this.b;
        return ((i4 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.g;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DbTrailActivityStats [localId=");
        sb.append(this.a);
        sb.append(", trailLocalId=");
        sb.append(this.b);
        sb.append(", activityId=");
        sb.append(this.c);
        sb.append(", duration=");
        sb.append(this.d);
        sb.append(", rating=");
        sb.append(this.e);
        sb.append(", difficulty=");
        sb.append(this.f);
        sb.append(", visitorUsage=");
        sb.append(this.g);
        sb.append(", seasonStart=");
        sb.append(this.h);
        sb.append(", seasonEnd=");
        return d6e.q(sb, "]", this.i);
    }
}
