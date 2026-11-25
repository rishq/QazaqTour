package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n720 {
    public final String a;
    public final boolean b;
    public final int c;
    public final String d;
    public final String e;
    public final m720 f;

    public n720(String str, boolean z, int i, String str2, String str3, m720 m720Var) {
        this.a = str;
        this.b = z;
        this.c = i;
        this.d = str2;
        this.e = str3;
        this.f = m720Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n720)) {
            return false;
        }
        n720 n720Var = (n720) obj;
        return this.a.equals(n720Var.a) && this.b == n720Var.b && this.c == n720Var.c && this.d.equals(n720Var.d) && this.e.equals(n720Var.e) && this.f.equals(n720Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(d6e.a(this.c, jg3.b(this.a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "UserStatsMap(activity=", this.a, ", hasPhotos=", ", id=");
        jwo.n(this.c, ", date=", this.d, ", name=", sbR);
        sbR.append(this.e);
        sbR.append(", summaryStats=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
