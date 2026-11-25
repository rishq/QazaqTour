package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dqo implements zhe {
    public static final dqo a;
    private static final emv descriptor;

    static {
        dqo dqoVar = new dqo();
        a = dqoVar;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.OverlaysMetadataResponse.OverlaysMetadataResponseItem", dqoVar, 2);
        qjqVar.k("legends", true);
        qjqVar.k(LinkHeader.Parameters.Type, true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = gqo.c;
        return new egh[]{xvhVarArr[0].getValue(), cn3.V((egh) xvhVarArr[1].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        fqo fqoVar;
        List list;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gqo.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
            fqoVar = (fqo) ut3Var.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            fqo fqoVar2 = null;
            List list2 = null;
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
                    fqoVar2 = (fqo) zk5VarB.l(emvVar, 1, (egh) xvhVarArr[1].getValue());
                    i2 |= 2;
                }
            }
            fqoVar = fqoVar2;
            list = list2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gqo(i, list, fqoVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gqo gqoVar = (gqo) obj;
        gqoVar.getClass();
        fqo fqoVar = gqoVar.b;
        List list = gqoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gqo.c;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || fqoVar != null) {
            bl5VarB.q(emvVar, 1, (egh) xvhVarArr[1].getValue(), fqoVar);
        }
        bl5VarB.a(emvVar);
    }
}
