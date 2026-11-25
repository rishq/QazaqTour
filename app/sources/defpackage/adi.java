package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class adi {
    public long a;
    public long b;
    public long c;
    public String d;
    public String e;
    public String f;
    public int g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public int m;
    public String n;
    public boolean o;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof adi)) {
            return false;
        }
        adi adiVar = (adi) obj;
        if (this.a != adiVar.a || this.c != adiVar.c || this.h != adiVar.h || this.i != adiVar.i || this.j != adiVar.j) {
            return false;
        }
        String str = this.e;
        String str2 = adiVar.e;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.f;
        String str4 = adiVar.f;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        return this.g == adiVar.g && this.b == adiVar.b && this.k == adiVar.k && this.l == adiVar.l;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.c;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 29791) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.i;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.j;
        int i4 = (i3 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        String str = this.e;
        int iHashCode = (i4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        int i5 = this.g;
        int i6 = ((iHashCode2 + i5) ^ (i5 >>> 32)) * 31;
        String str3 = this.d;
        int iHashCode3 = str3 != null ? str3.hashCode() : 0;
        long j6 = this.k;
        int i7 = (((i6 + iHashCode3) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.l;
        return i7 + ((int) ((j7 >>> 32) ^ j7));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, mapLocalId=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.e);
        sb.append(", description=");
        sb.append(this.f);
        sb.append(", rating=");
        sb.append(this.g);
        sb.append(", type=");
        sb.append(this.d);
        sb.append(", locationLocalId=");
        sb.append(this.h);
        sb.append(", boundsLocalId=");
        sb.append(this.i);
        sb.append(", lineStatsId=");
        sb.append(this.j);
        sb.append(", activityId=");
        sb.append(this.k);
        sb.append(", trailRemoteId=");
        return d6e.r(sb, "]", this.l);
    }
}
