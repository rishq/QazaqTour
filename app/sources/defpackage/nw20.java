package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nw20 implements zhe {
    public static final nw20 a;
    private static final emv descriptor;

    static {
        nw20 nw20Var = new nw20();
        a = nw20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.wear.schema.WearSchemaRouteLoaded", nw20Var, 2);
        qjqVar.k("routeLength", false);
        qjqVar.k("verifiedRoutePolylines", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ql9.a, cn3.V((egh) pw20.c[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        double dS;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pw20.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            dS = ut3Var.s();
            list = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            boolean z = true;
            double dG = 0.0d;
            List list2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            list = list2;
            i = i2;
            dS = dG;
        }
        zk5VarB.a(emvVar);
        return new pw20(i, dS, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pw20 pw20Var = (pw20) obj;
        pw20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pw20.c;
        double d = pw20Var.a;
        List list = pw20Var.b;
        bl5VarB.l(emvVar, 0, d);
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
