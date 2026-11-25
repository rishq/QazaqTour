package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z7w extends d5r {
    public static final z7w c;

    static {
        a8w.a.getClass();
        c = new z7w(b8w.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        y7w y7wVar = (y7w) obj;
        y7wVar.getClass();
        y7wVar.e(zk5Var.z(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new y7w(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new y7w();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        short[] sArr = (short[]) obj;
        bl5Var.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.o(this.b, i2, sArr[i2]);
        }
    }
}
