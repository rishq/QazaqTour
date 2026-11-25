package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ar3 extends d5r {
    public static final ar3 c;

    static {
        jr3.a.getClass();
        c = new ar3(lr3.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        tq3 tq3Var = (tq3) obj;
        tq3Var.getClass();
        tq3Var.e(zk5Var.i(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new tq3(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new tq3();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        bl5Var.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.m(this.b, i2, bArr[i2]);
        }
    }
}
