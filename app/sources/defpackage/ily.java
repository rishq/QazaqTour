package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ily implements aky {
    public final /* synthetic */ lly a;

    public ily(lly llyVar) {
        this.a = llyVar;
    }

    @Override // defpackage.aky
    public final void a(long j, mfv mfvVar) {
        fny fnyVarH;
        lly llyVar = this.a;
        long jA = egv.a(llyVar.j(true));
        x5i x5iVar = llyVar.d;
        if (x5iVar == null || (fnyVarH = x5iVar.h()) == null) {
            return;
        }
        long jE = fnyVarH.e(jA);
        llyVar.o = jE;
        llyVar.p(new z1o(jE));
        llyVar.q = 0L;
        llyVar.q(ehf.Cursor);
        llyVar.u(false);
    }

    @Override // defpackage.aky
    public final void c() {
        lly llyVar = this.a;
        llyVar.q(null);
        llyVar.p(null);
    }

    @Override // defpackage.aky
    public final void d(long j) {
        fny fnyVarH;
        kif kifVar;
        lly llyVar = this.a;
        llyVar.q = z1o.i(llyVar.q, j);
        x5i x5iVar = llyVar.d;
        if (x5iVar == null || (fnyVarH = x5iVar.h()) == null) {
            return;
        }
        llyVar.p(new z1o(z1o.i(llyVar.o, llyVar.q)));
        e2o e2oVar = llyVar.b;
        z1o z1oVarG = llyVar.g();
        z1oVarG.getClass();
        int iD = e2oVar.d(fnyVarH.b(z1oVarG.a, true));
        long jA = uny.a(iD, iD);
        if (tny.b(jA, llyVar.l().b)) {
            return;
        }
        x5i x5iVar2 = llyVar.d;
        if ((x5iVar2 == null || x5iVar2.s()) && (kifVar = llyVar.k) != null) {
            ((dfq) kifVar).a(9);
        }
        llyVar.c.invoke(lly.b(llyVar.l().a, jA));
        llyVar.w = new tny(jA);
    }

    @Override // defpackage.aky
    public final void onStop() {
        lly llyVar = this.a;
        llyVar.q(null);
        llyVar.p(null);
    }

    @Override // defpackage.aky
    public final void b() {
    }

    @Override // defpackage.aky
    public final void onCancel() {
    }
}
