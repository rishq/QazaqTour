package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gj1 implements zhe {
    public static final gj1 a;
    private static final emv descriptor;

    static {
        gj1 gj1Var = new gj1();
        a = gj1Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.data.renewal.ApiRenewalOffer", gj1Var, 2);
        qjqVar.k(CoreConstants.CONTEXT_SCOPE_VALUE, true);
        qjqVar.k("name", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = mj1.c;
        return new egh[]{cn3.V((egh) xvhVarArr[0].getValue()), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        lj1 lj1Var;
        jj1 jj1Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mj1.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jj1Var = (jj1) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            lj1Var = (lj1) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            lj1 lj1Var2 = null;
            jj1 jj1Var2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jj1Var2 = (jj1) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    lj1Var2 = (lj1) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            lj1Var = lj1Var2;
            jj1Var = jj1Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mj1(i, jj1Var, lj1Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mj1 mj1Var = (mj1) obj;
        mj1Var.getClass();
        lj1 lj1Var = mj1Var.b;
        jj1 jj1Var = mj1Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mj1.c;
        if (bl5VarB.e(emvVar) || jj1Var != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), jj1Var);
        }
        if (bl5VarB.e(emvVar) || lj1Var != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), lj1Var);
        }
        bl5VarB.a(emvVar);
    }
}
