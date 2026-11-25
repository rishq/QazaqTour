package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends mu8 {
    public final vcw c;
    public final vcw d;

    public p0(vcw vcwVar, vcw vcwVar2) {
        vcwVar.getClass();
        vcwVar2.getClass();
        this.c = vcwVar;
        this.d = vcwVar2;
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0 */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return new p0(this.c.j0(t210Var), this.d);
    }

    @Override // defpackage.mu8
    public final vcw m0() {
        return this.c;
    }

    @Override // defpackage.mu8
    public final mu8 o0(vcw vcwVar) {
        return new p0(vcwVar, this.d);
    }

    public final vcw p0() {
        return this.d;
    }

    public final vcw q0() {
        return this.c;
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final p0 h0(boolean z) {
        return new p0(this.c.h0(z), this.d.h0(z));
    }

    @Override // defpackage.mu8
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final p0 f0(bnh bnhVar) {
        vcw vcwVar = this.c;
        vcwVar.getClass();
        vcw vcwVar2 = this.d;
        vcwVar2.getClass();
        return new p0(vcwVar, vcwVar2);
    }
}
