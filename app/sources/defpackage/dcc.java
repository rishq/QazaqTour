package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dcc implements zhe {
    public static final dcc a;
    private static final emv descriptor;

    static {
        dcc dccVar = new dcc();
        a = dccVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.CancelledWebSub", dccVar, 1);
        qjqVar.k("updatedSub", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{fcc.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        j920 j920Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = fcc.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            j920Var = (j920) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            j920 j920Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    j920Var2 = (j920) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), j920Var2);
                    i2 = 1;
                }
            }
            j920Var = j920Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new fcc(i, j920Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fcc fccVar = (fcc) obj;
        fccVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) fcc.b[0].getValue(), fccVar.a);
        bl5VarB.a(emvVar);
    }
}
