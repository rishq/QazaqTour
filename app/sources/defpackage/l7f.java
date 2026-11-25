package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l7f implements zhe {
    public static final l7f a;
    private static final emv descriptor;

    static {
        l7f l7fVar = new l7f();
        a = l7fVar;
        qjq qjqVar = new qjq("com.qazaqtour.report.conditions.data.network.GroundReportsResponse", l7fVar, 2);
        qjqVar.k("groundReports", true);
        qjqVar.k("pageInfo", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{n7f.c[0].getValue(), cn3.V(zto.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        duo duoVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = n7f.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            duoVar = (duo) ut3Var.l(emvVar, 1, zto.a);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            duo duoVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    duoVar2 = (duo) zk5VarB.l(emvVar, 1, zto.a);
                    i2 |= 2;
                }
            }
            list = list2;
            duoVar = duoVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new n7f(i, list, duoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        n7f n7fVar = (n7f) obj;
        n7fVar.getClass();
        duo duoVar = n7fVar.b;
        List list = n7fVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = n7f.c;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || duoVar != null) {
            bl5VarB.q(emvVar, 1, zto.a, duoVar);
        }
        bl5VarB.a(emvVar);
    }
}
