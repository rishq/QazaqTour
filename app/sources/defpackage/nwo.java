package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class nwo implements zhe {
    public static final nwo a;
    private static final emv descriptor;

    static {
        nwo nwoVar = new nwo();
        a = nwoVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.PageUiEnvelopeDto", nwoVar, 2);
        qjqVar.k("meta", true);
        qjqVar.k("sections", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(qwo.a), pwo.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        swo swoVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pwo.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            swoVar = (swo) ut3Var.l(emvVar, 0, qwo.a);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            swo swoVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    swoVar2 = (swo) zk5VarB.l(emvVar, 0, qwo.a);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), list2);
                    i2 |= 2;
                }
            }
            list = list2;
            swoVar = swoVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new pwo(i, swoVar, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pwo pwoVar = (pwo) obj;
        pwoVar.getClass();
        List list = pwoVar.b;
        swo swoVar = pwoVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pwo.c;
        if (bl5VarB.e(emvVar) || swoVar != null) {
            bl5VarB.q(emvVar, 0, qwo.a, swoVar);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
