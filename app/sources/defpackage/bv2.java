package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bv2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final z930 f;

    public bv2(String str, String str2, String str3, String str4, int i, z930 z930Var) {
        if (str == null) {
            k530.j("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            k530.j("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            k530.j("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            k530.j("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = z930Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bv2) {
            bv2 bv2Var = (bv2) obj;
            return this.a.equals(bv2Var.a) && this.b.equals(bv2Var.b) && this.c.equals(bv2Var.c) && this.d.equals(bv2Var.d) && this.e == bv2Var.e && this.f == bv2Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
