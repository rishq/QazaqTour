package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class enr extends b1 {
    public final flr f;
    public final enr g;
    public final jn4 h;
    public final elr i;
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enr(flr flrVar, dkl dklVar, p410 p410Var, ysw yswVar, enr enrVar) {
        super(dklVar, p410Var, yswVar);
        flrVar.getClass();
        dklVar.getClass();
        this.f = flrVar;
        this.g = enrVar;
        this.h = szr.u(dklVar, flrVar.f);
        elr elrVar = (elr) m6d.f.d(flrVar.e);
        this.i = elrVar == null ? elr.CLASS : elrVar;
        this.j = m6d.g.d(flrVar.e).booleanValue();
        m6d.h.getClass();
    }

    @Override // defpackage.b1
    public final evd n() {
        return this.h.a();
    }
}
