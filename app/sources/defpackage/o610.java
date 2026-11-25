package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o610 extends d5r {
    public static final o610 c;

    static {
        l610.c.getClass();
        c = new o610(p610.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        return ((m610) obj).b.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        n610 n610Var = (n610) obj;
        n610Var.getClass();
        long jO = zk5Var.e(this.b, i).o();
        k610 k610Var = l610.c;
        n610Var.e(jO);
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new n610(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new n610();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        long[] jArr = ((m610) obj).b;
        bl5Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            taa taaVarS = bl5Var.s(this.b, i2);
            long j = jArr[i2];
            k610 k610Var = l610.c;
            taaVarS.r(j);
        }
    }
}
