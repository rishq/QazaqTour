package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ox10 implements zhe {
    public static final ox10 a;
    private static final emv descriptor;

    static {
        ox10 ox10Var = new ox10();
        a = ox10Var;
        qjq qjqVar = new qjq("com.qazaqtour.feature.hike.together.data.model.UserEventsResponse", ox10Var, 2);
        qjqVar.k("events", true);
        qjqVar.k("pageInfo", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) qx10.c[0].getValue()), cn3.V(guo.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        iuo iuoVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qx10.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            iuoVar = (iuo) ut3Var.l(emvVar, 1, guo.a);
            i = 3;
        } else {
            List list2 = null;
            iuo iuoVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    iuoVar2 = (iuo) zk5VarB.l(emvVar, 1, guo.a);
                    i2 |= 2;
                }
            }
            list = list2;
            iuoVar = iuoVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new qx10(i, list, iuoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qx10 qx10Var = (qx10) obj;
        qx10Var.getClass();
        iuo iuoVar = qx10Var.b;
        List list = qx10Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = qx10.c;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || iuoVar != null) {
            bl5VarB.q(emvVar, 1, guo.a, iuoVar);
        }
        bl5VarB.a(emvVar);
    }
}
