package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r9u implements zhe {
    public static final r9u a;
    private static final emv descriptor;

    static {
        r9u r9uVar = new r9u();
        a = r9uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.request.RoutingMetadataRequestApiModel", r9uVar, 2);
        qjqVar.k("routes", false);
        qjqVar.k("activityUid", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{z9u.c[0].getValue(), fov.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        eov eovVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = z9u.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            eovVar = (eov) ut3Var.A(emvVar, 1, fov.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            eov eovVar2 = null;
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
                    eovVar2 = (eov) zk5VarB.A(emvVar, 1, fov.a, eovVar2);
                    i2 |= 2;
                }
            }
            list = list2;
            eovVar = eovVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new z9u(i, list, eovVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        z9u z9uVar = (z9u) obj;
        z9uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, (egh) z9u.c[0].getValue(), z9uVar.a);
        bl5VarB.k(emvVar, 1, fov.a, z9uVar.b);
        bl5VarB.a(emvVar);
    }
}
