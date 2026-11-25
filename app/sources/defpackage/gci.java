package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gci {
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public boolean j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof gci)) {
            return false;
        }
        gci gciVar = (gci) obj;
        return this.a == gciVar.a && this.d == gciVar.d && this.c == gciVar.c && this.e == gciVar.e && this.f == gciVar.f && this.g == gciVar.g && this.b == gciVar.b && this.h == gciVar.h;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.c;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 29791) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.d;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.e;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.f;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.g;
        int i5 = (i4 + ((int) (j6 ^ (j6 >>> 32)))) * 961;
        long j7 = this.h;
        return i5 + ((int) ((j7 >>> 32) ^ j7));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineSegmentDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, lineId=");
        sb.append(this.d);
        sb.append(", mapLocalId=");
        sb.append(this.c);
        sb.append(", type=null, locationLocalId=");
        sb.append(this.e);
        sb.append(", boundsLocalId=");
        sb.append(this.f);
        sb.append(", lineStatsId=");
        sb.append(this.g);
        sb.append(", polylineLocalId=");
        sb.append(this.h);
        sb.append(", isFreeDraw=");
        return u.m("]", sb, this.j);
    }
}
