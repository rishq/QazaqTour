package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cu1 implements zhe {
    public static final cu1 a;
    private static final emv descriptor;

    static {
        cu1 cu1Var = new cu1();
        a = cu1Var;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.model.ArFinderLandmarkResponseApiModel", cu1Var, 3);
        qjqVar.k("pois", false);
        qjqVar.k("pagination", false);
        qjqVar.k("boundingBox", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) tu1.d[0].getValue()), cn3.V(ku1.a), cn3.V(du1.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        iu1 iu1Var;
        int i;
        mu1 mu1Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = tu1.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            mu1Var = (mu1) ut3Var.l(emvVar, 1, ku1.a);
            iu1Var = (iu1) ut3Var.l(emvVar, 2, du1.a);
            i = 7;
        } else {
            List list2 = null;
            iu1 iu1Var2 = null;
            mu1 mu1Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    mu1Var2 = (mu1) zk5VarB.l(emvVar, 1, ku1.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    iu1Var2 = (iu1) zk5VarB.l(emvVar, 2, du1.a);
                    i2 |= 4;
                }
            }
            list = list2;
            iu1Var = iu1Var2;
            i = i2;
            mu1Var = mu1Var2;
        }
        zk5VarB.a(emvVar);
        return new tu1(i, list, mu1Var, iu1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tu1 tu1Var = (tu1) obj;
        tu1Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, (egh) tu1.d[0].getValue(), tu1Var.a);
        bl5VarB.q(emvVar, 1, ku1.a, tu1Var.b);
        bl5VarB.q(emvVar, 2, du1.a, tu1Var.c);
        bl5VarB.a(emvVar);
    }
}
