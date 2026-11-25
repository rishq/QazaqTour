package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n5k {
    public long a;
    public long b;
    public String c;
    public String d;
    public String e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public String m;
    public String n;
    public String o;
    public String p;
    public long q;
    public String r;
    public boolean s;

    public final Long a() {
        long j = this.q;
        if (j > 0) {
            return Long.valueOf(j);
        }
        return null;
    }

    public final void b(Long l) {
        this.q = l != null ? l.longValue() : 0L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof adi)) {
            return false;
        }
        n5k n5kVar = (n5k) obj;
        if (this.a != n5kVar.a || this.h != n5kVar.h || this.g != n5kVar.g) {
            return false;
        }
        String str = this.c;
        String str2 = n5kVar.c;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.d;
        String str4 = n5kVar.d;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.e;
        String str6 = n5kVar.e;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.g;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 29791) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.f;
        int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.c;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j5 = this.q;
        int i4 = (((iHashCode2 + iHashCode3) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31;
        String str4 = this.r;
        return i4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapMarkerDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", createdAt=null, updatedAt=null, mapLocalId=");
        sb.append(this.h);
        sb.append(", photoId=");
        sb.append(this.g);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", description=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", locationLocalId=");
        sb.append(this.f);
        sb.append(", waypointCategoryId=");
        sb.append(this.q);
        sb.append(", contentPrivacy=");
        sb.append(this.r);
        sb.append(", isGlobal=");
        return u.m("]", sb, this.s);
    }
}
