package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u1u implements zhe {
    public static final u1u a;
    private static final emv descriptor;

    static {
        u1u u1uVar = new u1u();
        a = u1uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.request.RoutePhotoTourRequestApiModel", u1uVar, 2);
        qjqVar.k("landscape", false);
        qjqVar.k("routes", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a, c2u.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = c2u.c;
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
        return new c2u(list, zV, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        c2u c2uVar = (c2u) obj;
        c2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = c2u.c;
        bl5VarB.j(emvVar, 0, c2uVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), c2uVar.b);
        bl5VarB.a(emvVar);
    }
}
