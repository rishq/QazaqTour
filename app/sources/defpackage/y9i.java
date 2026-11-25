package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y9i {
    public long a;
    public long b;
    public long c;
    public double d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public double l;
    public double m;
    public long n;
    public long o;
    public long p;
    public long q;
    public double r;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y9i)) {
            return false;
        }
        y9i y9iVar = (y9i) obj;
        return this.a == y9iVar.a && this.b == y9iVar.b && this.c == y9iVar.c && this.d == y9iVar.d && this.e == y9iVar.e && this.f == y9iVar.f && this.g == y9iVar.g && this.h == y9iVar.h && this.i == y9iVar.i && this.j == y9iVar.j && this.k == y9iVar.k && this.l == y9iVar.l && this.m == y9iVar.m && this.n == y9iVar.n && this.o == y9iVar.o && this.p == y9iVar.p && this.q == y9iVar.q;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.c;
        int i = ((((int) (j ^ (j >>> 32))) + 31) * 29791) + ((int) (j2 ^ (j2 >>> 32)));
        long jDoubleToLongBits = Double.doubleToLongBits(this.d);
        int i2 = ((i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.g;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.h;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.i;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.j;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.k;
        int i9 = i8 + ((int) (j9 ^ (j9 >>> 32)));
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.l);
        int i10 = (i9 * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.m);
        int i11 = ((i10 * 31) + ((int) (jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32)))) * 31;
        long j10 = this.n;
        int i12 = (i11 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.o;
        int i13 = (i12 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.p;
        int i14 = (i13 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.q;
        return (i14 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineGeoStatDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, mapLocalId=");
        sb.append(this.c);
        sb.append(", distanceTotal=");
        sb.append(this.d);
        sb.append(", elevationGain=");
        sb.append(this.e);
        sb.append(", elevationGainLegacy=");
        sb.append(this.f);
        sb.append(", elevationLoss=");
        sb.append(this.g);
        sb.append(", elevationMin=");
        sb.append(this.h);
        sb.append(", elevationMax=");
        sb.append(this.i);
        sb.append(", elevationStart=");
        sb.append(this.j);
        sb.append(", elevationEnd=");
        sb.append(this.k);
        sb.append(", speedMax=");
        sb.append(this.l);
        sb.append(", speedAverage=");
        sb.append(this.m);
        sb.append(", timeMoving=");
        sb.append(this.n);
        sb.append(", timeTotal=");
        sb.append(this.o);
        sb.append(", timeStart=");
        sb.append(this.p);
        sb.append(", timeEnd=");
        return d6e.r(sb, ", activityId=0]", this.q);
    }
}
