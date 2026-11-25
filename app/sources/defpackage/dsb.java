package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dsb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public dsb(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dsb)) {
            return false;
        }
        dsb dsbVar = (dsb) obj;
        return this.a.equals(dsbVar.a) && this.b.equals(dsbVar.b) && this.c.equals(dsbVar.c) && this.d.equals(dsbVar.d) && this.e.equals(dsbVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Location(city=", this.a, ", regionName=", this.b, ", region=");
        rr4.B(sbW, this.c, ", countryName=", this.d, ", country=");
        return u.p(sbW, this.e, ")");
    }
}
