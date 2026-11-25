package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oda implements zhe {
    public static final oda a;
    private static final emv descriptor;

    static {
        oda odaVar = new oda();
        a = odaVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.service.EndpointFallFoliageStyle.FallFoliageStyleResponse", odaVar, 3);
        qjqVar.k(RtspHeaders.Values.LAYERS, true);
        qjqVar.k("schema", true);
        qjqVar.k("sources", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V((egh) qda.d[0].getValue());
        dah dahVar = dah.a;
        return new egh[]{eghVarV, cn3.V(dahVar), cn3.V(dahVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        bah bahVar;
        int i;
        bah bahVar2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = qda.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            list = (List) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            dah dahVar = dah.a;
            bahVar2 = (bah) ut3Var.l(emvVar, 1, dahVar);
            bahVar = (bah) ut3Var.l(emvVar, 2, dahVar);
            i = 7;
        } else {
            List list2 = null;
            bah bahVar3 = null;
            bah bahVar4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    list2 = (List) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    bahVar4 = (bah) zk5VarB.l(emvVar, 1, dah.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    bahVar3 = (bah) zk5VarB.l(emvVar, 2, dah.a);
                    i2 |= 4;
                }
            }
            list = list2;
            bahVar = bahVar3;
            i = i2;
            bahVar2 = bahVar4;
        }
        zk5VarB.a(emvVar);
        return new qda(i, list, bahVar2, bahVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qda qdaVar = (qda) obj;
        qdaVar.getClass();
        bah bahVar = qdaVar.c;
        bah bahVar2 = qdaVar.b;
        List list = qdaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = qda.d;
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || bahVar2 != null) {
            bl5VarB.q(emvVar, 1, dah.a, bahVar2);
        }
        if (bl5VarB.e(emvVar) || bahVar != null) {
            bl5VarB.q(emvVar, 2, dah.a, bahVar);
        }
        bl5VarB.a(emvVar);
    }
}
