package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b50 {
    public final long a;
    public final String b;
    public final long c;
    public final String d;

    public b50(long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001e  */
    /* JADX WARN: Code duplicated, block: B:26:0x003c  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b50)) {
            return false;
        }
        b50 b50Var = (b50) obj;
        if (this.a == b50Var.a) {
            String str = b50Var.b;
            String str2 = this.b;
            if (str2 == null) {
                if (str == null) {
                    zEquals = true;
                } else {
                    zEquals = false;
                }
            } else if (str == null) {
                zEquals = false;
            } else {
                zEquals = str2.equals(str);
            }
            if (zEquals && this.c == b50Var.c) {
                String str3 = b50Var.d;
                String str4 = this.d;
                if (str4 == null) {
                    if (str3 == null) {
                        zEquals2 = true;
                    } else {
                        zEquals2 = false;
                    }
                } else if (str3 == null) {
                    zEquals2 = false;
                } else {
                    zEquals2 = str4.equals(str3);
                }
                return zEquals2;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iB = u.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return iB + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String strJ = d6e.j(this.a, "ProfilePhotoRowId(id=", ")");
        String str = this.b;
        String strB = str == null ? "null" : d6e.B("ProfilePhotoLocalPath(value=", str, ")");
        String strJ2 = d6e.j(this.c, "ProfilePhotoRemoteId(id=", ")");
        String str2 = this.d;
        return rr4.r(rr4.w("ProfilePhoto(localId=", strJ, ", localPath=", strB, ", remoteId="), strJ2, ", remotePath=", str2 != null ? d6e.B("ProfilePhotoRemotePath(value=", str2, ")") : "null", ")");
    }
}
