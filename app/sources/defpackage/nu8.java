package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class nu8 extends mu8 {
    public final vcw c;

    public nu8(vcw vcwVar) {
        this.c = vcwVar;
    }

    @Override // defpackage.vcw
    /* JADX INFO: renamed from: k0 */
    public final vcw h0(boolean z) {
        return z == d0() ? this : this.c.h0(z).j0(a0());
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public final vcw j0(t210 t210Var) {
        t210Var.getClass();
        return t210Var != a0() ? new ycw(this, t210Var) : this;
    }

    @Override // defpackage.mu8
    public final vcw m0() {
        return this.c;
    }
}
