package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qgv implements aky {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public qgv(lly llyVar, boolean z) {
        this.c = llyVar;
        this.b = z;
    }

    @Override // defpackage.aky
    public final void a(long j, mfv mfvVar) {
        switch (this.a) {
            case 0:
                rgv rgvVar = (rgv) this.c;
                if (rgvVar.g() != null) {
                    lfv lfvVarH = rgvVar.h();
                    lfvVarH.getClass();
                    boolean z = this.b;
                    Object objE = rgvVar.a.c.e((z ? lfvVarH.a : lfvVarH.b).c);
                    if (objE == null) {
                        jmg.d("SelectionRegistrar should contain the current selection's selectableIds");
                        lr6.f();
                        break;
                    } else {
                        sfl sflVar = (sfl) objE;
                        guh guhVarE = sflVar.e();
                        if (guhVarE == null) {
                            jmg.d("Current selectable should have layout coordinates.");
                            lr6.f();
                            break;
                        } else {
                            long jB = sflVar.b(lfvVarH, z);
                            if ((9223372034707292159L & jB) != 9205357640488583168L) {
                                ((nqw) rgvVar.n).setValue(new z1o(rgvVar.l().w(guhVarE, egv.a(jB))));
                                ((nqw) rgvVar.o).setValue(new z1o(0L));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.aky
    public final void b() {
        lfv lfvVarH;
        guh guhVarE;
        fny fnyVarH;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rgv rgvVar = (rgv) obj;
                if ((z ? (z1o) ((nqw) rgvVar.p).getValue() : (z1o) ((nqw) rgvVar.q).getValue()) != null && (lfvVarH = rgvVar.h()) != null) {
                    sfl sflVarC = rgvVar.c(z ? lfvVarH.a : lfvVarH.b);
                    if (sflVarC != null && (guhVarE = sflVarC.e()) != null) {
                        long jB = sflVarC.b(lfvVarH, z);
                        if ((9223372034707292159L & jB) != 9205357640488583168L) {
                            ((nqw) rgvVar.s).setValue(new z1o(rgvVar.l().w(guhVarE, egv.a(jB))));
                            ((nqw) rgvVar.r).setValue(z ? ehf.SelectionStart : ehf.SelectionEnd);
                            rgvVar.x = false;
                            rgvVar.q();
                            break;
                        }
                    }
                }
                break;
            default:
                lly llyVar = (lly) obj;
                llyVar.q(z ? ehf.SelectionStart : ehf.SelectionEnd);
                long jA = egv.a(llyVar.j(z));
                x5i x5iVar = llyVar.d;
                if (x5iVar != null && (fnyVarH = x5iVar.h()) != null) {
                    long jE = fnyVarH.e(jA);
                    llyVar.o = jE;
                    llyVar.p(new z1o(jE));
                    llyVar.q = 0L;
                    llyVar.t = -1;
                    x5i x5iVar2 = llyVar.d;
                    if (x5iVar2 != null) {
                        x5iVar2.w(true);
                    }
                    llyVar.u(false);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.aky
    public final void c() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rgv rgvVar = (rgv) obj;
                rgvVar.x = true;
                rgvVar.q();
                ((nqw) rgvVar.r).setValue(null);
                ((nqw) rgvVar.s).setValue(null);
                break;
            default:
                lly llyVar = (lly) obj;
                llyVar.q(null);
                llyVar.p(null);
                llyVar.u(true);
                break;
        }
    }

    @Override // defpackage.aky
    public final void d(long j) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rgv rgvVar = (rgv) obj;
                uhl uhlVar = rgvVar.n;
                uhl uhlVar2 = rgvVar.o;
                if (rgvVar.g() != null) {
                    ((nqw) uhlVar2).setValue(new z1o(z1o.i(((z1o) ((nqw) uhlVar2).getValue()).a, j)));
                    long jI = z1o.i(((z1o) ((nqw) uhlVar).getValue()).a, ((z1o) ((nqw) uhlVar2).getValue()).a);
                    if (rgvVar.p(jI, ((z1o) ((nqw) rgvVar.n).getValue()).a, this.b, e3o.r)) {
                        ((nqw) uhlVar).setValue(new z1o(jI));
                        ((nqw) uhlVar2).setValue(new z1o(0L));
                    }
                    break;
                }
                break;
            default:
                lly llyVar = (lly) obj;
                long jI2 = z1o.i(llyVar.q, j);
                llyVar.q = jI2;
                llyVar.p(new z1o(z1o.i(llyVar.o, jI2)));
                vly vlyVarL = llyVar.l();
                z1o z1oVarG = llyVar.g();
                z1oVarG.getClass();
                llyVar.v(vlyVarL, z1oVarG.a, false, this.b, e3o.r, true, new lif(9));
                llyVar.u(false);
                break;
        }
    }

    @Override // defpackage.aky
    public final void onCancel() {
        switch (this.a) {
            case 0:
                rgv rgvVar = (rgv) this.c;
                rgvVar.x = true;
                rgvVar.q();
                ((nqw) rgvVar.r).setValue(null);
                ((nqw) rgvVar.s).setValue(null);
                break;
        }
    }

    @Override // defpackage.aky
    public final void onStop() {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                rgv rgvVar = (rgv) obj;
                rgvVar.x = true;
                rgvVar.q();
                ((nqw) rgvVar.r).setValue(null);
                ((nqw) rgvVar.s).setValue(null);
                break;
            default:
                lly llyVar = (lly) obj;
                llyVar.q(null);
                llyVar.p(null);
                llyVar.u(true);
                break;
        }
    }

    public qgv(boolean z, rgv rgvVar) {
        this.b = z;
        this.c = rgvVar;
    }

    private final void e() {
    }

    private final void f(long j, mfv mfvVar) {
    }
}
