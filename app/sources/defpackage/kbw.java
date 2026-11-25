package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kbw extends keh {
    public final bf1 h;
    public final boolean i;
    public final opv j;
    public final rg1 k;
    public final boolean l;

    public kbw(bf1 bf1Var, boolean z, opv opvVar, rg1 rg1Var, boolean z2) {
        opvVar.getClass();
        rg1Var.getClass();
        this.h = bf1Var;
        this.i = z;
        this.j = opvVar;
        this.k = rg1Var;
        this.l = z2;
    }

    @Override // defpackage.keh
    public final boolean I(Object obj, zmh zmhVar) {
        hg1 hg1Var = (hg1) obj;
        if (hg1Var instanceof gxh) {
            V();
            if (((gxh) hg1Var).g || this.k == rg1.TYPE_PARAMETER_BOUNDS) {
                return true;
            }
        }
        if (zmhVar == null || !zkh.G((vmh) zmhVar)) {
            return false;
        }
        opv opvVar = this.j;
        if (!((ug1) ((b00) opvVar.b).j).i(hg1Var)) {
            return false;
        }
        Object obj2 = opvVar.b;
        return true;
    }

    @Override // defpackage.keh
    public final a1 K() {
        return (ug1) ((b00) this.j.b).j;
    }

    @Override // defpackage.keh
    public final Iterable L(zmh zmhVar) {
        zmhVar.getClass();
        return ((vmh) zmhVar).getAnnotations();
    }

    @Override // defpackage.keh
    public final Iterable O() {
        zg1 annotations;
        bf1 bf1Var = this.h;
        return (bf1Var == null || (annotations = bf1Var.getAnnotations()) == null) ? y9a.b : annotations;
    }

    @Override // defpackage.keh
    public final rg1 P() {
        return this.k;
    }

    @Override // defpackage.keh
    public final d7h Q() {
        return (d7h) ((xvh) this.j.d).getValue();
    }

    @Override // defpackage.keh
    public final boolean R() {
        bf1 bf1Var = this.h;
        return (bf1Var instanceof lc20) && ((lc20) bf1Var).l != null;
    }

    @Override // defpackage.keh
    public final l730 T(i5h i5hVar, l730 l730Var) {
        if (l730Var != null) {
            return l730.a(l730Var, uen.NOT_NULL, false, 2);
        }
        if (i5hVar != null) {
            return i5hVar.a;
        }
        return null;
    }

    @Override // defpackage.keh
    public final boolean V() {
        Object obj = this.j.b;
        return false;
    }

    @Override // defpackage.keh
    public final zmh W(zmh zmhVar) {
        zmhVar.getClass();
        return c8j.M((vmh) zmhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.keh
    public final fvd X(cut cutVar) {
        cutVar.getClass();
        jua juaVar = t410.a;
        do4 do4VarC = ((vmh) cutVar).c0().C();
        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar != null) {
            return w69.f(x9lVar);
        }
        return null;
    }

    @Override // defpackage.keh
    public final boolean b0() {
        return this.l;
    }

    @Override // defpackage.keh
    public final /* bridge */ /* synthetic */ n410 c0() {
        return w2l.q;
    }

    @Override // defpackage.keh
    public final boolean f0() {
        return this.i;
    }

    @Override // defpackage.keh
    public final boolean g0(zmh zmhVar, zmh zmhVar2) {
        zmhVar.getClass();
        zmhVar2.getClass();
        return ((b1n) ((a1n) ((b00) this.j.b).l)).a((vmh) zmhVar, (vmh) zmhVar2);
    }

    @Override // defpackage.keh
    public final boolean i0() {
        return false;
    }

    @Override // defpackage.keh
    public final boolean j0(zmh zmhVar) {
        zmhVar.getClass();
        return ((vmh) zmhVar).g0() instanceof y6n;
    }

    public /* synthetic */ kbw(bf1 bf1Var, boolean z, opv opvVar, rg1 rg1Var) {
        this(bf1Var, z, opvVar, rg1Var, false);
    }
}
