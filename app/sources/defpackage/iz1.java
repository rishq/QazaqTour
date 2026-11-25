package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iz1 {
    public static final double[] s = new double[91];
    public double[] a;
    public double b;
    public double c;
    public double d;
    public double e;
    public double f;
    public double g;
    public double h;
    public double i;
    public double j;
    public double k;
    public double l;
    public double m;
    public double n;
    public double o;
    public double p;
    public boolean q;
    public boolean r;

    public final double a() {
        double d = this.j * this.p;
        double dHypot = this.n / Math.hypot(d, (-this.k) * this.o);
        return this.q ? (-d) * dHypot : d * dHypot;
    }

    public final double b() {
        double d = this.j * this.p;
        double d2 = (-this.k) * this.o;
        double dHypot = this.n / Math.hypot(d, d2);
        return this.q ? (-d2) * dHypot : d2 * dHypot;
    }

    public final double c(double d) {
        double d2 = (d - this.c) * this.i;
        double d3 = this.e;
        return phd.a(this.f, d3, d2, d3);
    }

    public final double d(double d) {
        double d2 = (d - this.c) * this.i;
        double d3 = this.g;
        return phd.a(this.h, d3, d2, d3);
    }

    public final double e() {
        return (this.j * this.o) + this.l;
    }

    public final double f() {
        return (this.k * this.p) + this.m;
    }

    public final void g(double d) {
        double d2 = (this.q ? this.d - d : d - this.c) * this.i;
        double dA = 0.0d;
        if (d2 > 0.0d) {
            dA = 1.0d;
            if (d2 < 1.0d) {
                double[] dArr = this.a;
                double length = d2 * ((double) (dArr.length - 1));
                int i = (int) length;
                double d3 = dArr[i];
                dA = phd.a(dArr[i + 1], d3, length - ((double) i), d3);
            }
        }
        double d4 = dA * 1.5707963267948966d;
        this.o = Math.sin(d4);
        this.p = Math.cos(d4);
    }
}
