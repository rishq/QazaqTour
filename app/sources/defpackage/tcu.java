package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tcu implements zhe {
    public static final tcu a;
    private static final emv descriptor;

    static {
        tcu tcuVar = new tcu();
        a = tcuVar;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.response.RoutingTakeMeThereResponseApiModel", tcuVar, 4);
        qjqVar.k("costings", false);
        qjqVar.k("routes", true);
        qjqVar.k("includeElevation", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{lov.a, edu.e[1].getValue(), ig3.a, cn3.V(vcu.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        nov novVar;
        adu aduVar;
        boolean z;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = edu.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            nov novVar2 = (nov) ut3Var.A(emvVar, 0, lov.a, null);
            List list2 = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            boolean zV = ut3Var.v();
            list = list2;
            novVar = novVar2;
            aduVar = (adu) ut3Var.l(emvVar, 3, vcu.a);
            z = zV;
            i = 15;
        } else {
            boolean z2 = true;
            boolean zE = false;
            int i2 = 0;
            List list3 = null;
            nov novVar3 = null;
            adu aduVar2 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    novVar3 = (nov) zk5VarB.A(emvVar, 0, lov.a, novVar3);
                    i2 |= 1;
                } else if (iY == 1) {
                    list3 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list3);
                    i2 |= 2;
                } else if (iY == 2) {
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    aduVar2 = (adu) zk5VarB.l(emvVar, 3, vcu.a);
                    i2 |= 8;
                }
            }
            list = list3;
            novVar = novVar3;
            aduVar = aduVar2;
            z = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new edu(i, novVar, list, z, aduVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        edu eduVar = (edu) obj;
        eduVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = edu.e;
        lov lovVar = lov.a;
        nov novVar = eduVar.a;
        adu aduVar = eduVar.d;
        boolean z = eduVar.c;
        List list = eduVar.b;
        bl5VarB.k(emvVar, 0, lovVar, novVar);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 2, z);
        }
        if (bl5VarB.e(emvVar) || aduVar != null) {
            bl5VarB.q(emvVar, 3, vcu.a, aduVar);
        }
        bl5VarB.a(emvVar);
    }
}
