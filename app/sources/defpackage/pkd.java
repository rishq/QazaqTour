package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pkd {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public pkd(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pkd)) {
            return false;
        }
        pkd pkdVar = (pkd) obj;
        return this.a.equals(pkdVar.a) && this.b.equals(pkdVar.b) && this.c.equals(pkdVar.c) && this.d.equals(pkdVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("Props(titleTrailLength=", this.a, ", titleElevationGain=", this.b, ", contentTrailLength="), this.c, ", contentElevationGain=", this.d, ")");
    }
}
