package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z4b implements zhe {
    public static final z4b a;
    private static final emv descriptor;

    static {
        z4b z4bVar = new z4b();
        a = z4bVar;
        qjq qjqVar = new qjq("com.alltrails.vendor.amplitude.management.api.models.data.ExperimentListItem", z4bVar, 10);
        qjqVar.k("id", false);
        qjqVar.k(Action.KEY_ATTRIBUTE, false);
        qjqVar.k("name", false);
        qjqVar.k("description", false);
        qjqVar.k("projectId", false);
        qjqVar.k("rolloutPercentage", false);
        qjqVar.k("enabled", false);
        qjqVar.k("state", false);
        qjqVar.k("variants", false);
        qjqVar.k("rolloutWeights", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = b5b.k;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, gdxVar, gdxVar, sug.a, ig3.a, gdxVar, xvhVarArr[8].getValue(), xvhVarArr[9].getValue()};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Map map;
        int i;
        List list;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i2;
        boolean z;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = b5b.k;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            int iK = ut3Var.k();
            boolean zV = ut3Var.v();
            String strB6 = ut3Var.B();
            List list2 = (List) ut3Var.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), null);
            map = (Map) ut3Var.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), null);
            i = 1023;
            list = list2;
            str = strB;
            str2 = strB2;
            str3 = strB3;
            str4 = strB4;
            str5 = strB5;
            i2 = iK;
            z = zV;
            str6 = strB6;
        } else {
            boolean z2 = true;
            Map map2 = null;
            List list3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            String strJ6 = null;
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
                        strJ4 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        strJ5 = zk5VarB.j(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        iN = zk5VarB.n(emvVar, 5);
                        i3 |= 32;
                        break;
                    case 6:
                        zE = zk5VarB.E(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        strJ6 = zk5VarB.j(emvVar, 7);
                        i3 |= 128;
                        break;
                    case 8:
                        list3 = (List) zk5VarB.A(emvVar, 8, (egh) xvhVarArr[8].getValue(), list3);
                        i3 |= 256;
                        break;
                    case 9:
                        map2 = (Map) zk5VarB.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), map2);
                        i3 |= 512;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            map = map2;
            i = i3;
            list = list3;
            str = strJ;
            str2 = strJ2;
            str3 = strJ3;
            str4 = strJ4;
            str5 = strJ5;
            i2 = iN;
            z = zE;
            str6 = strJ6;
        }
        zk5VarB.a(emvVar);
        return new b5b(i, str, str2, str3, str4, str5, i2, z, str6, list, map);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        b5b b5bVar = (b5b) obj;
        b5bVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = b5b.k;
        bl5VarB.p(emvVar, 0, b5bVar.a);
        bl5VarB.p(emvVar, 1, b5bVar.b);
        bl5VarB.p(emvVar, 2, b5bVar.c);
        bl5VarB.p(emvVar, 3, b5bVar.d);
        bl5VarB.p(emvVar, 4, b5bVar.e);
        bl5VarB.B(5, b5bVar.f, emvVar);
        bl5VarB.j(emvVar, 6, b5bVar.g);
        bl5VarB.p(emvVar, 7, b5bVar.h);
        bl5VarB.k(emvVar, 8, (egh) xvhVarArr[8].getValue(), b5bVar.i);
        bl5VarB.k(emvVar, 9, (egh) xvhVarArr[9].getValue(), b5bVar.j);
        bl5VarB.a(emvVar);
    }
}
