package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jly implements aky {
    public tny b;
    public final /* synthetic */ lly d;
    public boolean a = true;
    public mfv c = e3o.o;

    public jly(lly llyVar) {
        this.d = llyVar;
    }

    @Override // defpackage.aky
    public final void a(long j, mfv mfvVar) {
        long j2;
        fny fnyVarH;
        fny fnyVarH2;
        lly llyVar = this.d;
        if (llyVar.i() && ((ehf) ((nqw) llyVar.r).getValue()) == null) {
            llyVar.q(ehf.SelectionEnd);
            llyVar.t = -1;
            this.a = true;
            this.c = mfvVar;
            llyVar.m();
            x5i x5iVar = llyVar.d;
            if (x5iVar == null || (fnyVarH2 = x5iVar.h()) == null || !fnyVarH2.c(j)) {
                j2 = j;
                x5i x5iVar2 = llyVar.d;
                if (x5iVar2 != null && (fnyVarH = x5iVar2.h()) != null) {
                    int iD = llyVar.b.d(fnyVarH.b(j2, true));
                    vly vlyVarB = lly.b(llyVar.l().a, uny.a(iD, iD));
                    llyVar.e(false);
                    kif kifVar = llyVar.k;
                    if (kifVar != null) {
                        ((dfq) kifVar).a(0);
                    }
                    llyVar.c.invoke(vlyVarB);
                    llyVar.w = new tny(vlyVarB.b);
                }
                this.a = false;
            } else {
                if (llyVar.l().a.c.length() == 0) {
                    return;
                }
                llyVar.e(false);
                long jV = llyVar.v(vly.a(llyVar.l(), null, tny.b, 5), j, true, false, this.c, true, lif.a(0));
                j2 = j;
                llyVar.p = new tny(jV);
                this.b = new tny(jV);
            }
            llyVar.r(rhf.None);
            llyVar.o = j2;
            llyVar.p(new z1o(j2));
            llyVar.q = 0L;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0093  */
    /* JADX WARN: Code duplicated, block: B:23:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x009e  */
    @Override // defpackage.aky
    public final void d(long j) {
        fny fnyVarH;
        tny tnyVar;
        int iB;
        long jV;
        lly llyVar = this.d;
        if (!llyVar.i() || llyVar.l().a.c.length() == 0) {
            return;
        }
        llyVar.q = z1o.i(llyVar.q, j);
        x5i x5iVar = llyVar.d;
        if (x5iVar != null && (fnyVarH = x5iVar.h()) != null) {
            llyVar.p(new z1o(z1o.i(llyVar.o, llyVar.q)));
            if (llyVar.p == null) {
                z1o z1oVarG = llyVar.g();
                z1oVarG.getClass();
                if (fnyVarH.c(z1oVarG.a)) {
                    tnyVar = llyVar.p;
                    if (tnyVar != null) {
                        iB = (int) (tnyVar.a >> 32);
                    } else {
                        iB = fnyVarH.b(llyVar.o, false);
                    }
                    z1o z1oVarG2 = llyVar.g();
                    z1oVarG2.getClass();
                    int iB2 = fnyVarH.b(z1oVarG2.a, false);
                    if (llyVar.p != null && iB == iB2) {
                        return;
                    }
                    vly vlyVarL = llyVar.l();
                    z1o z1oVarG3 = llyVar.g();
                    z1oVarG3.getClass();
                    jV = llyVar.v(vlyVarL, z1oVarG3.a, false, false, this.c, true, lif.a(9));
                } else {
                    int iD = llyVar.b.d(fnyVarH.b(llyVar.o, true));
                    e2o e2oVar = llyVar.b;
                    z1o z1oVarG4 = llyVar.g();
                    z1oVarG4.getClass();
                    mfv mfvVar = iD == e2oVar.d(fnyVarH.b(z1oVarG4.a, true)) ? e3o.o : e3o.p;
                    vly vlyVarL2 = llyVar.l();
                    z1o z1oVarG5 = llyVar.g();
                    z1oVarG5.getClass();
                    jV = llyVar.v(vlyVarL2, z1oVarG5.a, false, false, mfvVar, true, lif.a(9));
                }
            } else {
                tnyVar = llyVar.p;
                if (tnyVar != null) {
                    iB = (int) (tnyVar.a >> 32);
                } else {
                    iB = fnyVarH.b(llyVar.o, false);
                }
                z1o z1oVarG6 = llyVar.g();
                z1oVarG6.getClass();
                int iB3 = fnyVarH.b(z1oVarG6.a, false);
                if (llyVar.p != null) {
                }
                vly vlyVarL3 = llyVar.l();
                z1o z1oVarG7 = llyVar.g();
                z1oVarG7.getClass();
                jV = llyVar.v(vlyVarL3, z1oVarG7.a, false, false, this.c, true, lif.a(9));
            }
            this.b = new tny(jV);
            if (!tny.a(jV, llyVar.p)) {
                this.a = false;
            }
        }
        llyVar.u(false);
    }

    public final void e() {
        lly llyVar = this.d;
        llyVar.q(null);
        llyVar.p(null);
        this.c = e3o.o;
        llyVar.u(true);
        tny tnyVar = this.b;
        boolean zC = tny.c(tnyVar != null ? tnyVar.a : llyVar.l().b);
        llyVar.r(zC ? rhf.Cursor : rhf.Selection);
        x5i x5iVar = llyVar.d;
        if (x5iVar != null) {
            x5iVar.C(!zC && ga20.g(llyVar, true));
        }
        x5i x5iVar2 = llyVar.d;
        if (x5iVar2 != null) {
            x5iVar2.B(!zC && ga20.g(llyVar, false));
        }
        x5i x5iVar3 = llyVar.d;
        if (x5iVar3 != null) {
            x5iVar3.z(zC && ga20.g(llyVar, true));
        }
        if (this.a) {
            llyVar.n(llyVar.p);
        }
        llyVar.p = null;
    }

    @Override // defpackage.aky
    public final void onCancel() {
        e();
    }

    @Override // defpackage.aky
    public final void onStop() {
        e();
    }

    @Override // defpackage.aky
    public final void b() {
    }

    @Override // defpackage.aky
    public final void c() {
    }
}
