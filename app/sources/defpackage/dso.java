package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dso extends n7l implements suh {
    public aso p;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        float fB = this.p.b(ookVar.getLayoutDirection());
        float fD = this.p.d();
        float fC = this.p.c(ookVar.getLayoutDirection());
        float fA = this.p.a();
        if (!((fp9.a(fB, 0.0f) >= 0) & (fp9.a(fD, 0.0f) >= 0) & (fp9.a(fC, 0.0f) >= 0) & (fp9.a(fA, 0.0f) >= 0))) {
            emg.a("Padding must be non-negative");
        }
        int iN = ookVar.N(fB);
        int iN2 = ookVar.N(fC) + iN;
        int iN3 = ookVar.N(fD);
        int iN4 = ookVar.N(fA) + iN3;
        jdq jdqVarS = znkVar.S(e96.i(-iN2, -iN4, j));
        return ook.w0(ookVar, e96.g(jdqVarS.b + iN2, j), e96.f(jdqVarS.c + iN4, j), new r4l(jdqVarS, iN, iN3));
    }
}
