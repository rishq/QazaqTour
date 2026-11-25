package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kej implements zhe {
    public static final kej a;
    private static final emv descriptor;

    static {
        kej kejVar = new kej();
        a = kejVar;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.util.telemetry.export.LogManifest.SessionInformation", kejVar, 8);
        qjqVar.k("sessionID", false);
        qjqVar.k("startDate", false);
        qjqVar.k("endTime", true);
        qjqVar.k("navigatorRecordingIDs", true);
        qjqVar.k("osVersion", true);
        qjqVar.k("appVersion", true);
        qjqVar.k("buildNumber", true);
        qjqVar.k("crashID", true);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = mej.i;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, cn3.V(gdxVar), xvhVarArr[3].getValue(), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = mej.i;
        int i2 = 7;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            List list2 = (List) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            String str9 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 6, gdxVar);
            list = list2;
            str = (String) ut3Var.l(emvVar, 7, gdxVar);
            i = 255;
            str2 = str11;
            str3 = str10;
            str4 = str9;
            str5 = str8;
            str6 = strB;
            str7 = strB2;
        } else {
            boolean z = true;
            List list3 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            String strJ = null;
            String strJ2 = null;
            int i3 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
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
                        str16 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        list3 = (List) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), list3);
                        i3 |= 8;
                        break;
                    case 4:
                        str15 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        break;
                    case 5:
                        str14 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        str13 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        continue;
                    case 7:
                        str12 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 128;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 7;
            }
            list = list3;
            str = str12;
            i = i3;
            str2 = str13;
            str3 = str14;
            str4 = str15;
            str5 = str16;
            str6 = strJ;
            str7 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new mej(i, str6, str7, str5, list, str4, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mej mejVar = (mej) obj;
        mejVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = mej.i;
        String str = mejVar.a;
        String str2 = mejVar.h;
        String str3 = mejVar.g;
        String str4 = mejVar.f;
        String str5 = mejVar.e;
        List list = mejVar.d;
        String str6 = mejVar.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, mejVar.b);
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || !Intrinsics.f(list, y9a.b)) {
            bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
