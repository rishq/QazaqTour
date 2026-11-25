package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class zcw extends mu8 implements w410 {
    public final vcw c;
    public final vmh d;

    public zcw(vcw vcwVar, vmh vmhVar) {
        vmhVar.getClass();
        this.c = vcwVar;
        this.d = vmhVar;
    }

    @Override // defpackage.w410
    public final vmh D() {
        return this.d;
    }

    @Override // defpackage.w410
    public final od10 getOrigin() {
        return this.c;
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        od10 od10VarR0 = c8j.r0(this.c.h0(z), this.d.g0().h0(z));
        od10VarR0.getClass();
        return (vcw) od10VarR0;
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        od10 od10VarR0 = c8j.r0(this.c.j0(t210Var), this.d);
        od10VarR0.getClass();
        return (vcw) od10VarR0;
    }

    @Override // defpackage.mu8
    public final vcw m0() {
        return this.c;
    }

    @Override // defpackage.mu8
    public final mu8 o0(vcw vcwVar) {
        return new zcw(vcwVar, this.d);
    }

    @Override // defpackage.mu8
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public final zcw f0(bnh bnhVar) {
        vmh vmhVar = this.d;
        vmhVar.getClass();
        return new zcw(this.c, vmhVar);
    }

    @Override // defpackage.vcw
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.d + ")] " + this.c;
    }
}
