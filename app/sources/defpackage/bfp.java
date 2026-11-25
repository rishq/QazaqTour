package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bfp {
    public final long a;
    public final String b;
    public final vie c;
    public final double d;
    public final boolean e;
    public final urb f;
    public final boolean g;

    public bfp(long j, String str, vie vieVar, double d, boolean z, urb urbVar, boolean z2) {
        urbVar.getClass();
        this.a = j;
        this.b = str;
        this.c = vieVar;
        this.d = d;
        this.e = z;
        this.f = urbVar;
        this.g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfp)) {
            return false;
        }
        bfp bfpVar = (bfp) obj;
        return this.a == bfpVar.a && this.b.equals(bfpVar.b) && this.c.equals(bfpVar.c) && Double.compare(this.d, bfpVar.d) == 0 && this.e == bfpVar.e && this.f == bfpVar.f && this.g == bfpVar.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + jg3.b((this.f.hashCode() + jg3.b(jg3.a(this.d, jwo.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31), 31), 31, this.e)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ParkMarkerModel(id=", ", name=", this.b);
        sbS.append(", location=");
        sbS.append(this.c);
        sbS.append(", popularity=");
        sbS.append(this.d);
        sbS.append(", isInteractive=");
        sbS.append(this.e);
        sbS.append(", areaType=");
        sbS.append(this.f);
        sbS.append(", isSelected=");
        sbS.append(this.g);
        sbS.append(", isVisible=false)");
        return sbS.toString();
    }
}
