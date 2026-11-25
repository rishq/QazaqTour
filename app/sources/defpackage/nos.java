package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nos extends keh {
    public final rg1 h;
    public final boolean i;

    public nos(rg1 rg1Var, boolean z) {
        rg1Var.getClass();
        this.h = rg1Var;
        this.i = z;
    }

    @Override // defpackage.keh
    public final rg1 P() {
        return this.h;
    }

    @Override // defpackage.keh
    public final boolean R() {
        return this.i;
    }

    @Override // defpackage.keh
    public final fvd X(cut cutVar) {
        jn4 jn4VarZ;
        evd evdVarA;
        String strT;
        cutVar.getClass();
        p3 p3Var = (p3) cutVar;
        ceh cehVarS = p3Var.s();
        if (cehVarS != null && (strT = cehVarS.t()) != null) {
            return new fvd(strT);
        }
        peh pehVarO = p3Var.o();
        ieh iehVar = pehVarO instanceof ieh ? (ieh) pehVarO : null;
        if (iehVar == null || (jn4VarZ = iehVar.Z()) == null || (evdVarA = jn4VarZ.a()) == null) {
            return null;
        }
        return evdVarA.a;
    }

    @Override // defpackage.keh
    public final boolean e0(zmh zmhVar) {
        zmhVar.getClass();
        p3 p3Var = zmhVar instanceof p3 ? (p3) zmhVar : null;
        peh pehVarO = p3Var != null ? p3Var.o() : null;
        ceh cehVar = pehVarO instanceof ceh ? (ceh) pehVarO : null;
        if (cehVar == null) {
            return false;
        }
        return vbh.E(cehVar).isArray();
    }

    @Override // defpackage.keh
    public final boolean f0() {
        return this.h == rg1.METHOD_RETURN_TYPE;
    }

    @Override // defpackage.keh
    public final boolean h0(v310 v310Var) {
        v310Var.getClass();
        ieh iehVar = null;
        jgh jghVar = v310Var instanceof jgh ? (jgh) v310Var : null;
        if (jghVar == null) {
            return false;
        }
        lgh lghVar = jghVar.d;
        if (lghVar instanceof ieh) {
            iehVar = (ieh) lghVar;
        } else if (lghVar instanceof dos) {
            cfh cfhVarB = ((dos) lghVar).B();
            if (cfhVarB instanceof ieh) {
                iehVar = (ieh) cfhVarB;
            }
        }
        return iehVar != null && iehVar.c0() == null;
    }
}
