package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jca implements zhe {
    public static final jca a;
    private static final emv descriptor;

    static {
        jca jcaVar = new jca();
        a = jcaVar;
        qjq qjqVar = new qjq("com.alltrails.user.lists.data.service.EndpointCompletedTrailsByUuid.Response", jcaVar, 2);
        qjqVar.k("trailIds", true);
        qjqVar.k("pageInfo", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{lca.c[0].getValue(), cn3.V(gca.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        ica icaVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = lca.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            icaVar = (ica) ut3Var.l(emvVar, 1, gca.a);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            ica icaVar2 = null;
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
                    icaVar2 = (ica) zk5VarB.l(emvVar, 1, gca.a);
                    i2 |= 2;
                }
            }
            list = list2;
            icaVar = icaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new lca(i, list, icaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lca lcaVar = (lca) obj;
        lcaVar.getClass();
        ica icaVar = lcaVar.b;
        List list = lcaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = lca.c;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || icaVar != null) {
            bl5VarB.q(emvVar, 1, gca.a, icaVar);
        }
        bl5VarB.a(emvVar);
    }
}
