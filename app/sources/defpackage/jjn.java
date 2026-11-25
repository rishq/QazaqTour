package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jjn extends z4 {
    public final /* synthetic */ byte c = 1;
    public final ga3 d;
    public final Object e;

    public jjn(qgn qgnVar, j5e j5eVar, ga3 ga3Var) {
        super(qgnVar);
        this.d = ga3Var;
        this.e = j5eVar;
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        byte b = this.c;
        njn njnVar = this.b;
        Object obj = this.e;
        ga3 ga3Var = this.d;
        switch (b) {
            case 0:
                try {
                    Object obj2 = ((j5e) obj).b;
                    cn1.d0(obj2, "The seed supplied is null");
                    njnVar.b(new ijn(mznVar, ga3Var, obj2));
                } catch (Throwable th) {
                    hvo.K(th);
                    v9a.error(th, mznVar);
                    return;
                }
                break;
            default:
                zmv zmvVar = new zmv(mznVar);
                wjn wjnVar = new wjn(zmvVar, ga3Var);
                zmvVar.c(wjnVar);
                ((qgn) obj).b(new c6j((Object) wjnVar, (byte) 5));
                njnVar.b(wjnVar);
                break;
        }
    }

    public jjn(ga3 ga3Var, qgn qgnVar, qgn qgnVar2) {
        super(qgnVar);
        this.d = ga3Var;
        this.e = qgnVar2;
    }
}
