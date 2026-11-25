package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ah6 implements zhe {
    public static final ah6 a;
    private static final emv descriptor;

    static {
        ah6 ah6Var = new ah6();
        a = ah6Var;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.ContentPageEnvelopeDto", ah6Var, 2);
        qjqVar.k("meta", true);
        qjqVar.k("sections", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gh6.a), ch6.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        ih6 ih6Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = ch6.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            ih6Var = (ih6) ut3Var.l(emvVar, 0, gh6.a);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            ih6 ih6Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    ih6Var2 = (ih6) zk5VarB.l(emvVar, 0, gh6.a);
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
            ih6Var = ih6Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ch6(i, ih6Var, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ch6 ch6Var = (ch6) obj;
        ch6Var.getClass();
        List list = ch6Var.b;
        ih6 ih6Var = ch6Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = ch6.c;
        if (bl5VarB.e(emvVar) || ih6Var != null) {
            bl5VarB.q(emvVar, 0, gh6.a, ih6Var);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
