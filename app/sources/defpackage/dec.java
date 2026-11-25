package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dec implements zhe {
    public static final dec a;
    private static final emv descriptor;

    static {
        dec decVar = new dec();
        a = decVar;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsState.CrossPlatRetentionGeneric", decVar, 3);
        qjqVar.k("tier", false);
        qjqVar.k("billDate", false);
        qjqVar.k("isWebSubscription", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gec.d[0].getValue(), gdx.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        boolean zV;
        String strB;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gec.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            nnxVar = (nnx) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            strB = ut3Var.B();
            zV = ut3Var.v();
            i = 7;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            nnx nnxVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), nnxVar2);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                }
            }
            nnxVar = nnxVar2;
            zV = zE;
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gec(i, nnxVar, strB, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gec gecVar = (gec) obj;
        gecVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) gec.d[0].getValue(), gecVar.a);
        bl5VarB.p(emvVar, 1, gecVar.b);
        bl5VarB.j(emvVar, 2, gecVar.c);
        bl5VarB.a(emvVar);
    }
}
