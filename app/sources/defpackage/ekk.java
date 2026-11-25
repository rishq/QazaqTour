package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ekk {
    public int A;
    public String B;
    public long C;
    public int D;
    public String E;
    public String F;
    public long a;
    public long b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public long j;
    public long k;
    public long l;
    public long m;
    public boolean n;
    public boolean o;
    public boolean p;
    public String q;
    public boolean r;
    public long s;
    public int t;
    public String u;
    public int v;
    public Long w;
    public String x;
    public String y;
    public String z;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ekk)) {
            return false;
        }
        ekk ekkVar = (ekk) obj;
        if (this.a != ekkVar.a) {
            return false;
        }
        String str = this.c;
        String str2 = ekkVar.c;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        if (this.k != ekkVar.k || this.l != ekkVar.l) {
            return false;
        }
        String str3 = this.g;
        String str4 = ekkVar.g;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.h;
        String str6 = ekkVar.h;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.b != ekkVar.b) {
            return false;
        }
        String str7 = this.d;
        String str8 = ekkVar.d;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8) || !this.f.equals(ekkVar.f)) {
            return false;
        }
        String str9 = this.e;
        String str10 = ekkVar.e;
        if (str9 == null) {
            if (str10 != null) {
                return false;
            }
        } else if (!str9.equals(str10)) {
            return false;
        }
        return this.m == ekkVar.m && this.x == ekkVar.x && this.B.equals(ekkVar.B) && this.C == ekkVar.C;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        String str = this.c;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.k;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.j;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.l;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str3 = this.g;
        int iHashCode3 = (i4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int iHashCode6 = str6 == null ? 0 : str6.hashCode();
        long j5 = this.m;
        int i5 = (((iHashCode5 + iHashCode6) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        String str7 = this.x;
        int iHashCode7 = (i5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.B;
        int iHashCode8 = str8 != null ? str8.hashCode() : 0;
        long j6 = this.C;
        return ((iHashCode7 + iHashCode8) * 31) + ((int) ((j6 >>> 32) ^ j6));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=");
        sb.append(this.b);
        sb.append(", slug=");
        sb.append(this.f);
        sb.append(", createdAt=");
        sb.append(this.c);
        sb.append(", updatedAt=");
        sb.append(this.d);
        sb.append(", name=");
        sb.append(this.g);
        sb.append(", overview=");
        sb.append(this.h);
        sb.append(", presentationType=");
        sb.append(this.e);
        sb.append(", locationLocalId=");
        sb.append(this.k);
        sb.append(", boundsLocalId=");
        sb.append(this.l);
        sb.append(", userLocalId=");
        sb.append(this.j);
        sb.append(", trailRemoteId=");
        sb.append(this.m);
        sb.append(", isMarkedForDeletion=");
        sb.append(this.n);
        sb.append(", isMarkedForModification=");
        sb.append(this.r);
        sb.append(", originalMapRemoteId=");
        sb.append(this.s);
        sb.append(", photoCount=");
        sb.append(this.A);
        sb.append(", privacyLevel=");
        sb.append(this.B);
        sb.append(", doNotDelete=");
        sb.append(this.o);
        sb.append(", attribution=");
        return u.p(sb, this.F, "]");
    }
}
