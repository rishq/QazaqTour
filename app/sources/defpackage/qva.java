package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qva implements zhe {
    public static final qva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        qva qvaVar = new qva();
        a = qvaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationFlag", qvaVar, 5);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("variants", false);
        qjqVar.k("segments", false);
        qjqVar.k("dependencies", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh[] eghVarArr = sva.f;
        return new egh[]{gdx.a, eghVarArr[1], eghVarArr[2], cn3.V(eghVarArr[3]), cn3.V(eghVarArr[4])};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objL;
        Object objL2;
        int i;
        Object objA;
        Object objA2;
        String str;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = sva.f;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            objA2 = ut3Var.A(qjqVar, 1, eghVarArr[1], null);
            objA = ut3Var.A(qjqVar, 2, eghVarArr[2], null);
            Object objL3 = ut3Var.l(qjqVar, 3, eghVarArr[3]);
            objL2 = ut3Var.l(qjqVar, 4, eghVarArr[4]);
            objL = objL3;
            str = strB;
            i = 31;
        } else {
            boolean z = true;
            Object objL4 = null;
            objL = null;
            Object objA3 = null;
            Object objA4 = null;
            String strJ = null;
            int i2 = 0;
            while (z) {
                obj = obj;
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(qjqVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    objA4 = zk5VarB.A(qjqVar, 1, eghVarArr[1], objA4);
                    i2 |= 2;
                } else if (iY == 2) {
                    objA3 = zk5VarB.A(qjqVar, 2, eghVarArr[2], objA3);
                    i2 |= 4;
                } else if (iY == 3) {
                    objL = zk5VarB.l(qjqVar, 3, eghVarArr[3]);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return obj;
                    }
                    objL4 = zk5VarB.l(qjqVar, 4, eghVarArr[4]);
                    i2 |= 16;
                }
            }
            objL2 = objL4;
            i = i2;
            objA = objA3;
            objA2 = objA4;
            str = strJ;
        }
        zk5VarB.a(qjqVar);
        return new sva(i, str, (Map) objA2, (List) objA, (Set) objL, (Map) objL2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        sva svaVar = (sva) obj;
        svaVar.getClass();
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = sva.f;
        String str = svaVar.a;
        Map map = svaVar.e;
        Set set = svaVar.d;
        bl5VarB.p(qjqVar, 0, str);
        bl5VarB.k(qjqVar, 1, eghVarArr[1], svaVar.b);
        bl5VarB.k(qjqVar, 2, eghVarArr[2], svaVar.c);
        if (bl5VarB.e(qjqVar) || set != null) {
            bl5VarB.q(qjqVar, 3, eghVarArr[3], set);
        }
        if (bl5VarB.e(qjqVar) || map != null) {
            bl5VarB.q(qjqVar, 4, eghVarArr[4], map);
        }
        bl5VarB.a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
