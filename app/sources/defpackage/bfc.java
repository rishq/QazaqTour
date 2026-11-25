package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bfc implements zhe {
    public static final bfc a;
    private static final emv descriptor;

    static {
        bfc bfcVar = new bfc();
        a = bfcVar;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsState.WebCancellationRetentionDiscount", bfcVar, 3);
        qjqVar.k("currentTier", false);
        qjqVar.k("isInTrial", false);
        qjqVar.k("renewalOffer", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{efc.d[0].getValue(), ig3.a, g2t.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        nnx nnxVar;
        j2t j2tVar;
        int i;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = efc.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            nnxVar = (nnx) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            zV = ut3Var.v();
            j2tVar = (j2t) ut3Var.A(emvVar, 2, g2t.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            boolean zE = false;
            nnx nnxVar2 = null;
            j2t j2tVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    nnxVar2 = (nnx) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), nnxVar2);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    j2tVar2 = (j2t) zk5VarB.A(emvVar, 2, g2t.a, j2tVar2);
                    i2 |= 4;
                }
            }
            nnxVar = nnxVar2;
            j2tVar = j2tVar2;
            i = i2;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new efc(i, nnxVar, zV, j2tVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        efc efcVar = (efc) obj;
        efcVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) efc.d[0].getValue(), efcVar.a);
        bl5VarB.j(emvVar, 1, efcVar.b);
        bl5VarB.k(emvVar, 2, g2t.a, efcVar.c);
        bl5VarB.a(emvVar);
    }
}
