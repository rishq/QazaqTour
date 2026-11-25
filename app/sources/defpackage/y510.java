package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y510 extends d5r {
    public static final y510 c;

    static {
        v510.c.getClass();
        c = new y510(z510.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        return ((w510) obj).b.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        x510 x510Var = (x510) obj;
        x510Var.getClass();
        byte bF = zk5Var.e(this.b, i).F();
        u510 u510Var = v510.c;
        x510Var.e(bF);
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new x510(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new x510();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        byte[] bArr = ((w510) obj).b;
        bl5Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            taa taaVarS = bl5Var.s(this.b, i2);
            byte b = bArr[i2];
            u510 u510Var = v510.c;
            taaVarS.h(b);
        }
    }
}
