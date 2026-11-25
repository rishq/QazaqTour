package defpackage;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class vc20 implements zhe {
    public static final vc20 a;
    private static final emv descriptor;

    static {
        vc20 vc20Var = new vc20();
        a = vc20Var;
        qjq qjqVar = new qjq("com.qazaqtour.vendor.amplitude.management.api.models.domain.VariantDetails", vc20Var, 5);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("name", false);
        qjqVar.k("rolloutWeight", false);
        qjqVar.k("payload", false);
        qjqVar.k("description", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, sug.a, cn3.V(dah.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        bah bahVar;
        int i;
        String str2;
        String str3;
        int i2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            int iK = ut3Var.k();
            bah bahVar2 = (bah) ut3Var.l(emvVar, 3, dah.a);
            str = (String) ut3Var.l(emvVar, 4, gdx.a);
            bahVar = bahVar2;
            i = 31;
            str2 = strB;
            str3 = strB2;
            i2 = iK;
        } else {
            boolean z = true;
            int i3 = 0;
            int iN = 0;
            String str4 = null;
            bah bahVar3 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i3 |= 2;
                } else if (iY == 2) {
                    iN = zk5VarB.n(emvVar, 2);
                    i3 |= 4;
                } else if (iY == 3) {
                    bahVar3 = (bah) zk5VarB.l(emvVar, 3, dah.a);
                    i3 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i3 |= 16;
                }
            }
            str = str4;
            bahVar = bahVar3;
            i = i3;
            str2 = strJ;
            str3 = strJ2;
            i2 = iN;
        }
        zk5VarB.a(emvVar);
        return new xc20(i, i2, bahVar, str2, str3, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xc20 xc20Var = (xc20) obj;
        xc20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, xc20Var.a);
        bl5VarB.p(emvVar, 1, xc20Var.b);
        bl5VarB.B(2, xc20Var.c, emvVar);
        bl5VarB.q(emvVar, 3, dah.a, xc20Var.d);
        bl5VarB.q(emvVar, 4, gdx.a, xc20Var.e);
        bl5VarB.a(emvVar);
    }
}
