package defpackage;

import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l20 implements zhe {
    public static final l20 a;
    private static final emv descriptor;

    static {
        l20 l20Var = new l20();
        a = l20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.QazaqTourSubscription.PricingDetails", l20Var, 4);
        qjqVar.k("billingPeriod", false);
        qjqVar.k("price", false);
        qjqVar.k("formattedText", false);
        qjqVar.k(AppsFlyerProperties.CURRENCY_CODE, false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{n20.e[0].getValue(), i20.a, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        a20 a20Var;
        String strB;
        k20 k20Var;
        String str;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = n20.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            a20 a20Var2 = (a20) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            k20 k20Var2 = (k20) ut3Var.A(emvVar, 1, i20.a, null);
            String strB2 = ut3Var.B();
            a20Var = a20Var2;
            strB = ut3Var.B();
            k20Var = k20Var2;
            str = strB2;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            a20 a20Var3 = null;
            String strJ = null;
            k20 k20Var3 = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    a20Var3 = (a20) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), a20Var3);
                    i2 |= 1;
                } else if (iY == 1) {
                    k20Var3 = (k20) zk5VarB.A(emvVar, 1, i20.a, k20Var3);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ2 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                }
            }
            a20Var = a20Var3;
            strB = strJ;
            k20Var = k20Var3;
            str = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new n20(i, a20Var, k20Var, str, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        n20 n20Var = (n20) obj;
        n20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) n20.e[0].getValue(), n20Var.a);
        bl5VarB.k(emvVar, 1, i20.a, new k20(n20Var.b));
        bl5VarB.p(emvVar, 2, n20Var.c);
        bl5VarB.p(emvVar, 3, n20Var.d);
        bl5VarB.a(emvVar);
    }
}
