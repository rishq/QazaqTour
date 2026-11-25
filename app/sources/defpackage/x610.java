package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x610 extends d5r {
    public static final x610 c;

    static {
        u610.c.getClass();
        c = new x610(y610.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        return ((v610) obj).b.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        w610 w610Var = (w610) obj;
        w610Var.getClass();
        short sP = zk5Var.e(this.b, i).p();
        t610 t610Var = u610.c;
        w610Var.e(sP);
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new w610(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new w610();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        short[] sArr = ((v610) obj).b;
        bl5Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            taa taaVarS = bl5Var.s(this.b, i2);
            short s = sArr[i2];
            t610 t610Var = u610.c;
            taaVarS.w(s);
        }
    }
}
