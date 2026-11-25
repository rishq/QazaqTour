package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class aau implements zhe {
    public static final aau a;
    private static final emv descriptor;

    static {
        aau aauVar = new aau();
        a = aauVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMetadataResponseApiModel", aauVar, 2);
        qjqVar.k("routes", false);
        qjqVar.k("metadata", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{oau.c[0].getValue(), cau.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        hau hauVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = oau.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            hauVar = (hau) ut3Var.A(emvVar, 1, cau.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            hau hauVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    hauVar2 = (hau) zk5VarB.A(emvVar, 1, cau.a, hauVar2);
                    i2 |= 2;
                }
            }
            list = list2;
            hauVar = hauVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new oau(i, list, hauVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oau oauVar = (oau) obj;
        oauVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) oau.c[0].getValue(), oauVar.a);
        bl5VarB.k(emvVar, 1, cau.a, oauVar.b);
        bl5VarB.a(emvVar);
    }
}
