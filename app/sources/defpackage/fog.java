package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class fog extends bog implements suh {
    public g430 r;

    public fog(g430 g430Var) {
        this.r = g430Var;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        int iD = this.q.d(ookVar, ookVar.getLayoutDirection()) - this.p.d(ookVar, ookVar.getLayoutDirection());
        int iA = this.q.a(ookVar) - this.p.a(ookVar);
        int iB = (this.q.b(ookVar, ookVar.getLayoutDirection()) - this.p.b(ookVar, ookVar.getLayoutDirection())) + iD;
        int iC = (this.q.c(ookVar) - this.p.c(ookVar)) + iA;
        jdq jdqVarS = znkVar.S(e96.i(-iB, -iC, j));
        return ook.w0(ookVar, e96.g(jdqVarS.b + iB, j), e96.f(jdqVarS.c + iC, j), new ec3(jdqVarS, iD, iA, (byte) 2));
    }

    @Override // defpackage.bog
    public final g430 c1(g430 g430Var) {
        return new hb10(g430Var, this.r);
    }

    @Override // defpackage.bog
    public final void d1() {
        super.d1();
        a930.H(this);
    }
}
