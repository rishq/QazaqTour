package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bja implements zhe {
    public static final bja a;
    private static final emv descriptor;

    static {
        bja bjaVar = new bja();
        a = bjaVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.retention.EndpointRecurlyRenewalClaim.Request", bjaVar, 2);
        qjqVar.k("groupName", false);
        qjqVar.k(CoreConstants.CONTEXT_SCOPE_VALUE, false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = dja.c;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        jj1 jj1Var;
        lj1 lj1Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = dja.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            lj1Var = (lj1) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            jj1Var = (jj1) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            jj1 jj1Var2 = null;
            lj1 lj1Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    lj1Var2 = (lj1) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), lj1Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    jj1Var2 = (jj1) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), jj1Var2);
                    i2 |= 2;
                }
            }
            jj1Var = jj1Var2;
            lj1Var = lj1Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new dja(i, jj1Var, lj1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dja djaVar = (dja) obj;
        djaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = dja.c;
        bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), djaVar.a);
        bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), djaVar.b);
        bl5VarB.a(emvVar);
    }
}
