package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kkn implements zhe {
    public static final kkn a;
    private static final emv descriptor;

    static {
        kkn kknVar = new kkn();
        a = kknVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationApiResponse", kknVar, 4);
        qjqVar.k("observationId", true);
        qjqVar.k("suggestions", true);
        qjqVar.k("details", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(ojj.a), cn3.V((egh) mln.e[1].getValue()), cn3.V(pkn.a), cn3.V(vkn.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Long l;
        xkn xknVar;
        rkn rknVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mln.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            List list2 = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            rkn rknVar2 = (rkn) ut3Var.l(emvVar, 2, pkn.a);
            list = list2;
            l = l2;
            xknVar = (xkn) ut3Var.l(emvVar, 3, vkn.a);
            rknVar = rknVar2;
            i = 15;
        } else {
            List list3 = null;
            Long l3 = null;
            xkn xknVar2 = null;
            rkn rknVar3 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    list3 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else if (iY == 2) {
                    rknVar3 = (rkn) zk5VarB.l(emvVar, 2, pkn.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    xknVar2 = (xkn) zk5VarB.l(emvVar, 3, vkn.a);
                    i2 |= 8;
                }
            }
            list = list3;
            l = l3;
            xknVar = xknVar2;
            rknVar = rknVar3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mln(i, l, list, rknVar, xknVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mln mlnVar = (mln) obj;
        mlnVar.getClass();
        xkn xknVar = mlnVar.d;
        rkn rknVar = mlnVar.c;
        List list = mlnVar.b;
        Long l = mlnVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mln.e;
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || rknVar != null) {
            bl5VarB.q(emvVar, 2, pkn.a, rknVar);
        }
        if (bl5VarB.e(emvVar) || xknVar != null) {
            bl5VarB.q(emvVar, 3, vkn.a, xknVar);
        }
        bl5VarB.a(emvVar);
    }
}
