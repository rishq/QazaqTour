package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wng {
    public final vng a;
    public final unm b;
    public final ofy c;

    public wng(vng vngVar, unm unmVar, ofy ofyVar) {
        vngVar.getClass();
        ofyVar.getClass();
        this.a = vngVar;
        this.b = unmVar;
        this.c = ofyVar;
    }

    public final long a(b40 b40Var) {
        b40Var.getClass();
        v78 v78Var = (v78) this.a;
        ekk ekkVarF = v78Var.p.f(b40Var.getLocalId());
        return ekkVarF == null ? v78Var.D(b40Var) : this.b.H0(b40Var, ekkVarF);
    }

    public final long b(b40 b40Var) {
        if (b40Var.getRemoteId() == 0) {
            String strJ = d6e.j(b40Var.getLocalId(), "Refusing to persist map by remote id: local id ", " has no remote id. A zero remote id matches an arbitrary unsynced map and would replace its children.");
            tfj.h(this.c.a(), "InsertOrUpdateMapUseCase", strJ, null, null, null, 28);
            k530.l(strJ);
            return 0L;
        }
        v78 v78Var = (v78) this.a;
        ekk ekkVarG = v78Var.p.g(b40Var.getRemoteId());
        if (ekkVarG == null) {
            return v78Var.D(b40Var);
        }
        b40Var.setLocalId(ekkVarG.a);
        return this.b.H0(b40Var, ekkVarG);
    }
}
