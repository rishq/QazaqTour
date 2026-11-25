package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tl5 extends n7l implements w0f {
    public final gt3 p;
    public m4f q;
    public long r = 0;
    public long s = 9205357640488583168L;

    public tl5(gt3 gt3Var) {
        this.p = gt3Var;
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        long jG = szr.t(w4nVar).g();
        long jV = w4nVar.V(0L);
        if (uug.a(this.r, jG) && z1o.d(this.s, jV)) {
            return;
        }
        this.r = jG;
        this.s = jV;
        hzg.y(this.p);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }
}
