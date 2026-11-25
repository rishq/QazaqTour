package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vks extends mtk {
    public final yq2 m;
    public final ziq n;
    public mgl o;

    public vks(yq2 yq2Var) {
        ziq ziqVar = new ziq((byte) 26);
        this.m = yq2Var;
        this.n = ziqVar;
    }

    public static final void m(vks vksVar, mgl mglVar) {
        super.l(mglVar, new wfd(new qyj((Object) vksVar, (byte) 6), (byte) 4));
    }

    @Override // defpackage.xqi
    public final Object d() {
        mgl mglVar = this.o;
        if (mglVar == null) {
            return this.m;
        }
        Object objD = mglVar.d();
        this.n.getClass();
        return objD;
    }

    @Override // defpackage.mtk
    public final void l(xqi xqiVar, nzn nznVar) {
        xqiVar.getClass();
        throw new UnsupportedOperationException();
    }
}
