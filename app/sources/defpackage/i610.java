package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i610 extends d5r {
    public static final i610 c;

    static {
        f610.c.getClass();
        c = new i610(j610.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        return ((g610) obj).b.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        h610 h610Var = (h610) obj;
        h610Var.getClass();
        int iK = zk5Var.e(this.b, i).k();
        e610 e610Var = f610.c;
        h610Var.e(iK);
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new h610(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new h610();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        int[] iArr = ((g610) obj).b;
        bl5Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            taa taaVarS = bl5Var.s(this.b, i2);
            int i3 = iArr[i2];
            e610 e610Var = f610.c;
            taaVarS.E(i3);
        }
    }
}
