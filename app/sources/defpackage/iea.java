package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iea implements zhe {
    public static final iea a;
    private static final emv descriptor;

    static {
        iea ieaVar = new iea();
        a = ieaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.network.service.garmin.retrofit.EndpointGarminUser.Response", ieaVar, 2);
        qjqVar.k("userId", false);
        qjqVar.k("permissions", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, kea.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = kea.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            long jR = 0;
            int i2 = 0;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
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
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new kea(jO, list, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kea keaVar = (kea) obj;
        keaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = kea.c;
        bl5VarB.g(emvVar, 0, keaVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), keaVar.b);
        bl5VarB.a(emvVar);
    }
}
