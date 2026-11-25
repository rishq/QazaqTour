package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pv3 {
    public final double a;
    public final double b;
    public final double c;

    public pv3(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }

    public final double a() {
        return this.a;
    }

    public final double b() {
        return this.b;
    }

    public final double c() {
        return this.c;
    }

    public final pv3 d(pv3 pv3Var) {
        return new pv3(this.a + pv3Var.a, this.b + pv3Var.b, this.c + pv3Var.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pv3)) {
            return false;
        }
        pv3 pv3Var = (pv3) obj;
        return Double.compare(this.a, pv3Var.a) == 0 && Double.compare(this.b, pv3Var.b) == 0 && Double.compare(this.c, pv3Var.c) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.c) + jg3.a(this.b, Double.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("CartesianCoordinate(x=", this.a, ", y=");
        sbT.append(this.b);
        return coi.l(sbT, ", z=", this.c, ")");
    }
}
