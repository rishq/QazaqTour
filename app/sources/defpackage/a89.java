package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class a89 extends gcw implements d79 {
    public final xlr F;
    public final dkl G;
    public final p410 H;
    public final of20 I;
    public final p79 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a89(eh8 eh8Var, gcw gcwVar, zg1 zg1Var, ckl cklVar, ew3 ew3Var, xlr xlrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var, ysw yswVar) {
        super(eh8Var, gcwVar, zg1Var, cklVar, ew3Var, yswVar == null ? ysw.P0 : yswVar);
        eh8Var.getClass();
        zg1Var.getClass();
        cklVar.getClass();
        ew3Var.getClass();
        xlrVar.getClass();
        dklVar.getClass();
        p410Var.getClass();
        of20Var.getClass();
        this.F = xlrVar;
        this.G = dklVar;
        this.H = p410Var;
        this.I = of20Var;
        this.J = p79Var;
    }

    @Override // defpackage.s79
    public final s4 M() {
        return this.F;
    }

    @Override // defpackage.gcw, defpackage.s4e
    public final s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        ckl cklVar2;
        eh8Var.getClass();
        ew3Var.getClass();
        zg1Var.getClass();
        gcw gcwVar = (gcw) q4eVar;
        if (cklVar == null) {
            ckl name = getName();
            name.getClass();
            cklVar2 = name;
        } else {
            cklVar2 = cklVar;
        }
        a89 a89Var = new a89(eh8Var, gcwVar, zg1Var, cklVar2, ew3Var, this.F, this.G, this.H, this.I, this.J, yswVar);
        a89Var.x = this.x;
        return a89Var;
    }

    @Override // defpackage.s79
    public final p410 v() {
        return this.H;
    }

    @Override // defpackage.s79
    public final dkl y() {
        return this.G;
    }

    @Override // defpackage.s79
    public final p79 z() {
        return this.J;
    }

    public /* synthetic */ a89(eh8 eh8Var, zg1 zg1Var, ckl cklVar, ew3 ew3Var, xlr xlrVar, dkl dklVar, p410 p410Var, of20 of20Var, p79 p79Var) {
        this(eh8Var, null, zg1Var, cklVar, ew3Var, xlrVar, dklVar, p410Var, of20Var, p79Var, null);
    }
}
