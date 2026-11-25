package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o6e extends v6e implements m1d {
    public final c7e a;
    public final j8j b;
    public final double c;

    public o6e(c7e c7eVar, j8j j8jVar, double d, id20 id20Var) {
        c7eVar.getClass();
        j8jVar.getClass();
        id20Var.getClass();
        this.a = c7eVar;
        this.b = j8jVar;
        this.c = d;
        double[] dArr = {0.0d, 0.0d, 0.0d};
        if (3 * 1 != dArr.length) {
            k530.l("Matrix.init: Invalid data length");
            throw null;
        }
        if (dArr.length == 3) {
            return;
        }
        k530.l("Vector.init: length of the data is not valid");
        throw null;
    }

    @Override // defpackage.m1d
    public final j8j a() {
        return this.b;
    }

    @Override // defpackage.v6e, defpackage.m1d
    public final double b() {
        return this.c;
    }

    @Override // defpackage.v6e
    public final c7e c() {
        return this.a;
    }
}
