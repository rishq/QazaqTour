package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gv3 implements zhe {
    public static final gv3 a;
    private static final emv descriptor;

    static {
        gv3 gv3Var = new gv3();
        a = gv3Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.subscription.CachedUserSubscriptionData", gv3Var, 2);
        qjqVar.k("sinceEpoch", false);
        qjqVar.k("userSubscriptionData", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{bv9.a, iv3.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        j920 j920Var;
        wu9 wu9Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = iv3.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            wu9Var = (wu9) ut3Var.A(emvVar, 0, bv9.a, null);
            j920Var = (j920) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            j920 j920Var2 = null;
            wu9 wu9Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    wu9Var2 = (wu9) zk5VarB.A(emvVar, 0, bv9.a, wu9Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    j920Var2 = (j920) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), j920Var2);
                    i2 |= 2;
                }
            }
            j920Var = j920Var2;
            wu9Var = wu9Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new iv3(i, wu9Var, j920Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iv3 iv3Var = (iv3) obj;
        iv3Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = iv3.c;
        bl5VarB.k(emvVar, 0, bv9.a, new wu9(iv3Var.a));
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), iv3Var.b);
        bl5VarB.a(emvVar);
    }
}
