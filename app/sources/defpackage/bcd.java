package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bcd extends d5r {
    public static final bcd c;

    static {
        ccd.a.getClass();
        c = new bcd(fcd.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        xbd xbdVar = (xbd) obj;
        xbdVar.getClass();
        xbdVar.e(zk5Var.x(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new xbd(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new xbd();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        float[] fArr = (float[]) obj;
        bl5Var.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.H(this.b, i2, fArr[i2]);
        }
    }
}
