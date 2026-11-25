package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lx20 implements zhe {
    public static final lx20 a;
    private static final emv descriptor;

    static {
        lx20 lx20Var = new lx20();
        a = lx20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.wear.schema.WearSchemaTurnByTurn", lx20Var, 3);
        qjqVar.k("enabled", false);
        qjqVar.k("banner", true);
        qjqVar.k("cueSheet", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a, cn3.V(ox20.a), nx20.d[2].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        qx20 qx20Var;
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = nx20.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            zV = ut3Var.v();
            qx20Var = (qx20) ut3Var.l(emvVar, 1, ox20.a);
            list = (List) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            i = 7;
        } else {
            int i2 = 0;
            boolean zE = false;
            boolean z = true;
            List list2 = null;
            qx20 qx20Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    qx20Var2 = (qx20) zk5VarB.l(emvVar, 1, ox20.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), list2);
                    i2 |= 4;
                }
            }
            list = list2;
            i = i2;
            qx20Var = qx20Var2;
            zV = zE;
        }
        zk5VarB.a(emvVar);
        return new nx20(i, zV, qx20Var, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nx20 nx20Var = (nx20) obj;
        nx20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = nx20.d;
        boolean z = nx20Var.a;
        List list = nx20Var.c;
        qx20 qx20Var = nx20Var.b;
        bl5VarB.j(emvVar, 0, z);
        if (bl5VarB.e(emvVar) || qx20Var != null) {
            bl5VarB.q(emvVar, 1, ox20.a, qx20Var);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
