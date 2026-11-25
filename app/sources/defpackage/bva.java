package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bva implements zhe {
    public static final bva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        bva bvaVar = new bva();
        a = bvaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationBucket", bvaVar, 3);
        qjqVar.k("selector", false);
        qjqVar.k("salt", false);
        qjqVar.k("allocations", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh[] eghVarArr = dva.d;
        return new egh[]{eghVarArr[0], gdx.a, eghVarArr[2]};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objA;
        Object objA2;
        int i;
        String strB;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = dva.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            objA2 = ut3Var.A(qjqVar, 0, eghVarArr[0], null);
            strB = ut3Var.B();
            objA = ut3Var.A(qjqVar, 2, eghVarArr[2], null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            Object objA3 = null;
            Object objA4 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    objA4 = zk5VarB.A(qjqVar, 0, eghVarArr[0], objA4);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ = zk5VarB.j(qjqVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    objA3 = zk5VarB.A(qjqVar, 2, eghVarArr[2], objA3);
                    i2 |= 4;
                }
            }
            objA = objA3;
            objA2 = objA4;
            i = i2;
            strB = strJ;
        }
        zk5VarB.a(qjqVar);
        return new dva(i, strB, (List) objA2, (List) objA);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        dva dvaVar = (dva) obj;
        dvaVar.getClass();
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = dva.d;
        bl5VarB.k(qjqVar, 0, eghVarArr[0], dvaVar.a);
        bl5VarB.p(qjqVar, 1, dvaVar.b);
        bl5VarB.k(qjqVar, 2, eghVarArr[2], dvaVar.c);
        bl5VarB.a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
