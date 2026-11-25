package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ucv {
    public final double a;
    public final double b;
    public final double c;

    public ucv(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ucv)) {
            return false;
        }
        ucv ucvVar = (ucv) obj;
        return n3l.g(this.a, ucvVar.a) && n3l.g(this.b, ucvVar.b) && n3l.g(this.c, ucvVar.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strK2 = n3l.k(this.b);
        return u.p(rr4.w("SegmentOrigin(distance=", strK, ", gain=", strK2, ", length="), n3l.k(this.c), ")");
    }
}
