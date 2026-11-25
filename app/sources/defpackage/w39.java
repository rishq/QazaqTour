package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w39 implements zhe {
    public static final w39 a;
    private static final emv descriptor;

    static {
        w39 w39Var = new w39();
        a = w39Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.promotion.DeprecatedPromotion", w39Var, 4);
        qjqVar.k("campaignId", true);
        qjqVar.k("textExtras", false);
        qjqVar.k("cta", false);
        qjqVar.k("skuKey", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = z39.e;
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), xvhVarArr[1].getValue(), gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        String str;
        String strB;
        String strB2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = z39.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String str2 = (String) ut3Var.l(emvVar, 0, gdx.a);
            map = (Map) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            str = str2;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            Map map2 = null;
            String str3 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str3 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    map2 = (Map) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), map2);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ2 = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                }
            }
            map = map2;
            str = str3;
            strB = strJ;
            strB2 = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new z39(i, str, map, strB, strB2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        z39 z39Var = (z39) obj;
        z39Var.getClass();
        String str = z39Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = z39.e;
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str);
        }
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), z39Var.b);
        bl5VarB.p(emvVar, 2, z39Var.c);
        bl5VarB.p(emvVar, 3, z39Var.d);
        bl5VarB.a(emvVar);
    }
}
