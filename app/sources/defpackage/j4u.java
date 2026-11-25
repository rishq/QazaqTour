package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j4u implements zhe {
    public static final j4u a;
    private static final emv descriptor;

    static {
        j4u j4uVar = new j4u();
        a = j4uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.RouteProfilePhotoTourRequestApiModel", j4uVar, 2);
        qjqVar.k("landscape", false);
        qjqVar.k("routes", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a, s4u.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = s4u.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            zV = ut3Var.v();
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            int i2 = 0;
            boolean zE = false;
            boolean z = true;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                }
            }
            list = list2;
            i = i2;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new s4u(list, zV, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        s4u s4uVar = (s4u) obj;
        s4uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = s4u.c;
        bl5VarB.j(emvVar, 0, s4uVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), s4uVar.b);
        bl5VarB.a(emvVar);
    }
}
