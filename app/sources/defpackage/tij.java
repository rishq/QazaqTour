package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tij extends d5r {
    public static final tij c;

    static {
        uij.a.getClass();
        c = new tij(ojj.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        pij pijVar = (pij) obj;
        pijVar.getClass();
        pijVar.e(zk5Var.r(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new pij(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new pij();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        long[] jArr = (long[]) obj;
        bl5Var.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.g(this.b, i2, jArr[i2]);
        }
    }
}
