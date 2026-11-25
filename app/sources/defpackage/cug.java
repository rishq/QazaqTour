package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cug extends d5r {
    public static final cug c;

    static {
        dug.a.getClass();
        c = new cug(sug.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        ytg ytgVar = (ytg) obj;
        ytgVar.getClass();
        ytgVar.e(zk5Var.n(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new ytg(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new ytg();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        int[] iArr = (int[]) obj;
        bl5Var.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.B(i2, iArr[i2], this.b);
        }
    }
}
