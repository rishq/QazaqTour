package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class w23 implements q2k {
    public w23(bpy bpyVar, qlo qloVar) {
        qloVar.getClass();
    }

    public abstract cpy a();

    public abstract int b();

    public abstract i1r c();

    public boolean d() {
        return false;
    }

    public abstract boolean e();

    public abstract boolean f();

    public abstract int g();

    public abstract cpy h();

    public abstract cpy i();

    @Override // defpackage.r2k
    public final ith toLayerMenuItemViewState(boolean z, boolean z2) {
        i1r i1rVarC = c();
        ipe hpeVar = i1rVarC != null ? new hpe(i1rVarC) : gpe.a;
        iba ibaVar = iba.a;
        if (z2) {
            return new fth((o3x) new n3x(b()), a(), i(), h(), uiy.Size100, (jba) ibaVar, d(), (gth) null, e(), f(), false, g(), hpeVar, 2432);
        }
        return z ? new dth((o3x) new n3x(b()), a(), i(), h(), uiy.Size100, (jba) ibaVar, d(), (gth) null, e(), f(), false, g(), hpeVar, 2432) : new eth((o3x) new n3x(b()), a(), i(), h(), uiy.Size100, (jba) ibaVar, d(), (gth) null, e(), f(), false, g(), hpeVar, 2432);
    }
}
