package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e79 extends zm4 implements d79 {
    public final jlr G;
    public final dkl H;
    public final p410 I;
    public final of20 J;
    public final p79 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e79(x9l x9lVar, n96 n96Var, zg1 zg1Var, boolean z, ew3 ew3Var, jlr jlrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var, ysw yswVar) {
        super(x9lVar, n96Var, zg1Var, z, ew3Var, yswVar == null ? ysw.P0 : yswVar);
        x9lVar.getClass();
        zg1Var.getClass();
        ew3Var.getClass();
        jlrVar.getClass();
        dklVar.getClass();
        p410Var.getClass();
        of20Var.getClass();
        this.G = jlrVar;
        this.H = dklVar;
        this.I = p410Var;
        this.J = of20Var;
        this.K = p79Var;
    }

    @Override // defpackage.zm4
    /* JADX INFO: renamed from: A0 */
    public final /* bridge */ /* synthetic */ zm4 s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        return H0(eh8Var, q4eVar, ew3Var, zg1Var, yswVar);
    }

    public final e79 H0(eh8 eh8Var, q4e q4eVar, ew3 ew3Var, zg1 zg1Var, ysw yswVar) {
        eh8Var.getClass();
        ew3Var.getClass();
        zg1Var.getClass();
        e79 e79Var = new e79((x9l) eh8Var, (n96) q4eVar, zg1Var, this.F, ew3Var, this.G, this.H, this.I, this.J, this.K, yswVar);
        e79Var.x = this.x;
        return e79Var;
    }

    @Override // defpackage.s79
    public final s4 M() {
        return this.G;
    }

    @Override // defpackage.s4e, defpackage.xtk
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.s4e, defpackage.q4e
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.s4e, defpackage.q4e
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.zm4, defpackage.s4e
    public final /* bridge */ /* synthetic */ s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        return H0(eh8Var, q4eVar, ew3Var, zg1Var, yswVar);
    }

    @Override // defpackage.s4e, defpackage.q4e
    public final boolean u() {
        return false;
    }

    @Override // defpackage.s79
    public final p410 v() {
        return this.I;
    }

    @Override // defpackage.s79
    public final dkl y() {
        return this.H;
    }

    @Override // defpackage.s79
    public final p79 z() {
        return this.K;
    }

    public /* synthetic */ e79(x9l x9lVar, zg1 zg1Var, boolean z, ew3 ew3Var, jlr jlrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var) {
        this(x9lVar, null, zg1Var, z, ew3Var, jlrVar, dklVar, p410Var, of20Var, p79Var, null);
    }
}
