package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rly extends n7l implements fm5, suh {
    public final ioy p;
    public m510 q;
    public ply r;

    public rly(ioy ioyVar) {
        this.p = ioyVar;
    }

    @Override // defpackage.wt8
    public final void D() {
        ply plyVar = this.r;
        if (plyVar != null) {
            ply.a(plyVar, ln1.y0(this).A, null, null, 30);
        }
        a930.H(this);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.n7l
    public final void U0() {
        ioy ioyVarE = koy.e(this.p, ln1.y0(this).A);
        fqd fqdVar = (fqd) yg8.u(this, lm5.k);
        c1(ioyVarE, fqdVar);
        huh huhVar = ln1.y0(this).A;
        j39 j39Var = ln1.y0(this).z;
        m510 m510Var = this.q;
        if (m510Var == null) {
            throw d6e.x("Font resolution state is not set.");
        }
        this.r = new ply(huhVar, j39Var, fqdVar, ioyVarE, m510Var.getValue());
    }

    @Override // defpackage.n7l
    public final void V0() {
        this.q = null;
        this.r = null;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        ply plyVar = this.r;
        if (plyVar == null) {
            throw d6e.x("Min size state is not set.");
        }
        uhl uhlVar = plyVar.f;
        m510 m510Var = this.q;
        if (m510Var == null) {
            throw d6e.x("Font resolution state is not set.");
        }
        Object value = m510Var.getValue();
        if (!Intrinsics.f(value, plyVar.e)) {
            plyVar.e = value;
            ((nqw) uhlVar).setValue(Boolean.TRUE);
        }
        if (((Boolean) ((nqw) uhlVar).getValue()).booleanValue()) {
            plyVar.g = jky.a(plyVar.d, plyVar.b, plyVar.c, jky.a, 1);
            ((nqw) uhlVar).setValue(Boolean.FALSE);
        }
        long j2 = plyVar.g;
        jdq jdqVarS = znkVar.S(e96.e(j, e96.b((int) (j2 >> 32), 0, (int) (j2 & 4294967295L), 0, 10)));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 27));
    }

    public final void c1(ioy ioyVar, fqd fqdVar) {
        nvw nvwVar = ioyVar.a;
        gqd gqdVar = nvwVar.f;
        grd grdVar = nvwVar.c;
        if (grdVar == null) {
            grdVar = grd.h;
        }
        crd crdVar = nvwVar.d;
        int i = crdVar != null ? crdVar.a : 0;
        drd drdVar = nvwVar.e;
        this.q = ((hqd) fqdVar).b(gqdVar, grdVar, i, drdVar != null ? drdVar.a : 65535);
        a930.H(this);
    }

    @Override // defpackage.wt8
    public final void d() {
        ply plyVar = this.r;
        if (plyVar != null) {
            ply.a(plyVar, null, ln1.y0(this).z, null, 29);
        }
        a930.H(this);
    }
}
