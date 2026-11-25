package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sg3 extends du8 implements zhv {
    public mg3 r;
    public float s;
    public wrw t;
    public rwv u;
    public final gt3 v;

    public sg3(float f, wrw wrwVar, rwv rwvVar) {
        this.s = f;
        this.t = wrwVar;
        this.u = rwvVar;
        gt3 gt3Var = new gt3(new jt3(), new vz(this, (byte) 2));
        c1(gt3Var);
        this.v = gt3Var;
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        jiv.m(mivVar, this.u);
    }

    @Override // defpackage.zhv
    public final boolean h() {
        return false;
    }
}
