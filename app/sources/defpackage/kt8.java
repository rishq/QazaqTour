package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kt8 extends mu8 implements jw7, lt8 {
    public final vcw c;
    public final boolean d;

    static {
        new vs5();
    }

    public kt8(vcw vcwVar, boolean z) {
        this.c = vcwVar;
        this.d = z;
    }

    @Override // defpackage.jw7
    public final boolean L() {
        vcw vcwVar = this.c;
        vcwVar.c0();
        return vcwVar.c0().C() instanceof t310;
    }

    @Override // defpackage.mu8, defpackage.vmh
    public final boolean d0() {
        return false;
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        return z ? this.c.h0(z) : this;
    }

    @Override // defpackage.jw7
    public final od10 l(vmh vmhVar) {
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        kt8 kt8VarG = vs5.g(od10VarG0, this.d);
        if (kt8VarG != null) {
            return kt8VarG;
        }
        vcw vcwVarM = isg.M(od10VarG0);
        return vcwVarM != null ? vcwVarM : od10VarG0.h0(false);
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return new kt8(this.c.j0(t210Var), this.d);
    }

    @Override // defpackage.mu8
    public final vcw m0() {
        return this.c;
    }

    @Override // defpackage.mu8
    public final mu8 o0(vcw vcwVar) {
        return new kt8(vcwVar, this.d);
    }

    @Override // defpackage.vcw
    public final String toString() {
        return this.c + " & Any";
    }
}
