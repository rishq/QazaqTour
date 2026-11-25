package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hl9 extends d5r {
    public static final hl9 c;

    static {
        kl9.a.getClass();
        c = new hl9(ql9.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        dl9 dl9Var = (dl9) obj;
        dl9Var.getClass();
        dl9Var.e(zk5Var.G(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new dl9(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new dl9();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        double[] dArr = (double[]) obj;
        bl5Var.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.l(this.b, i2, dArr[i2]);
        }
    }
}
