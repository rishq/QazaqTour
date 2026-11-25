package defpackage;

import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gcc implements zhe {
    public static final gcc a;
    private static final emv descriptor;

    static {
        gcc gccVar = new gcc();
        a = gccVar;
        qjq qjqVar = new qjq("com.alltrails.shared.premium.upsell.ui.featurebenefits.FeatureBenefitsResult.ClaimedExpiringRetentionDiscount", gccVar, 2);
        qjqVar.k("offer", false);
        qjqVar.k("renewalDate", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{c20.a, ze30.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        e20 e20Var;
        ZonedDateTime zonedDateTime;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            e20Var = (e20) ut3Var.A(emvVar, 0, c20.a, null);
            zonedDateTime = (ZonedDateTime) ut3Var.A(emvVar, 1, ze30.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            e20Var = null;
            ZonedDateTime zonedDateTime2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    e20Var = (e20) zk5VarB.A(emvVar, 0, c20.a, e20Var);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    zonedDateTime2 = (ZonedDateTime) zk5VarB.A(emvVar, 1, ze30.a, zonedDateTime2);
                    i2 |= 2;
                }
            }
            zonedDateTime = zonedDateTime2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new icc(i, e20Var, zonedDateTime);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        icc iccVar = (icc) obj;
        iccVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, c20.a, iccVar.a);
        bl5VarB.k(emvVar, 1, ze30.a, iccVar.b);
        bl5VarB.a(emvVar);
    }
}
