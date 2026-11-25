package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ub0 implements zhe {
    public static final ub0 a;
    private static final emv descriptor;

    static {
        ub0 ub0Var = new ub0();
        a = ub0Var;
        qjq qjqVar = new qjq("com.alltrails.infra.experiment.experiments.payload.upsell.AmplitudeUpsellPayload", ub0Var, 2);
        qjqVar.k("components", true);
        qjqVar.k("footer", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ch5.b, cn3.V(wb0.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        bc0 bc0Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, ch5.b, null);
            bc0Var = (bc0) ut3Var.l(emvVar, 1, wb0.a);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            list = null;
            bc0 bc0Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list = (List) zk5VarB.A(emvVar, 0, ch5.b, list);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    bc0Var2 = (bc0) zk5VarB.l(emvVar, 1, wb0.a);
                    i2 |= 2;
                }
            }
            bc0Var = bc0Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cc0(i, list, bc0Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cc0 cc0Var = (cc0) obj;
        cc0Var.getClass();
        bc0 bc0Var = cc0Var.b;
        List list = cc0Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 0, ch5.b, list);
        }
        if (bl5VarB.e(emvVar) || bc0Var != null) {
            bl5VarB.q(emvVar, 1, wb0.a, bc0Var);
        }
        bl5VarB.a(emvVar);
    }
}
