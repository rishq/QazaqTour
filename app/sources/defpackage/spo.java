package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class spo implements zhe {
    public static final spo a;
    private static final emv descriptor;

    static {
        spo spoVar = new spo();
        a = spoVar;
        qjq qjqVar = new qjq("gradient", spoVar, 4);
        qjqVar.k("rgb", true);
        qjqVar.k("labels", true);
        qjqVar.k("imperial", true);
        qjqVar.k("metric", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V((egh) upo.f[1].getValue());
        aqo aqoVar = aqo.a;
        return new egh[]{s3f.b, eghVarV, cn3.V(aqoVar), cn3.V(aqoVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        cqo cqoVar;
        cqo cqoVar2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = upo.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            List list3 = (List) ut3Var.A(emvVar, 0, s3f.b, null);
            List list4 = (List) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            aqo aqoVar = aqo.a;
            cqo cqoVar3 = (cqo) ut3Var.l(emvVar, 2, aqoVar);
            list = list4;
            list2 = list3;
            cqoVar = (cqo) ut3Var.l(emvVar, 3, aqoVar);
            cqoVar2 = cqoVar3;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            List list5 = null;
            List list6 = null;
            cqo cqoVar4 = null;
            cqo cqoVar5 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list6 = (List) zk5VarB.A(emvVar, 0, s3f.b, list6);
                    i2 |= 1;
                } else if (iY == 1) {
                    list5 = (List) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                } else if (iY == 2) {
                    cqoVar5 = (cqo) zk5VarB.l(emvVar, 2, aqo.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    cqoVar4 = (cqo) zk5VarB.l(emvVar, 3, aqo.a);
                    i2 |= 8;
                }
            }
            list = list5;
            list2 = list6;
            cqoVar = cqoVar4;
            cqoVar2 = cqoVar5;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new upo(i, list2, list, cqoVar2, cqoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        upo upoVar = (upo) obj;
        upoVar.getClass();
        cqo cqoVar = upoVar.e;
        cqo cqoVar2 = upoVar.d;
        List list = upoVar.c;
        List list2 = upoVar.b;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = upo.f;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 0, s3f.b, list2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || cqoVar2 != null) {
            bl5VarB.q(emvVar, 2, aqo.a, cqoVar2);
        }
        if (bl5VarB.e(emvVar) || cqoVar != null) {
            bl5VarB.q(emvVar, 3, aqo.a, cqoVar);
        }
        bl5VarB.a(emvVar);
    }
}
