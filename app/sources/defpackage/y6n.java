package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class y6n extends mu8 implements jw7 {
    public final vcw c;

    public y6n(vcw vcwVar) {
        vcwVar.getClass();
        this.c = vcwVar;
    }

    @Override // defpackage.jw7
    public final boolean L() {
        return true;
    }

    @Override // defpackage.mu8, defpackage.vmh
    public final boolean d0() {
        return false;
    }

    @Override // defpackage.od10
    public final od10 j0(t210 t210Var) {
        t210Var.getClass();
        return new y6n(this.c.j0(t210Var));
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        return z ? this.c.h0(true) : this;
    }

    @Override // defpackage.jw7
    public final od10 l(vmh vmhVar) {
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        if (!t410.f(od10VarG0) && !t410.e(od10VarG0)) {
            return od10VarG0;
        }
        if (od10VarG0 instanceof vcw) {
            vcw vcwVar = (vcw) od10VarG0;
            vcw vcwVarH0 = vcwVar.h0(false);
            return !t410.f(vcwVar) ? vcwVarH0 : new y6n(vcwVarH0);
        }
        if (!(od10VarG0 instanceof zad)) {
            k530.a();
            return null;
        }
        zad zadVar = (zad) od10VarG0;
        vcw vcwVar2 = zadVar.c;
        vcw vcwVarH1 = vcwVar2.h0(false);
        if (t410.f(vcwVar2)) {
            vcwVarH1 = new y6n(vcwVarH1);
        }
        vcw vcwVar3 = zadVar.d;
        vcw vcwVarH2 = vcwVar3.h0(false);
        if (t410.f(vcwVar3)) {
            vcwVarH2 = new y6n(vcwVarH2);
        }
        return c8j.r0(isg.A(vcwVarH1, vcwVarH2), c8j.M(od10VarG0));
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return new y6n(this.c.j0(t210Var));
    }

    @Override // defpackage.mu8
    public final vcw m0() {
        return this.c;
    }
}
