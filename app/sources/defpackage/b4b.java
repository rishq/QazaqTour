package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b4b implements zhe {
    public static final b4b a;
    private static final emv descriptor;

    static {
        b4b b4bVar = new b4b();
        a = b4bVar;
        qjq qjqVar = new qjq("com.qazaqtour.vendor.amplitude.management.api.models.domain.ExperimentDetails", b4bVar, 7);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("name", false);
        qjqVar.k("description", false);
        qjqVar.k("rolloutPercentage", false);
        qjqVar.k("enabled", false);
        qjqVar.k("state", false);
        qjqVar.k("variants", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = d4b.h;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, sug.a, ig3.a, gdxVar, xvhVarArr[6].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        String str2;
        String str3;
        int i2;
        boolean z;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = d4b.h;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            int iK = ut3Var.k();
            boolean zV = ut3Var.v();
            String strB4 = ut3Var.B();
            list = (List) ut3Var.A(emvVar, 6, (egh) xvhVarArr[6].getValue(), null);
            i = 127;
            str = strB;
            str2 = strB2;
            str3 = strB3;
            i2 = iK;
            z = zV;
            str4 = strB4;
        } else {
            boolean z2 = true;
            List list2 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            int i3 = 0;
            int iN = 0;
            boolean zE = false;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z2 = false;
                        continue;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        strJ3 = zk5VarB.j(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        iN = zk5VarB.n(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        zE = zk5VarB.E(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        strJ4 = zk5VarB.j(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        list2 = (List) zk5VarB.A(emvVar, 6, (egh) xvhVarArr[6].getValue(), list2);
                        i3 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list2;
            i = i3;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            i2 = iN;
            z = zE;
            str4 = strJ4;
        }
        zk5VarB.a(emvVar);
        return new d4b(i, str, str2, str3, i2, z, str4, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        d4b d4bVar = (d4b) obj;
        d4bVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = d4b.h;
        bl5VarB.p(emvVar, 0, d4bVar.a);
        bl5VarB.p(emvVar, 1, d4bVar.b);
        bl5VarB.p(emvVar, 2, d4bVar.c);
        bl5VarB.B(3, d4bVar.d, emvVar);
        bl5VarB.j(emvVar, 4, d4bVar.e);
        bl5VarB.p(emvVar, 5, d4bVar.f);
        bl5VarB.k(emvVar, 6, (egh) xvhVarArr[6].getValue(), d4bVar.g);
        bl5VarB.a(emvVar);
    }
}
