package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q9q {
    public final double a;
    public final double b;
    public final double c;
    public final s8q d;

    public q9q(double d, double d2, double d3, s8q s8qVar) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = s8qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9q)) {
            return false;
        }
        q9q q9qVar = (q9q) obj;
        return n3l.g(this.a, q9qVar.a) && qt8.b(this.b, q9qVar.b) && qt8.b(this.c, q9qVar.c) && this.d.equals(q9qVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strC = qt8.c(this.b);
        String strC2 = qt8.c(this.c);
        StringBuilder sbW = rr4.w("PhotoPoint(distanceTo=", strK, ", latitude=", strC, ", longitude=");
        sbW.append(strC2);
        sbW.append(", photo=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
