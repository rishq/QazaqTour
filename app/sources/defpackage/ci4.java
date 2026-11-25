package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ci4 extends d5r {
    public static final ci4 c;

    static {
        ei4.a.getClass();
        c = new ci4(ti4.a);
    }

    @Override // defpackage.y1
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.fz4, defpackage.y1
    public final void g(zk5 zk5Var, int i, Object obj) {
        zh4 zh4Var = (zh4) obj;
        zh4Var.getClass();
        zh4Var.e(zk5Var.g(this.b, i));
    }

    @Override // defpackage.d5r
    public final b5r j(int i) {
        return new zh4(i);
    }

    @Override // defpackage.d5r
    public final b5r k() {
        return new zh4();
    }

    @Override // defpackage.d5r
    public final void l(bl5 bl5Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        bl5Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            bl5Var.D(this.b, i2, cArr[i2]);
        }
    }
}
