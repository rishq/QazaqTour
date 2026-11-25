package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kgx implements zhe {
    public static final kgx a;
    private static final emv descriptor;

    static {
        kgx kgxVar = new kgx();
        a = kgxVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.subscription.mgmt.ui.SubManagementRoute.FeatureBenefits", kgxVar, 1);
        qjqVar.k("state", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{mgx.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ffc ffcVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mgx.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            ffcVar = (ffc) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            ffc ffcVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ffcVar2 = (ffc) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), ffcVar2);
                    i2 = 1;
                }
            }
            ffcVar = ffcVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mgx(i, ffcVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mgx mgxVar = (mgx) obj;
        mgxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) mgx.b[0].getValue(), mgxVar.a);
        bl5VarB.a(emvVar);
    }
}
