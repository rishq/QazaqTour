package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class egf implements zhe {
    public static final egf a;
    private static final emv descriptor;

    static {
        egf egfVar = new egf();
        a = egfVar;
        qjq qjqVar = new qjq("com.qazaqtour.guides.data.landing.GuidesLocationParkApiModel", egfVar, 7);
        qjqVar.k("ID", false);
        qjqVar.k("name", false);
        qjqVar.k("short_name", true);
        qjqVar.k("state_name", false);
        qjqVar.k("popularity", false);
        qjqVar.k("area_type_string", true);
        qjqVar.k("guides", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = jgf.h;
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, gdxVar, cn3.V(gdxVar), gdxVar, ql9.a, cn3.V(gdxVar), cn3.V((egh) xvhVarArr[6].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        String str;
        String str2;
        long j;
        String str3;
        String str4;
        double d;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = jgf.h;
        int i2 = 5;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String strB2 = ut3Var.B();
            double dS = ut3Var.s();
            String str6 = (String) ut3Var.l(emvVar, 5, gdxVar);
            list = (List) ut3Var.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
            i = 127;
            str = str6;
            str2 = str5;
            j = jO;
            str3 = strB;
            str4 = strB2;
            d = dS;
        } else {
            boolean z = true;
            long jR = 0;
            List list2 = null;
            String strJ = null;
            String strJ2 = null;
            double dG = 0.0d;
            int i3 = 0;
            String str7 = null;
            String str8 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        str8 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ2 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        dG = zk5VarB.G(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        str7 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 32;
                        continue;
                    case 6:
                        list2 = (List) zk5VarB.l(emvVar, 6, (egh) xvhVarArr[6].getValue());
                        i3 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
            }
            list = list2;
            i = i3;
            str = str7;
            str2 = str8;
            j = jR;
            str3 = strJ;
            str4 = strJ2;
            d = dG;
        }
        zk5VarB.a(emvVar);
        return new jgf(i, j, str3, str2, str4, d, str, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jgf jgfVar = (jgf) obj;
        jgfVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = jgf.h;
        long j = jgfVar.a;
        List list = jgfVar.g;
        String str = jgfVar.f;
        String str2 = jgfVar.c;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.p(emvVar, 1, jgfVar.b);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        bl5VarB.p(emvVar, 3, jgfVar.d);
        bl5VarB.l(emvVar, 4, jgfVar.e);
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 6, (egh) xvhVarArr[6].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
