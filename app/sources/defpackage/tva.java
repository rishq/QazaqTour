package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tva implements zhe {
    public static final tva a;
    private static final /* synthetic */ qjq descriptor;

    static {
        tva tvaVar = new tva();
        a = tvaVar;
        qjq qjqVar = new qjq("com.amplitude.experiment.evaluation.EvaluationSegment", tvaVar, 4);
        qjqVar.k("bucket", true);
        qjqVar.k("conditions", true);
        qjqVar.k("variant", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh[] eghVarArr = vva.e;
        return new egh[]{cn3.V(bva.a), cn3.V(eghVarArr[1]), cn3.V(gdx.a), cn3.V(eghVarArr[3])};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Object objL;
        Object objL2;
        Object objL3;
        Object objL4;
        int i;
        qjq qjqVar = descriptor;
        zk5 zk5VarB = xh8Var.b(qjqVar);
        egh[] eghVarArr = vva.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            objL3 = ut3Var.l(qjqVar, 0, bva.a);
            Object objL5 = ut3Var.l(qjqVar, 1, eghVarArr[1]);
            objL4 = ut3Var.l(qjqVar, 2, gdx.a);
            objL2 = ut3Var.l(qjqVar, 3, eghVarArr[3]);
            objL = objL5;
            i = 15;
        } else {
            Object objL6 = null;
            Object objL7 = null;
            Object objL8 = null;
            objL = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(qjqVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    objL7 = zk5VarB.l(qjqVar, 0, bva.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    objL = zk5VarB.l(qjqVar, 1, eghVarArr[1]);
                    i2 |= 2;
                } else if (iY == 2) {
                    objL8 = zk5VarB.l(qjqVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    objL6 = zk5VarB.l(qjqVar, 3, eghVarArr[3]);
                    i2 |= 8;
                }
            }
            objL2 = objL6;
            objL3 = objL7;
            objL4 = objL8;
            i = i2;
        }
        zk5VarB.a(qjqVar);
        return new vva(i, (dva) objL3, (List) objL, (String) objL4, (Map) objL2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vva vvaVar = (vva) obj;
        vvaVar.getClass();
        Map map = vvaVar.d;
        String str = vvaVar.c;
        List list = vvaVar.b;
        dva dvaVar = vvaVar.a;
        qjq qjqVar = descriptor;
        bl5 bl5VarB = taaVar.b(qjqVar);
        egh[] eghVarArr = vva.e;
        if (bl5VarB.e(qjqVar) || dvaVar != null) {
            bl5VarB.q(qjqVar, 0, bva.a, dvaVar);
        }
        if (bl5VarB.e(qjqVar) || list != null) {
            bl5VarB.q(qjqVar, 1, eghVarArr[1], list);
        }
        if (bl5VarB.e(qjqVar) || str != null) {
            bl5VarB.q(qjqVar, 2, gdx.a, str);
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
