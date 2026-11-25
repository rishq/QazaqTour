package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nkm {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public nkm(double d, double d2, double d3, double d4, double d5) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nkm)) {
            return false;
        }
        nkm nkmVar = (nkm) obj;
        return n3l.g(this.a, nkmVar.a) && n3l.g(this.b, nkmVar.b) && n3l.g(this.c, nkmVar.c) && n3l.g(this.d, nkmVar.d) && n3l.g(this.e, nkmVar.e);
    }

    public final int hashCode() {
        return Double.hashCode(this.e) + jg3.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strK2 = n3l.k(this.b);
        String strK3 = n3l.k(this.c);
        String strK4 = n3l.k(this.d);
        String strK5 = n3l.k(this.e);
        StringBuilder sbW = rr4.w("SegmentStats(length=", strK, ", elevationGain=", strK2, ", elevationLoss=");
        rr4.B(sbW, strK3, ", elevationMin=", strK4, ", elevationMax=");
        return u.p(sbW, strK5, ")");
    }
}
