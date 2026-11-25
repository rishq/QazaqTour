package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i9u implements zhe {
    public static final i9u a;
    private static final emv descriptor;

    static {
        i9u i9uVar = new i9u();
        a = i9uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMapMatchResponseApiModel", i9uVar, 3);
        qjqVar.k("routes", false);
        qjqVar.k("alerts", true);
        qjqVar.k("errors", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = q9u.d;
        return new egh[]{xvhVarArr[0].getValue(), xvhVarArr[1].getValue(), sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        List list2;
        int iK;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = q9u.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list2 = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            iK = ut3Var.k();
            i = 7;
        } else {
            boolean z = true;
            int iN = 0;
            int i2 = 0;
            List list3 = null;
            List list4 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list4 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list4);
                    i2 |= 1;
                } else if (iY == 1) {
                    list3 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list3);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 2);
                    i2 |= 4;
                }
            }
            list = list3;
            list2 = list4;
            iK = iN;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new q9u(i, list2, list, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        q9u q9uVar = (q9u) obj;
        q9uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = q9u.d;
        egh eghVar = (egh) xvhVarArr[0].getValue();
        List list = q9uVar.a;
        int i = q9uVar.c;
        List list2 = q9uVar.b;
        bl5VarB.k(emvVar, 0, eghVar, list);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list2, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
        }
        if (bl5VarB.e(emvVar) || i != 0) {
            bl5VarB.B(2, i, emvVar);
        }
        bl5VarB.a(emvVar);
    }
}
