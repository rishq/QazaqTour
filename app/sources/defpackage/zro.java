package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zro extends n7l implements suh {
    public float p;
    public float q;
    public float r;
    public float s;
    public boolean t;

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iN = ookVar.N(this.r) + ookVar.N(this.p);
        int iN2 = ookVar.N(this.s) + ookVar.N(this.q);
        jdq jdqVarS = znkVar.S(e96.i(-iN, -iN2, j));
        return ook.w0(ookVar, e96.g(jdqVarS.b + iN, j), e96.f(jdqVarS.c + iN2, j), new um2(this, jdqVarS, (byte) 15));
    }
}
