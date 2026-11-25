package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r8u implements zhe {
    public static final r8u a;
    private static final emv descriptor;

    static {
        r8u r8uVar = new r8u();
        a = r8uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingInfoResponseApiModel.CostingOptions.EnumOption", r8uVar, 1);
        qjqVar.k("values", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{t8u.b[0].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = t8u.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            list = (List) ((ut3) zk5VarB).A(emvVar, 0, (egh) xvhVarArr[0].getValue(), null);
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 0, (egh) xvhVarArr[0].getValue(), list2);
                    i2 = 1;
                }
            }
            list = list2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new t8u(i, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        t8u t8uVar = (t8u) obj;
        t8uVar.getClass();
        List list = t8uVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = t8u.b;
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 0, (egh) xvhVarArr[0].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
