package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hec implements zhe {
    public static final hec a;
    private static final emv descriptor;

    static {
        hec hecVar = new hec();
        a = hecVar;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsState.ExpiringRetentionDiscount", hecVar, 1);
        qjqVar.k("retentionState", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{kec.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        k7b k7bVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = kec.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            k7bVar = (k7b) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            k7b k7bVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    k7bVar2 = (k7b) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), k7bVar2);
                    i2 = 1;
                }
            }
            k7bVar = k7bVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new kec(i, k7bVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kec kecVar = (kec) obj;
        kecVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) kec.b[0].getValue(), kecVar.a);
        bl5VarB.a(emvVar);
    }
}
