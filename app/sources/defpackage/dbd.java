package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dbd extends zad implements w410 {
    public final zad e;
    public final vmh f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbd(zad zadVar, vmh vmhVar) {
        super(zadVar.c, zadVar.d);
        vmhVar.getClass();
        this.e = zadVar;
        this.f = vmhVar;
    }

    @Override // defpackage.w410
    public final vmh D() {
        return this.f;
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        vmh vmhVar = this.f;
        vmhVar.getClass();
        return new dbd(this.e, vmhVar);
    }

    @Override // defpackage.w410
    public final od10 getOrigin() {
        return this.e;
    }

    @Override // defpackage.od10
    public final od10 h0(boolean z) {
        return c8j.r0(this.e.h0(z), this.f.g0().h0(z));
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: i0 */
    public final od10 f0(bnh bnhVar) {
        vmh vmhVar = this.f;
        vmhVar.getClass();
        return new dbd(this.e, vmhVar);
    }

    @Override // defpackage.od10
    public final od10 j0(t210 t210Var) {
        t210Var.getClass();
        return c8j.r0(this.e.j0(t210Var), this.f);
    }

    @Override // defpackage.zad
    public final vcw k0() {
        return this.e.k0();
    }

    @Override // defpackage.zad
    public final String l0(p69 p69Var, p69 p69Var2) {
        return p69Var2.a.r() ? p69Var.Q(this.f) : this.e.l0(p69Var, p69Var2);
    }

    @Override // defpackage.zad
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f + ")] " + this.e;
    }
}
