package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yua implements zhe {
    public static final yua a;
    private static final /* synthetic */ qjq descriptor;

    static {
        yua yuaVar = new yua();
        a = yuaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationAllocation", yuaVar, 2);
        qjqVar.k("range", false);
        qjqVar.k("distributions", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh[] eghVarArr = ava.c;
        return new egh[]{eghVarArr[0], eghVarArr[1]};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objA;
        Object objA2;
        int i;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = ava.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            objA2 = ut3Var.A(qjqVar, 0, eghVarArr[0], null);
            objA = ut3Var.A(qjqVar, 1, eghVarArr[1], null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objA3 = null;
            Object objA4 = null;
            while (z) {
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    objA4 = zk5VarB.A(qjqVar, 0, eghVarArr[0], objA4);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    objA3 = zk5VarB.A(qjqVar, 1, eghVarArr[1], objA3);
                    i2 |= 2;
                }
            }
            objA = objA3;
            objA2 = objA4;
            i = i2;
        }
        zk5VarB.a(qjqVar);
        return new ava((List) objA2, (List) objA, i);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ava avaVar = (ava) obj;
        avaVar.getClass();
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = ava.c;
        bl5VarB.k(qjqVar, 0, eghVarArr[0], avaVar.a);
        bl5VarB.k(qjqVar, 1, eghVarArr[1], avaVar.b);
        bl5VarB.a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
