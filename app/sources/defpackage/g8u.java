package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g8u implements zhe {
    public static final g8u a;
    private static final emv descriptor;

    static {
        g8u g8uVar = new g8u();
        a = g8uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingInfoResponseApiModel", g8uVar, 3);
        qjqVar.k("routingTypes", false);
        qjqVar.k("costings", false);
        qjqVar.k("activityTypes", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = b9u.d;
        return new egh[]{xvhVarArr[0].getValue(), p8u.a, xvhVarArr[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int i;
        x8u x8uVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = b9u.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            x8uVar = (x8u) ut3Var.A(emvVar, 1, p8u.a, null);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            List list3 = null;
            List list4 = null;
            x8u x8uVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list4 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list4);
                    i2 |= 1;
                } else if (iY == 1) {
                    x8uVar2 = (x8u) zk5VarB.A(emvVar, 1, p8u.a, x8uVar2);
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
            x8uVar = x8uVar2;
        }
        zk5VarB.a(emvVar);
        return new b9u(i, list2, x8uVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        b9u b9uVar = (b9u) obj;
        b9uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = b9u.d;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), b9uVar.a);
        bl5VarB.k(emvVar, 1, p8u.a, b9uVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), b9uVar.c);
        bl5VarB.a(emvVar);
    }
}
