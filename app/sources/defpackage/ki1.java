package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ki1 implements zhe {
    public static final ki1 a;
    private static final emv descriptor;

    static {
        ki1 ki1Var = new ki1();
        a = ki1Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.subscription.ApiCoupon", ki1Var, 4);
        qjqVar.k("code", false);
        qjqVar.k("discountPercentage", true);
        qjqVar.k("discountSource", true);
        qjqVar.k("discountedPricePerYear", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(ojj.a), cn3.V(gdxVar), cn3.V(ql9.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Double d;
        int i;
        String str;
        Long l;
        String str2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            Long l2 = (Long) ut3Var.l(emvVar, 1, ojj.a);
            String str3 = (String) ut3Var.l(emvVar, 2, gdx.a);
            d = (Double) ut3Var.l(emvVar, 3, ql9.a);
            i = 15;
            str = str3;
            l = l2;
            str2 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            Double d2 = null;
            String str4 = null;
            Long l3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    l3 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    d2 = (Double) zk5VarB.l(emvVar, 3, ql9.a);
                    i2 |= 8;
                }
            }
            d = d2;
            i = i2;
            str = str4;
            l = l3;
            str2 = strJ;
        }
        zk5VarB.a(emvVar);
        return new mi1(i, str2, l, str, d);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mi1 mi1Var = (mi1) obj;
        mi1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = mi1Var.a;
        Double d = mi1Var.d;
        String str2 = mi1Var.c;
        Long l = mi1Var.b;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 1, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 3, ql9.a, d);
        }
        bl5VarB.a(emvVar);
    }
}
