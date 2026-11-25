package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xfa implements zhe {
    public static final xfa a;
    private static final emv descriptor;

    static {
        xfa xfaVar = new xfa();
        a = xfaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.renewal.EndpointGetRenewalOffers.Response", xfaVar, 2);
        qjqVar.k("platform", true);
        qjqVar.k("offerGroups", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = zfa.c;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        smx smxVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = zfa.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            smxVar = (smx) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            smx smxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    smxVar2 = (smx) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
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
            smxVar = smxVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new zfa(i, smxVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zfa zfaVar = (zfa) obj;
        zfaVar.getClass();
        smx smxVar = zfaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = zfa.c;
        if (bl5VarB.e(emvVar) || smxVar != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), smxVar);
        }
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), zfaVar.b);
        bl5VarB.a(emvVar);
    }
}
