package defpackage;

import com.appsflyer.AppsFlyerProperties;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class fkx implements zhe {
    public static final fkx a;
    private static final emv descriptor;

    static {
        fkx fkxVar = new fkx();
        a = fkxVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.SubscriptionInfo.PricingInfo", fkxVar, 6);
        qjqVar.k("renewalPrice", false);
        qjqVar.k(AppsFlyerProperties.CURRENCY_CODE, false);
        qjqVar.k("unitPrice", false);
        qjqVar.k("billingPeriod", false);
        qjqVar.k("promoPercent", true);
        qjqVar.k("promoPrice", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = hkx.g;
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, gdx.a, ql9Var, xvhVarArr[3].getValue(), cn3.V(ojj.a), cn3.V(ql9Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        a20 a20Var;
        Double d;
        int i;
        Long l;
        double d2;
        String str;
        double d3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = hkx.g;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS = ut3Var.s();
            String strB = ut3Var.B();
            double dS2 = ut3Var.s();
            a20 a20Var2 = (a20) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            Long l2 = (Long) ut3Var.l(emvVar, 4, ojj.a);
            a20Var = a20Var2;
            d = (Double) ut3Var.l(emvVar, 5, ql9.a);
            i = 63;
            l = l2;
            d2 = dS;
            str = strB;
            d3 = dS2;
        } else {
            boolean z = true;
            Long l3 = null;
            String strJ = null;
            int i3 = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            a20 a20Var3 = null;
            Double d4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        dG = zk5VarB.G(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        dG2 = zk5VarB.G(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        a20Var3 = (a20) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), a20Var3);
                        i3 |= 8;
                        break;
                    case 4:
                        l3 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                        i3 |= 16;
                        continue;
                    case 5:
                        d4 = (Double) zk5VarB.l(emvVar, i2, ql9.a);
                        i3 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            a20Var = a20Var3;
            d = d4;
            i = i3;
            l = l3;
            d2 = dG;
            str = strJ;
            d3 = dG2;
        }
        zk5VarB.a(emvVar);
        return new hkx(i, d2, str, d3, a20Var, l, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hkx hkxVar = (hkx) obj;
        hkxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = hkx.g;
        double d = hkxVar.a;
        Double d2 = hkxVar.f;
        Long l = hkxVar.e;
        bl5VarB.l(emvVar, 0, d);
        bl5VarB.p(emvVar, 1, hkxVar.b);
        bl5VarB.l(emvVar, 2, hkxVar.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), hkxVar.d);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 5, ql9.a, d2);
        }
        bl5VarB.a(emvVar);
    }
}
