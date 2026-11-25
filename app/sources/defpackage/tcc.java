package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tcc implements zhe {
    public static final tcc a;
    private static final emv descriptor;

    static {
        tcc tccVar = new tcc();
        a = tccVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.ResubscribeExpiredSub", tccVar, 1);
        qjqVar.k("tier", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{vcc.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = vcc.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            nnxVar = (nnx) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            nnx nnxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), nnxVar2);
                    i2 = 1;
                }
            }
            nnxVar = nnxVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new vcc(i, nnxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vcc vccVar = (vcc) obj;
        vccVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) vcc.b[0].getValue(), vccVar.a);
        bl5VarB.a(emvVar);
    }
}
