package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class igz {
    public final long a;
    public final String b;
    public final String c;
    public String d;
    public boolean e;
    public int f;

    public igz(int i, long j, String str, String str2, String str3, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i;
    }

    public static igz a(ggz ggzVar) {
        long localId = ggzVar.getLocalId();
        String uid = ggzVar.getUid();
        String name = ggzVar.getName();
        return new igz(ggzVar.getSortOrder(), localId, jgz.e(ggzVar.getAttributeType()), uid, name, ggzVar.isActive());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || igz.class != obj.getClass()) {
            return false;
        }
        igz igzVar = (igz) obj;
        String str = igzVar.c;
        String str2 = this.c;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        if (this.a != igzVar.a) {
            return false;
        }
        String str3 = this.d;
        String str4 = igzVar.d;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = igzVar.b;
        String str6 = this.b;
        if (str6 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str6.equals(str5)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        String str = this.c;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.a;
        int i = (((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.d;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.b;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DbTrailAttribute [localId=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", uid=");
        sb.append(this.c);
        sb.append(", name=");
        return u.p(sb, this.d, "]");
    }
}
