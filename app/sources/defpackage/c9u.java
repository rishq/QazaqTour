package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c9u implements zhe {
    public static final c9u a;
    private static final emv descriptor;

    static {
        c9u c9uVar = new c9u();
        a = c9uVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.RoutingMapMatchRequestApiModel", c9uVar, 3);
        qjqVar.k("paths", false);
        qjqVar.k("routingMode", false);
        qjqVar.k("smartDraw", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = h9u.d;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        tov tovVar;
        List list;
        boolean zV;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = h9u.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            tovVar = (tov) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            zV = ut3Var.v();
            i = 7;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            tov tovVar2 = null;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else if (iY == 1) {
                    tovVar2 = (tov) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), tovVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                }
            }
            tovVar = tovVar2;
            list = list2;
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new h9u(i, list, tovVar, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        h9u h9uVar = (h9u) obj;
        h9uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = h9u.d;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), h9uVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), h9uVar.b);
        bl5VarB.j(emvVar, 2, h9uVar.c);
        bl5VarB.a(emvVar);
    }
}
