package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ncu implements zhe {
    public static final ncu a;
    private static final emv descriptor;

    static {
        ncu ncuVar = new ncu();
        a = ncuVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.request.RoutingTakeMeThereRequestApiModel", ncuVar, 5);
        qjqVar.k("routingMode", false);
        qjqVar.k("locations", false);
        qjqVar.k("atMapId", true);
        qjqVar.k("activityUid", true);
        qjqVar.k("costings", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = scu.f;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), cn3.V(ojj.a), cn3.V(fov.a), cn3.V(lov.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        tov tovVar;
        eov eovVar;
        nov novVar;
        Long l;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = scu.f;
        int i2 = 0;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            tov tovVar2 = (tov) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            List list2 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            Long l2 = (Long) ut3Var.l(emvVar, 2, ojj.a);
            list = list2;
            tovVar = tovVar2;
            eovVar = (eov) ut3Var.l(emvVar, 3, fov.a);
            novVar = (nov) ut3Var.l(emvVar, 4, lov.a);
            l = l2;
            i = 31;
        } else {
            int i3 = 1;
            int i4 = 0;
            List list3 = null;
            tov tovVar3 = null;
            eov eovVar2 = null;
            nov novVar2 = null;
            Long l3 = null;
            while (i3 != 0) {
                obj = obj;
                int iY = zk5VarB.y(emvVar);
                int i5 = i2;
                if (iY == -1) {
                    i2 = i5;
                    i3 = i2;
                } else if (iY != 0) {
                    if (iY == 1) {
                        list3 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list3);
                        i4 |= 2;
                    } else if (iY == 2) {
                        l3 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                        i4 |= 4;
                    } else if (iY == 3) {
                        eovVar2 = (eov) zk5VarB.l(emvVar, 3, fov.a);
                        i4 |= 8;
                    } else {
                        if (iY != 4) {
                            lr6.g(iY);
                            return obj;
                        }
                        novVar2 = (nov) zk5VarB.l(emvVar, 4, lov.a);
                        i4 |= 16;
                    }
                    i2 = i5;
                } else {
                    tovVar3 = (tov) zk5VarB.A(emvVar, i5, (egh) xvhVarArr[i5].getValue(), tovVar3);
                    i4 |= 1;
                    i2 = i5;
                }
            }
            list = list3;
            tovVar = tovVar3;
            eovVar = eovVar2;
            novVar = novVar2;
            l = l3;
            i = i4;
        }
        zk5VarB.a(emvVar);
        return new scu(i, tovVar, list, l, eovVar, novVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        scu scuVar = (scu) obj;
        scuVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = scu.f;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        tov tovVar = scuVar.a;
        nov novVar = scuVar.e;
        eov eovVar = scuVar.d;
        Long l = scuVar.c;
        bl5VarB.k(emvVar, 0, eghVar, tovVar);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), scuVar.b);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || eovVar != null) {
            bl5VarB.q(emvVar, 3, fov.a, eovVar);
        }
        if (bl5VarB.e(emvVar) || novVar != null) {
            bl5VarB.q(emvVar, 4, lov.a, novVar);
        }
        bl5VarB.a(emvVar);
    }
}
