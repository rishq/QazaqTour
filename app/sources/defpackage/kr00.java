package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class kr00 implements zhe {
    public static final kr00 a;
    private static final emv descriptor;

    static {
        kr00 kr00Var = new kr00();
        a = kr00Var;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.envelope.TrendingTopSightPhotosDto", kr00Var, 2);
        qjqVar.k("meta", true);
        qjqVar.k("topSightPhotos", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(qr00.a), mr00.c[1].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        sr00 sr00Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mr00.c;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            sr00Var = (sr00) ut3Var.l(emvVar, 0, qr00.a);
            list = (List) ut3Var.A(emvVar, 1, (egh) xvhVarArr[1].getValue(), null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            List list2 = null;
            sr00 sr00Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    sr00Var2 = (sr00) zk5VarB.l(emvVar, 0, qr00.a);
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
            sr00Var = sr00Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mr00(i, sr00Var, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mr00 mr00Var = (mr00) obj;
        mr00Var.getClass();
        List list = mr00Var.b;
        sr00 sr00Var = mr00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mr00.c;
        if (bl5VarB.e(emvVar) || sr00Var != null) {
            bl5VarB.q(emvVar, 0, qr00.a, sr00Var);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 1, (egh) xvhVarArr[1].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
