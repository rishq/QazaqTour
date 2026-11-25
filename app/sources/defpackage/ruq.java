package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ruq {
    public long a;
    public String b;
    public String c;
    public String d;
    public long e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof adi)) {
            return false;
        }
        ruq ruqVar = (ruq) obj;
        if (this.a != ruqVar.a || this.e != ruqVar.e) {
            return false;
        }
        String str = this.b;
        String str2 = ruqVar.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.c;
        String str4 = ruqVar.c;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.d;
        String str6 = ruqVar.d;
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
        long j2 = this.e;
        int i = (((((int) (j ^ (j >>> 32))) + 31) * 29791) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PolylineDb [_id=");
        sb.append(this.a);
        sb.append(", remoteId=0, createdAt=null, updatedAt=null, mapLocalId=");
        sb.append(this.e);
        sb.append(", pointsData=");
        sb.append(this.b);
        sb.append(", elevationData=");
        sb.append(this.c);
        sb.append(", ndimensionalData=");
        return u.p(sb, this.d, "]");
    }
}
