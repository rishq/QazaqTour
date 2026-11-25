package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class esb {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public esb(long j, String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof esb)) {
            return false;
        }
        esb esbVar = (esb) obj;
        return q6p.b(this.a, esbVar.a) && this.b.equals(esbVar.b) && this.c.equals(esbVar.c) && this.d.equals(esbVar.d) && this.e.equals(esbVar.e) && this.f.equals(esbVar.f) && this.g.equals(esbVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(q6p.c(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ParkArea(parkId=", q6p.d(this.a), ", areaName=", this.b, ", city=");
        rr4.B(sbW, this.c, ", regionName=", this.d, ", region=");
        rr4.B(sbW, this.e, ", countryName=", this.f, ", country=");
        return u.p(sbW, this.g, ")");
    }
}
