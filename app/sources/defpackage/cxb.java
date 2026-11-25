package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cxb implements zhe {
    public static final cxb a;
    private static final emv descriptor;

    static {
        cxb cxbVar = new cxb();
        a = cxbVar;
        qjq qjqVar = new qjq("com.qazaqtour.explore.search.data.model.request.ExploreSuggestionsRequestApiModel.Location.Center", cxbVar, 2);
        qjqVar.k("lat", false);
        qjqVar.k("lng", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        double dS;
        double dS2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            i = 3;
            dS = ut3Var.s();
            dS2 = ut3Var.s();
        } else {
            boolean z = true;
            double dG = 0.0d;
            int i2 = 0;
            double dG2 = 0.0d;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG2 = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                }
            }
            i = i2;
            dS = dG2;
            dS2 = dG;
        }
        zk5VarB.a(emvVar);
        return new exb(dS, dS2, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        exb exbVar = (exb) obj;
        exbVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, exbVar.a);
        bl5VarB.l(emvVar, 1, exbVar.b);
        bl5VarB.a(emvVar);
    }
}
