package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class arv implements zhe {
    public static final arv a;
    private static final emv descriptor;

    static {
        arv arvVar = new arv();
        a = arvVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.sessionData.SessionDataExport.SessionDataSession.SessionDataSpan", arvVar, 13);
        qjqVar.k("id", false);
        qjqVar.k("spanName", false);
        qjqVar.k("parentID", true);
        qjqVar.k("startTime", false);
        qjqVar.k("endTime", false);
        qjqVar.k("metadata", true);
        qjqVar.k("logLevel", false);
        qjqVar.k("subsystem", false);
        qjqVar.k("category", false);
        qjqVar.k("startSource", false);
        qjqVar.k("endSource", true);
        qjqVar.k("cancelled", false);
        qjqVar.k("events", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = crv.n;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V((egh) xvhVarArr[5].getValue());
        erv ervVar = erv.a;
        egh eghVarV3 = cn3.V(ervVar);
        egh eghVarV4 = cn3.V((egh) xvhVarArr[12].getValue());
        ojj ojjVar = ojj.a;
        return new egh[]{gdxVar, gdxVar, eghVarV, ojjVar, ojjVar, eghVarV2, sug.a, gdxVar, gdxVar, ervVar, eghVarV3, ig3.a, eghVarV4};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        int i;
        grv grvVar;
        grv grvVar2;
        String str;
        Map map;
        int i2;
        boolean z;
        String str2;
        String str3;
        long j;
        long j2;
        String str4;
        String str5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = crv.n;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String str6 = (String) ut3Var.l(emvVar, 2, gdx.a);
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            Map map2 = (Map) ut3Var.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
            int iK = ut3Var.k();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            erv ervVar = erv.a;
            grv grvVar3 = (grv) ut3Var.A(emvVar, 9, ervVar, null);
            grv grvVar4 = (grv) ut3Var.l(emvVar, 10, ervVar);
            boolean zV = ut3Var.v();
            grvVar = grvVar4;
            list = (List) ut3Var.l(emvVar, 12, (egh) xvhVarArr[12].getValue());
            i = 8191;
            grvVar2 = grvVar3;
            str = str6;
            map = map2;
            i2 = iK;
            z = zV;
            str2 = strB;
            str3 = strB2;
            j = jO;
            j2 = jO2;
            str4 = strB3;
            str5 = strB4;
        } else {
            boolean z2 = true;
            int iN = 0;
            boolean zE = false;
            List list2 = null;
            grv grvVar5 = null;
            String str7 = null;
            Map map3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            long jR = 0;
            long jR2 = 0;
            int i3 = 0;
            grv grvVar6 = null;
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
                        str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        jR = zk5VarB.r(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        jR2 = zk5VarB.r(emvVar, 4);
                        i3 |= 16;
                        break;
                    case 5:
                        map3 = (Map) zk5VarB.l(emvVar, 5, (egh) xvhVarArr[5].getValue());
                        i3 |= 32;
                        break;
                    case 6:
                        iN = zk5VarB.n(emvVar, 6);
                        i3 |= 64;
                        break;
                    case 7:
                        strJ3 = zk5VarB.j(emvVar, 7);
                        i3 |= 128;
                        break;
                    case 8:
                        strJ4 = zk5VarB.j(emvVar, 8);
                        i3 |= 256;
                        break;
                    case 9:
                        grvVar5 = (grv) zk5VarB.A(emvVar, 9, erv.a, grvVar5);
                        i3 |= 512;
                        break;
                    case 10:
                        i3 |= 1024;
                        grvVar6 = (grv) zk5VarB.l(emvVar, 10, erv.a);
                        break;
                    case 11:
                        zE = zk5VarB.E(emvVar, 11);
                        i3 |= 2048;
                        break;
                    case 12:
                        i3 |= 4096;
                        list2 = (List) zk5VarB.l(emvVar, 12, (egh) xvhVarArr[12].getValue());
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            list = list2;
            i = i3;
            grvVar = grvVar6;
            grvVar2 = grvVar5;
            str = str7;
            map = map3;
            i2 = iN;
            z = zE;
            str2 = strJ;
            str3 = strJ2;
            j = jR;
            j2 = jR2;
            str4 = strJ3;
            str5 = strJ4;
        }
        zk5VarB.a(emvVar);
        return new crv(i, str2, str3, str, j, j2, map, i2, str4, str5, grvVar2, grvVar, z, list);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        crv crvVar = (crv) obj;
        crvVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = crv.n;
        String str = crvVar.a;
        List list = crvVar.m;
        grv grvVar = crvVar.k;
        Map map = crvVar.f;
        String str2 = crvVar.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, crvVar.b);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        bl5VarB.g(emvVar, 3, crvVar.d);
        bl5VarB.g(emvVar, 4, crvVar.e);
        if (bl5VarB.e(emvVar) || map != null) {
            bl5VarB.q(emvVar, 5, (egh) xvhVarArr[5].getValue(), map);
        }
        bl5VarB.B(6, crvVar.g, emvVar);
        bl5VarB.p(emvVar, 7, crvVar.h);
        bl5VarB.p(emvVar, 8, crvVar.i);
        erv ervVar = erv.a;
        bl5VarB.k(emvVar, 9, ervVar, crvVar.j);
        if (bl5VarB.e(emvVar) || grvVar != null) {
            bl5VarB.q(emvVar, 10, ervVar, grvVar);
        }
        bl5VarB.j(emvVar, 11, crvVar.l);
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 12, (egh) xvhVarArr[12].getValue(), list);
        }
        bl5VarB.a(emvVar);
    }
}
