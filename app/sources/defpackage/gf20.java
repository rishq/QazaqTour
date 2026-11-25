package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gf20 {
    public double a;
    public double b;
    public double c;
    public int d;
    public boolean e;

    public gf20(double d, double d2, double d3, int i, boolean z) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = i;
        this.e = z;
    }

    public final double a() {
        return this.c;
    }

    public final double b() {
        return this.a;
    }

    public final double c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }

    public final boolean e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gf20)) {
            return false;
        }
        gf20 gf20Var = (gf20) obj;
        return Double.compare(this.a, gf20Var.a) == 0 && Double.compare(this.b, gf20Var.b) == 0 && Double.compare(this.c, gf20Var.c) == 0 && this.d == gf20Var.d && this.e == gf20Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + d6e.a(this.d, jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        double d = this.a;
        double d2 = this.b;
        double d3 = this.c;
        int i = this.d;
        boolean z = this.e;
        StringBuilder sbT = rr4.t("VerifierPoint(latitude=", d, ", longitude=");
        sbT.append(d2);
        jg3.o(sbT, ", elevation=", d3, ", segId=");
        sbT.append(i);
        sbT.append(", isVerified=");
        sbT.append(z);
        sbT.append(")");
        return sbT.toString();
    }
}
