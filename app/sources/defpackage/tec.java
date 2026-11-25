package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tec implements zhe {
    public static final tec a;
    private static final emv descriptor;

    static {
        tec tecVar = new tec();
        a = tecVar;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsState.NativeResumeCancelledSub", tecVar, 2);
        qjqVar.k("tier", false);
        qjqVar.k("hoursLeftInSub", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{wec.c[0].getValue(), ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        long jO;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = wec.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            nnxVar = (nnx) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            jO = ut3Var.o();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            nnx nnxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), nnxVar2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                }
            }
            nnxVar = nnxVar2;
            jO = jR;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new wec(i, nnxVar, jO);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wec wecVar = (wec) obj;
        wecVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) wec.c[0].getValue(), wecVar.a);
        bl5VarB.g(emvVar, 1, wecVar.b);
        bl5VarB.a(emvVar);
    }
}
