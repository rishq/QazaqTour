package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q13 extends inf {
    public o5x n0;
    public int o0;
    public o13 p0;

    public q13(r5x r5xVar) {
        super(r5xVar, p5x.BARRIER);
    }

    @Override // defpackage.inf, defpackage.e86, defpackage.gls
    public final void apply() {
        s();
        int i = p13.a[this.n0.ordinal()];
        int i2 = 3;
        if (i == 3 || i == 4) {
            i2 = 1;
        } else if (i == 5) {
            i2 = 2;
        } else if (i != 6) {
            i2 = 0;
        }
        o13 o13Var = this.p0;
        o13Var.w0 = i2;
        o13Var.y0 = this.o0;
    }

    @Override // defpackage.e86
    public final e86 k(int i) {
        this.o0 = i;
        return this;
    }

    @Override // defpackage.e86
    public final e86 l(Float f) {
        this.o0 = this.k0.c(f);
        return this;
    }

    @Override // defpackage.inf
    public final knf s() {
        o13 o13Var = this.p0;
        if (o13Var != null) {
            return o13Var;
        }
        o13 o13Var2 = new o13();
        this.p0 = o13Var2;
        return o13Var2;
    }
}
