package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kva implements zhe {
    public static final kva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        kva kvaVar = new kva();
        a = kvaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationDistribution", kvaVar, 2);
        qjqVar.k("variant", false);
        qjqVar.k("range", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, mva.c[1]};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objA;
        int i;
        String strB;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = mva.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            objA = ut3Var.A(qjqVar, 1, eghVarArr[1], null);
            i = 3;
        } else {
            int i2 = 0;
            boolean z = true;
            Object objA2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(qjqVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    objA2 = zk5VarB.A(qjqVar, 1, eghVarArr[1], objA2);
                    i2 |= 2;
                }
            }
            objA = objA2;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(qjqVar);
        return new mva(i, strB, (List) objA);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mva mvaVar = (mva) obj;
        mvaVar.getClass();
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = mva.c;
        bl5VarB.p(qjqVar, 0, mvaVar.a);
        bl5VarB.k(qjqVar, 1, eghVarArr[1], mvaVar.b);
        bl5VarB.a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
