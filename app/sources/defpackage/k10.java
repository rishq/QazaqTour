package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k10 implements zhe {
    public static final k10 a;
    private static final emv descriptor;

    static {
        k10 k10Var = new k10();
        a = k10Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.AllTrailsSubscription.BasePlan", k10Var, 2);
        qjqVar.k("basePlanId", false);
        qjqVar.k("pricingDetails", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, l20.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        n20 n20Var;
        int i;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            n20Var = (n20) ut3Var.A(emvVar, 1, l20.a, null);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            n20 n20Var2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    n20Var2 = (n20) zk5VarB.A(emvVar, 1, l20.a, n20Var2);
                    i2 |= 2;
                }
            }
            n20Var = n20Var2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new m10(i, strB, n20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        m10 m10Var = (m10) obj;
        m10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, m10Var.a);
        bl5VarB.k(emvVar, 1, l20.a, m10Var.b);
        bl5VarB.a(emvVar);
    }
}
