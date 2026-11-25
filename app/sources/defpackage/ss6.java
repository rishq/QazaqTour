package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ss6 {
    public static final caz c;
    public final ofy a;
    public final hm2 b;

    static {
        daz dazVar = eaz.V0;
        nfy[] nfyVarArr = {fb20.r};
        dazVar.getClass();
        c = new caz("CreateListAnalyticsLogger", nfyVarArr);
    }

    public ss6(ofy ofyVar, hm2 hm2Var) {
        ofyVar.getClass();
        hm2Var.getClass();
        this.a = ofyVar;
        this.b = hm2Var;
    }

    public final void a(sy0 sy0Var) {
        ofy ofyVar = this.a;
        caz cazVar = c;
        ofyVar.f(cazVar);
        try {
            new laz(ofyVar, cazVar).a(new tz0(sy0Var));
            ofyVar.c(cazVar);
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }
}
