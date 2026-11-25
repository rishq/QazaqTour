package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class si6 implements qi6 {
    public final ri6 a;
    public final hj6 b;

    public si6(ri6 ri6Var, hj6 hj6Var) {
        ri6Var.getClass();
        hj6Var.getClass();
        this.a = ri6Var;
        this.b = hj6Var;
    }

    @Override // defpackage.qi6
    public final Object a(ej6 ej6Var) {
        return this.a.b(this.b.a(ej6Var));
    }

    @Override // defpackage.qi6
    public final qi6 b(ej6 ej6Var, Object obj) {
        hj6 hj6Var = this.b;
        return new si6(this.a.a(hj6Var.a(ej6Var), obj), hj6Var);
    }

    @Override // defpackage.qi6
    public final qi6 c(wtw wtwVar) {
        ri6 ri6VarRoot = this.a;
        if (ri6VarRoot == null) {
            ri6VarRoot = w1i.b.root();
        }
        tgg tggVar = wtwVar instanceof ytw ? (ytw) wtwVar : null;
        if (tggVar == null) {
            tggVar = yjr.b;
        }
        ri6VarRoot.getClass();
        ri6 ri6VarF = tggVar.f(ri6VarRoot);
        ri6VarF.getClass();
        return new si6(ri6VarF);
    }

    @Override // defpackage.qi6
    public final wtw d() {
        vtw vtwVarM = vtw.m(this.a);
        mt2 mt2Var = mt2.g;
        mt2Var.getClass();
        buw buwVar = new buw(mt2Var);
        mt2 mt2VarA = vtwVarM.a();
        mt2VarA.getClass();
        return new j5n(buwVar, new buw(mt2VarA));
    }

    public si6(ri6 ri6Var) {
        this(ri6Var, hj6.b);
    }
}
