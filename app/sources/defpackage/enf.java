package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class enf extends n7l implements fm5, suh, ozn {
    public ioy p;
    public byte q;
    public int r;
    public boolean s;
    public int t;
    public int u;
    public ioy v;
    public m510 w;

    @Override // defpackage.wt8
    public final void D() {
        this.v = koy.e(this.p, ln1.y0(this).A);
        this.s = true;
        a930.H(this);
    }

    @Override // defpackage.ozn
    public final void M() {
        if (this.w != null) {
            isg.N(this, new dnf(this, (byte) 1));
        }
        this.s = true;
        a930.H(this);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.n7l
    public final void U0() {
        fqd fqdVar = (fqd) yg8.u(this, lm5.k);
        this.v = koy.e(this.p, ln1.y0(this).A);
        gqd gqdVar = c1().a.f;
        grd grdVar = c1().a.c;
        if (grdVar == null) {
            grdVar = grd.h;
        }
        crd crdVar = c1().a.d;
        int i = crdVar != null ? crdVar.a : 0;
        drd drdVar = c1().a.e;
        this.w = ((hqd) fqdVar).b(gqdVar, grdVar, i, drdVar != null ? drdVar.a : 65535);
        isg.N(this, new dnf(this, (byte) 0));
        this.s = true;
    }

    @Override // defpackage.n7l
    public final void V0() {
        this.v = null;
        this.w = null;
        this.s = false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        if (this.s) {
            ioy ioyVarC1 = c1();
            fqd fqdVar = (fqd) yg8.u(this, lm5.k);
            String str = jky.a;
            int iA = (int) (jky.a(ioyVarC1, ookVar, fqdVar, str, 1) & 4294967295L);
            int iA2 = ((int) (jky.a(ioyVarC1, ookVar, fqdVar, str + '\n' + str, 2) & 4294967295L)) - iA;
            byte b = this.q;
            this.t = b == 1 ? -1 : ((b - 1) * iA2) + iA;
            int i = this.r;
            this.u = i == Integer.MAX_VALUE ? -1 : ((i - 1) * iA2) + iA;
            this.s = false;
        }
        int i2 = this.t;
        int iD = i2 != -1 ? ixr.d(i2, b96.i(j), b96.g(j)) : b96.i(j);
        int i3 = this.u;
        jdq jdqVarS = znkVar.S(b96.a(j, 0, 0, iD, i3 != -1 ? ixr.d(i3, b96.i(j), b96.g(j)) : b96.g(j), 3));
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 11));
    }

    public final ioy c1() {
        ioy ioyVar = this.v;
        if (ioyVar != null) {
            return ioyVar;
        }
        throw d6e.x("Resolved style is not set.");
    }

    @Override // defpackage.wt8
    public final void d() {
        this.s = true;
        a930.H(this);
    }
}
