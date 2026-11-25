package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gcu implements zhe {
    public static final gcu a;
    private static final emv descriptor;

    static {
        gcu gcuVar = new gcu();
        a = gcuVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingRouteResponseApiModel", gcuVar, 3);
        qjqVar.k("routes", false);
        qjqVar.k("costings", false);
        qjqVar.k("alerts", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = lcu.d;
        return new egh[]{xvhVarArr[0].getValue(), lov.a, xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        nov novVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = lcu.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            novVar = (nov) ut3Var.A(emvVar, 1, lov.a, null);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            List list3 = null;
            List list4 = null;
            nov novVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list4 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list4);
                    i2 |= 1;
                } else if (iY == 1) {
                    novVar2 = (nov) zk5VarB.A(emvVar, 1, lov.a, novVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list3 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list3);
                    i2 |= 4;
                }
            }
            list = list3;
            list2 = list4;
            i = i2;
            novVar = novVar2;
        }
        zk5VarB.a(emvVar);
        return new lcu(i, list2, novVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lcu lcuVar = (lcu) obj;
        lcuVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = lcu.d;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), lcuVar.a);
        bl5VarB.k(emvVar, 1, lov.a, lcuVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), lcuVar.c);
        bl5VarB.a(emvVar);
    }
}
