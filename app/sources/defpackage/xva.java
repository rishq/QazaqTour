package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xva implements zhe {
    public static final xva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        xva xvaVar = new xva();
        a = xvaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationVariant", xvaVar, 4);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("value", true);
        qjqVar.k("payload", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh[] eghVarArr = zva.f;
        eh1 eh1Var = eh1.a;
        return new egh[]{gdx.a, cn3.V(eh1Var), cn3.V(eh1Var), cn3.V(eghVarArr[3])};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objL;
        int i;
        Object obj;
        Object objL2;
        String str;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = zva.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            eh1 eh1Var = eh1.a;
            objL2 = ut3Var.l(qjqVar, 1, eh1Var);
            Object objL3 = ut3Var.l(qjqVar, 2, eh1Var);
            objL = ut3Var.l(qjqVar, 3, eghVarArr[3]);
            str = strB;
            obj = objL3;
            i = 15;
        } else {
            int i2 = 0;
            boolean z = true;
            Object objL4 = null;
            Object objL5 = null;
            Object objL6 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(qjqVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    objL6 = zk5VarB.l(qjqVar, 1, eh1.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    objL5 = zk5VarB.l(qjqVar, 2, eh1.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    objL4 = zk5VarB.l(qjqVar, 3, eghVarArr[3]);
                    i2 |= 8;
                }
            }
            objL = objL4;
            i = i2;
            obj = objL5;
            objL2 = objL6;
            str = strJ;
        }
        zk5VarB.a(qjqVar);
        return new zva(i, str, objL2, obj, (Map) objL);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        zva zvaVar = (zva) obj;
        zvaVar.getClass();
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = zva.f;
        String str = zvaVar.b;
        Map map = zvaVar.e;
        Object obj2 = zvaVar.d;
        Object obj3 = zvaVar.c;
        bl5VarB.p(qjqVar, 0, str);
        if (bl5VarB.e(qjqVar) || obj3 != null) {
            bl5VarB.q(qjqVar, 1, eh1.a, obj3);
        }
        if (bl5VarB.e(qjqVar) || obj2 != null) {
            bl5VarB.q(qjqVar, 2, eh1.a, obj2);
        }
        if (bl5VarB.e(qjqVar) || map != null) {
            bl5VarB.q(qjqVar, 3, eghVarArr[3], map);
        }
        bl5VarB.a(qjqVar);
    }

    @Override // defpackage.zhe
    public final egh[] typeParametersSerializers() {
        return isg.f;
    }
}
