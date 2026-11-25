package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gr2 extends dr6 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final cr6 k;
    public final iq6 l;
    public final fq6 m;

    public gr2(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, cr6 cr6Var, iq6 iq6Var, fq6 fq6Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = cr6Var;
        this.l = iq6Var;
        this.m = fq6Var;
    }

    public final fr2 a() {
        fr2 fr2Var = new fr2();
        fr2Var.a = this.b;
        fr2Var.b = this.c;
        fr2Var.c = this.d;
        fr2Var.d = this.e;
        fr2Var.e = this.f;
        fr2Var.f = this.g;
        fr2Var.g = this.h;
        fr2Var.h = this.i;
        fr2Var.i = this.j;
        fr2Var.j = this.k;
        fr2Var.k = this.l;
        fr2Var.l = this.m;
        fr2Var.m = (byte) 1;
        return fr2Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dr6) {
            gr2 gr2Var = (gr2) ((dr6) obj);
            if (this.b.equals(gr2Var.b) && this.c.equals(gr2Var.c) && this.d == gr2Var.d && this.e.equals(gr2Var.e)) {
                String str = gr2Var.f;
                String str2 = this.f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = gr2Var.g;
                    String str4 = this.g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = gr2Var.h;
                        String str6 = this.h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.i.equals(gr2Var.i) && this.j.equals(gr2Var.j)) {
                                cr6 cr6Var = gr2Var.k;
                                cr6 cr6Var2 = this.k;
                                if (cr6Var2 != null ? cr6Var2.equals(cr6Var) : cr6Var == null) {
                                    iq6 iq6Var = gr2Var.l;
                                    iq6 iq6Var2 = this.l;
                                    if (iq6Var2 != null ? iq6Var2.equals(iq6Var) : iq6Var == null) {
                                        fq6 fq6Var = gr2Var.m;
                                        fq6 fq6Var2 = this.m;
                                        if (fq6Var2 != null ? fq6Var2.equals(fq6Var) : fq6Var == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int iHashCode4 = (((((iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        cr6 cr6Var = this.k;
        int iHashCode5 = (iHashCode4 ^ (cr6Var == null ? 0 : cr6Var.hashCode())) * 1000003;
        iq6 iq6Var = this.l;
        int iHashCode6 = (iHashCode5 ^ (iq6Var == null ? 0 : iq6Var.hashCode())) * 1000003;
        fq6 fq6Var = this.m;
        return iHashCode6 ^ (fq6Var != null ? fq6Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
