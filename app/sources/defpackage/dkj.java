package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dkj extends idq {
    public final /* synthetic */ byte c;
    public final Object d;

    public /* synthetic */ dkj(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // defpackage.idq
    public float a(s0g s0gVar) {
        switch (this.c) {
            case 0:
                if (s0gVar.b() != null) {
                    return ((Number) s0gVar.b().invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                ckj ckjVar = (ckj) this.d;
                if (ckjVar.l) {
                    return Float.NaN;
                }
                ckj ckjVar2 = ckjVar;
                while (true) {
                    uy2 uy2Var = ckjVar2.n;
                    float f = uy2Var != null ? uy2Var.f(s0gVar) : Float.NaN;
                    if (!Float.isNaN(f)) {
                        ckjVar2.s0(ckjVar.N0(), s0gVar);
                        return s0gVar.a(f, ckjVar2.K0(), ckjVar.K0());
                    }
                    ckj ckjVarR0 = ckjVar2.R0();
                    if (ckjVarR0 == null) {
                        ckjVar2.s0(ckjVar.N0(), s0gVar);
                        return Float.NaN;
                    }
                    ckjVar2 = ckjVarR0;
                }
                break;
            default:
                return super.a(s0gVar);
        }
    }

    @Override // defpackage.j39
    public final float b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ckj) obj).b();
            default:
                return ((a41) obj).getDensity().b();
        }
    }

    @Override // defpackage.idq
    public final guh c() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                ckj ckjVar = (ckj) obj;
                guh guhVarK0 = ckjVar.l ? null : ckjVar.K0();
                if (guhVarK0 == null) {
                    ckjVar.N0().H.b();
                }
                return guhVarK0;
            default:
                return (w4n) ((a41) obj).getRoot().G.e;
        }
    }

    @Override // defpackage.idq
    public final huh d() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ckj) obj).getLayoutDirection();
            default:
                return ((a41) obj).getLayoutDirection();
        }
    }

    @Override // defpackage.idq
    public final int f() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ckj) obj).b0();
            default:
                return ((a41) obj).getRoot().H.p.b;
        }
    }

    @Override // defpackage.j39
    public final float u0() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ckj) obj).u0();
            default:
                return ((a41) obj).getDensity().u0();
        }
    }
}
