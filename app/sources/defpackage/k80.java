package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k80 {
    public final double a;
    public final double b;
    public final double c;

    public k80(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public static k80 a(k80 k80Var, double d) {
        double d2 = k80Var.a;
        double d3 = k80Var.c;
        k80Var.getClass();
        return new k80(d2, d, d3);
    }

    public final double b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k80)) {
            return false;
        }
        k80 k80Var = (k80) obj;
        return n3l.g(this.a, k80Var.a) && n3l.g(this.b, k80Var.b) && n3l.g(this.c, k80Var.c);
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strK = n3l.k(this.a);
        String strK2 = n3l.k(this.b);
        return u.p(rr4.w("ElevationStats(start=", strK, ", gain=", strK2, ", max="), n3l.k(this.c), ")");
    }
}
