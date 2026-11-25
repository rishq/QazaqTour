package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nj2 {
    public final pj2 a;
    public final ofy b;

    public nj2(pj2 pj2Var, ofy ofyVar) {
        pj2Var.getClass();
        ofyVar.getClass();
        this.a = pj2Var;
        this.b = ofyVar;
    }

    public final mj2 a() {
        pj2 pj2Var = this.a;
        pj2Var.getClass();
        lj2 lj2Var = mj2.Companion;
        int iIntValue = ((Number) pj2Var.a.getValue(pj2Var, pj2.b[0])).intValue();
        lj2Var.getClass();
        return (iIntValue < 0 || iIntValue > iz4.i(mj2.getEntries())) ? mj2.Unknown : (mj2) mj2.getEntries().get(iIntValue);
    }

    public final void b(mj2 mj2Var) {
        mj2Var.getClass();
        tfj.i(this.b.a(), "AuthSessionStateManager", "Updating Auth Session State to " + mj2Var, null, 12);
        pj2 pj2Var = this.a;
        pj2Var.getClass();
        pj2Var.a.setValue(pj2Var, pj2.b[0], Integer.valueOf(mj2Var.ordinal()));
    }
}
