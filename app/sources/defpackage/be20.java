package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class be20 implements wd20 {
    public final yd20 b;
    public final y2t c;
    public final long d;
    public final long e;

    public be20(yd20 yd20Var, y2t y2tVar, long j) {
        this.b = yd20Var;
        this.c = y2tVar;
        this.d = ((long) (yd20Var.k() + yd20Var.j())) * 1000000;
        this.e = j * 1000000;
    }

    public final long a(long j) {
        long j2 = this.e;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.d;
        long j5 = j3 / j4;
        return (this.c == y2t.Restart || j5 % 2 == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    @Override // defpackage.wd20
    public final boolean b() {
        return true;
    }

    @Override // defpackage.wd20
    public final long c(af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return Long.MAX_VALUE;
    }

    public final af1 d(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        long j2 = this.e;
        long j3 = j + j2;
        long j4 = this.d;
        return j3 > j4 ? this.b.o(j4 - j2, af1Var, af1Var3, af1Var2) : af1Var2;
    }

    @Override // defpackage.wd20
    public final af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return this.b.o(a(j), af1Var, af1Var2, d(j, af1Var, af1Var3, af1Var2));
    }

    @Override // defpackage.wd20
    public final af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return this.b.u(a(j), af1Var, af1Var2, d(j, af1Var, af1Var3, af1Var2));
    }
}
