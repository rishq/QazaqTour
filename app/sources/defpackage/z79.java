package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class z79 extends fkr implements d79 {
    public final emr C;
    public final dkl D;
    public final p410 E;
    public final of20 F;
    public final p79 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z79(eh8 eh8Var, ekr ekrVar, zg1 zg1Var, i6l i6lVar, zt8 zt8Var, boolean z, ckl cklVar, ew3 ew3Var, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, emr emrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var) {
        super(eh8Var, ekrVar, zg1Var, i6lVar, zt8Var, z, cklVar, ew3Var, ysw.P0, z2, z3, z6, z4, z5);
        eh8Var.getClass();
        zg1Var.getClass();
        i6lVar.getClass();
        zt8Var.getClass();
        cklVar.getClass();
        ew3Var.getClass();
        dklVar.getClass();
        this.C = emrVar;
        this.D = dklVar;
        this.E = p410Var;
        this.F = of20Var;
        this.G = p79Var;
    }

    @Override // defpackage.s79
    public final s4 M() {
        return this.C;
    }

    @Override // defpackage.fkr, defpackage.xtk
    public final boolean isExternal() {
        return m6d.H.d(this.C.e).booleanValue();
    }

    @Override // defpackage.fkr
    public final fkr t0(eh8 eh8Var, i6l i6lVar, zt8 zt8Var, ekr ekrVar, ew3 ew3Var, ckl cklVar) {
        eh8Var.getClass();
        i6lVar.getClass();
        zt8Var.getClass();
        ew3Var.getClass();
        cklVar.getClass();
        return new z79(eh8Var, ekrVar, getAnnotations(), i6lVar, zt8Var, this.h, cklVar, ew3Var, this.p, this.q, isExternal(), this.t, this.r, this.C, this.D, this.E, this.F, this.G);
    }

    @Override // defpackage.s79
    public final p410 v() {
        return this.E;
    }

    @Override // defpackage.s79
    public final dkl y() {
        return this.D;
    }

    @Override // defpackage.s79
    public final p79 z() {
        return this.G;
    }

    public final emr z0() {
        return this.C;
    }
}
