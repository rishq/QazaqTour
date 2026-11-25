package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jd20 {
    public static final jd20 e = new jd20(0.0d, 0.0d, 0.0d, 0.0d);
    public final double a;
    public final double b;
    public final double c;
    public final double d;

    public jd20(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
    }

    public static jd20 a(jd20 jd20Var, double d, double d2, int i) {
        if ((i & 1) != 0) {
            d = jd20Var.a;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = jd20Var.b;
        }
        return new jd20(d3, d2, (i & 4) != 0 ? jd20Var.c : 0.0d, (i & 8) != 0 ? jd20Var.d : 0.0d);
    }

    public final jd20 b(double d) {
        return new jd20(this.a / d, this.b / d, this.c / d, this.d / d);
    }

    public final double c(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        wg3.m(fbu.f(i, "Vector4 index "));
        return 0.0d;
    }

    public final jd20 d(jd20 jd20Var) {
        return new jd20(this.a - jd20Var.a, this.b - jd20Var.b, this.c - jd20Var.c, this.d - jd20Var.d);
    }

    public final jd20 e(jd20 jd20Var) {
        return new jd20(this.a + jd20Var.a, this.b + jd20Var.b, this.c + jd20Var.c, this.d + jd20Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd20)) {
            return false;
        }
        jd20 jd20Var = (jd20) obj;
        return Double.compare(this.a, jd20Var.a) == 0 && Double.compare(this.b, jd20Var.b) == 0 && Double.compare(this.c, jd20Var.c) == 0 && Double.compare(this.d, jd20Var.d) == 0;
    }

    public final jd20 f(double d) {
        return new jd20(this.a * d, this.b * d, this.c * d, this.d * d);
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.a(this.b, Double.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = rr4.t("Vector4(x=", this.a, ", y=");
        sbT.append(this.b);
        jg3.o(sbT, ", z=", this.c, ", w=");
        return d6e.f(this.d, ")", sbT);
    }
}
