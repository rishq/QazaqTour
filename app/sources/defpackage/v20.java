package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v20 implements zhe {
    public static final v20 a;
    private static final emv descriptor;

    static {
        v20 v20Var = new v20();
        a = v20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.AllTrailsSubscription.TrialOffer", v20Var, 4);
        qjqVar.k("productId", false);
        qjqVar.k("basePlan", false);
        qjqVar.k("trialPricingDetails", false);
        qjqVar.k("offerId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{o20.a, k10.a, l20.a, f20.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        n20 n20Var;
        m10 m10Var;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            q20 q20Var = (q20) ut3Var.A(emvVar, 0, o20.a, null);
            str = q20Var != null ? q20Var.a : null;
            m10 m10Var2 = (m10) ut3Var.A(emvVar, 1, k10.a, null);
            n20 n20Var2 = (n20) ut3Var.A(emvVar, 2, l20.a, null);
            h20 h20Var = (h20) ut3Var.A(emvVar, 3, f20.a, null);
            i = 15;
            n20Var = n20Var2;
            m10Var = m10Var2;
            str2 = h20Var != null ? h20Var.a : null;
        } else {
            boolean z = true;
            int i2 = 0;
            str = null;
            n20 n20Var3 = null;
            m10 m10Var3 = null;
            String str3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    q20 q20Var2 = (q20) zk5VarB.A(emvVar, 0, o20.a, str != null ? new q20(str) : null);
                    str = q20Var2 != null ? q20Var2.a : null;
                    i2 |= 1;
                } else if (iY == 1) {
                    m10Var3 = (m10) zk5VarB.A(emvVar, 1, k10.a, m10Var3);
                    i2 |= 2;
                } else if (iY == 2) {
                    n20Var3 = (n20) zk5VarB.A(emvVar, 2, l20.a, n20Var3);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    h20 h20Var2 = (h20) zk5VarB.A(emvVar, 3, f20.a, str3 != null ? new h20(str3) : null);
                    str3 = h20Var2 != null ? h20Var2.a : null;
                    i2 |= 8;
                }
            }
            i = i2;
            n20Var = n20Var3;
            m10Var = m10Var3;
            str2 = str3;
        }
        String str4 = str;
        zk5VarB.a(emvVar);
        return new x20(i, str4, m10Var, n20Var, str2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        x20 x20Var = (x20) obj;
        x20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, o20.a, new q20(x20Var.a));
        bl5VarB.k(emvVar, 1, k10.a, x20Var.b);
        bl5VarB.k(emvVar, 2, l20.a, x20Var.c);
        bl5VarB.k(emvVar, 3, f20.a, new h20(x20Var.d));
        bl5VarB.a(emvVar);
    }
}
