package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class yc20 implements zhe {
    public static final yc20 a;
    private static final emv descriptor;

    static {
        yc20 yc20Var = new yc20();
        a = yc20Var;
        qjq qjqVar = new qjq("com.alltrails.vendor.amplitude.management.api.models.data.VariantListItem", yc20Var, 5);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("name", false);
        qjqVar.k("payload", false);
        qjqVar.k("description", false);
        qjqVar.k("rolloutWeight", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, dah.a, gdxVar, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        bah bahVar;
        String str;
        String str2;
        String str3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            bah bahVar2 = (bah) ut3Var.A(emvVar, 2, dah.a, null);
            String strB3 = ut3Var.B();
            iK = ut3Var.k();
            bahVar = bahVar2;
            str = strB3;
            str2 = strB;
            str3 = strB2;
            i = 31;
        } else {
            boolean z = true;
            bah bahVar3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            int iN = 0;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ3 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    bahVar3 = (bah) zk5VarB.A(emvVar, 2, dah.a, bahVar3);
                    i2 |= 4;
                } else if (iY == 3) {
                    strJ = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 4);
                    i2 |= 16;
                }
            }
            iK = iN;
            bahVar = bahVar3;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ad20(i, iK, bahVar, str2, str3, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ad20 ad20Var = (ad20) obj;
        ad20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, ad20Var.a);
        bl5VarB.p(emvVar, 1, ad20Var.b);
        bl5VarB.k(emvVar, 2, dah.a, ad20Var.c);
        bl5VarB.p(emvVar, 3, ad20Var.d);
        bl5VarB.B(4, ad20Var.e, emvVar);
        bl5VarB.a(emvVar);
    }
}
