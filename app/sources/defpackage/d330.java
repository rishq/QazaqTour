package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d330 implements zhe {
    public static final d330 a;
    private static final emv descriptor;

    static {
        d330 d330Var = new d330();
        a = d330Var;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.WidgetsApiModel.Temperature", d330Var, 4);
        qjqVar.k("day", false);
        qjqVar.k("highTemperature", false);
        qjqVar.k("lowTemperature", false);
        qjqVar.k("gradient", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{gdx.a, ql9Var, ql9Var, s3f.b};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        double d;
        double d2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            list = (List) ut3Var.A(emvVar, 3, s3f.b, null);
            i = 15;
            str = strB;
            d = dS;
            d2 = dS2;
        } else {
            boolean z = true;
            String strJ = null;
            double dG = 0.0d;
            double dG2 = 0.0d;
            List list2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    dG2 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    list2 = (List) zk5VarB.A(emvVar, 3, s3f.b, list2);
                    i2 |= 8;
                }
            }
            list = list2;
            i = i2;
            str = strJ;
            d = dG;
            d2 = dG2;
        }
        zk5VarB.a(emvVar);
        return new f330(i, str, d, d2, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        f330 f330Var = (f330) obj;
        f330Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = f330Var.a;
        List list = f330Var.d;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.l(emvVar, 1, f330Var.b);
        bl5VarB.l(emvVar, 2, f330Var.c);
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 3, s3f.b, list);
        }
        bl5VarB.a(emvVar);
    }
}
