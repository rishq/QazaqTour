package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class oro extends hh8 implements nro {
    public final evd g;
    public final String h;

    /* JADX WARN: Illegal instructions before constructor call */
    public oro(z9l z9lVar, evd evdVar) {
        z9lVar.getClass();
        evdVar.getClass();
        yg1 yg1Var = ofj.d;
        fvd fvdVar = evdVar.a;
        super(z9lVar, yg1Var, fvdVar.c() ? fvd.e : fvdVar.g(), ysw.P0);
        this.g = evdVar;
        this.h = "package " + evdVar + " of " + z9lVar;
    }

    @Override // defpackage.eh8
    public final Object Q(ih8 ih8Var, Object obj) {
        return ih8Var.n(this, obj);
    }

    @Override // defpackage.hh8, defpackage.gh8
    public ysw c() {
        return ysw.P0;
    }

    @Override // defpackage.hh8, defpackage.eh8
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final z9l h() {
        eh8 eh8VarH = super.h();
        eh8VarH.getClass();
        return (z9l) eh8VarH;
    }

    @Override // defpackage.fh8, defpackage.df1
    public String toString() {
        return this.h;
    }
}
