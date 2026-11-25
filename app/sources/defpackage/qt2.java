package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qt2 {
    public final String a;
    public final String b;
    public final String c;
    public final ov2 d;
    public final lsg e;

    public qt2(String str, String str2, String str3, ov2 ov2Var, lsg lsgVar) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ov2Var;
        this.e = lsgVar;
    }

    public static xs4 a() {
        return new xs4((byte) 7, false);
    }

    public final ov2 b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.c;
    }

    public final lsg e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qt2) {
            qt2 qt2Var = (qt2) obj;
            String str = qt2Var.a;
            String str2 = this.a;
            if (str2 != null ? str2.equals(str) : str == null) {
                String str3 = qt2Var.b;
                String str4 = this.b;
                if (str4 != null ? str4.equals(str3) : str3 == null) {
                    String str5 = qt2Var.c;
                    String str6 = this.c;
                    if (str6 != null ? str6.equals(str5) : str5 == null) {
                        ov2 ov2Var = qt2Var.d;
                        ov2 ov2Var2 = this.d;
                        if (ov2Var2 != null ? ov2Var2.equals(ov2Var) : ov2Var == null) {
                            lsg lsgVar = qt2Var.e;
                            lsg lsgVar2 = this.e;
                            if (lsgVar2 != null ? lsgVar2.equals(lsgVar) : lsgVar == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        ov2 ov2Var = this.d;
        int iHashCode4 = (iHashCode3 ^ (ov2Var == null ? 0 : ov2Var.hashCode())) * 1000003;
        lsg lsgVar = this.e;
        return iHashCode4 ^ (lsgVar != null ? lsgVar.hashCode() : 0);
    }

    public final String toString() {
        return "InstallationResponse{uri=" + this.a + ", fid=" + this.b + ", refreshToken=" + this.c + ", authToken=" + this.d + ", responseCode=" + this.e + "}";
    }
}
