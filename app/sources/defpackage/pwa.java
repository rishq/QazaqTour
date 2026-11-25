package defpackage;

import io.ktor.http.LinkHeader;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pwa implements zhe {
    public static final pwa a;
    private static final emv descriptor;

    static {
        pwa pwaVar = new pwa();
        a = pwaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.hike.together.data.model.EventApiModel", pwaVar, 11);
        qjqVar.k("id", false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("mapId", false);
        qjqVar.k("mapType", false);
        qjqVar.k("owner", false);
        qjqVar.k("scheduledDate", false);
        qjqVar.k("scheduledTime", false);
        qjqVar.k("timeZone", true);
        qjqVar.k("notes", true);
        qjqVar.k("attendees", true);
        qjqVar.k("attendeeCount", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = rwa.l;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, ojj.a, gdxVar, uya.a, gdxVar, gdxVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V((egh) xvhVarArr[9].getValue()), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        List list;
        Integer num;
        String str;
        String str2;
        int i;
        wya wyaVar;
        String str3;
        String str4;
        String str5;
        long j;
        String str6;
        String str7;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = rwa.l;
        int i2 = 7;
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            long jO = ut3Var.o();
            String strB3 = ut3Var.B();
            wya wyaVar2 = (wya) ut3Var.A(emvVar, 4, uya.a, null);
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 7, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 8, gdxVar);
            list = (List) ut3Var.l(emvVar, 9, (egh) xvhVarArr[9].getValue());
            num = (Integer) ut3Var.l(emvVar, 10, sug.a);
            str = str9;
            str2 = str8;
            i = 2047;
            wyaVar = wyaVar2;
            str3 = strB4;
            str4 = strB;
            str5 = strB2;
            j = jO;
            str6 = strB3;
            str7 = strB5;
        } else {
            boolean z = true;
            int i3 = 0;
            String str10 = null;
            String str11 = null;
            wya wyaVar3 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            long jR = 0;
            List list2 = null;
            Integer num2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strJ2 = zk5VarB.j(emvVar, 0);
                        i3 |= 1;
                        i2 = 7;
                        obj = null;
                        break;
                    case 1:
                        strJ3 = zk5VarB.j(emvVar, 1);
                        i3 |= 2;
                        i2 = 7;
                        obj = null;
                        break;
                    case 2:
                        jR = zk5VarB.r(emvVar, 2);
                        i3 |= 4;
                        i2 = 7;
                        obj = null;
                        break;
                    case 3:
                        strJ4 = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        i2 = 7;
                        obj = null;
                        break;
                    case 4:
                        wyaVar3 = (wya) zk5VarB.A(emvVar, 4, uya.a, wyaVar3);
                        i3 |= 16;
                        i2 = 7;
                        obj = null;
                        break;
                    case 5:
                        strJ = zk5VarB.j(emvVar, 5);
                        i3 |= 32;
                        i2 = 7;
                        obj = null;
                        break;
                    case 6:
                        strJ5 = zk5VarB.j(emvVar, 6);
                        i3 |= 64;
                        i2 = 7;
                        obj = null;
                        break;
                    case 7:
                        str11 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 128;
                        obj = null;
                        break;
                    case 8:
                        str10 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        obj = null;
                        break;
                    case 9:
                        list2 = (List) zk5VarB.l(emvVar, 9, (egh) xvhVarArr[9].getValue());
                        i3 |= 512;
                        obj = null;
                        break;
                    case 10:
                        num2 = (Integer) zk5VarB.l(emvVar, 10, sug.a);
                        i3 |= 1024;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            list = list2;
            num = num2;
            str = str10;
            str2 = str11;
            i = i3;
            wyaVar = wyaVar3;
            str3 = strJ;
            str4 = strJ2;
            str5 = strJ3;
            j = jR;
            str6 = strJ4;
            str7 = strJ5;
        }
        zk5VarB.a(emvVar);
        return new rwa(i, str4, str5, j, str6, wyaVar, str3, str7, str2, str, list, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        rwa rwaVar = (rwa) obj;
        rwaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = rwa.l;
        String str = rwaVar.a;
        Integer num = rwaVar.k;
        List list = rwaVar.j;
        String str2 = rwaVar.i;
        String str3 = rwaVar.h;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, rwaVar.b);
        bl5VarB.g(emvVar, 2, rwaVar.c);
        bl5VarB.p(emvVar, 3, rwaVar.d);
        bl5VarB.k(emvVar, 4, uya.a, rwaVar.e);
        bl5VarB.p(emvVar, 5, rwaVar.f);
        bl5VarB.p(emvVar, 6, rwaVar.g);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 7, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 8, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || list != null) {
            bl5VarB.q(emvVar, 9, (egh) xvhVarArr[9].getValue(), list);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 10, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
