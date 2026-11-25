package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ihu implements zhe {
    public static final ihu a;
    private static final emv descriptor;

    static {
        ihu ihuVar = new ihu();
        a = ihuVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.hike.together.data.model.SaveEventRequest", ihuVar, 7);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("mapId", false);
        qjqVar.k("mapType", false);
        qjqVar.k("scheduledDate", false);
        qjqVar.k("scheduledTime", false);
        qjqVar.k("timeZone", false);
        qjqVar.k("notes", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, ojj.a, gdxVar, gdxVar, gdxVar, gdxVar, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        long j;
        String str3;
        String str4;
        String str5;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            long jO = ut3Var.o();
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 6, gdx.a);
            i = 127;
            str2 = strB;
            j = jO;
            str3 = strB2;
            str4 = strB3;
            str5 = strB4;
            str6 = strB5;
        } else {
            boolean z = true;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            long jR = 0;
            int i2 = 0;
            String str7 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        jR = zk5VarB.r(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        strJ2 = zk5VarB.j(emvVar, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        strJ3 = zk5VarB.j(emvVar, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        strJ4 = zk5VarB.j(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        strJ5 = zk5VarB.j(emvVar, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = str7;
            i = i2;
            str2 = strJ;
            j = jR;
            str3 = strJ2;
            str4 = strJ3;
            str5 = strJ4;
            str6 = strJ5;
        }
        zk5VarB.a(emvVar);
        return new khu(i, str2, j, str3, str4, str5, str6, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        khu khuVar = (khu) obj;
        khuVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, khuVar.a);
        bl5VarB.g(emvVar, 1, khuVar.b);
        bl5VarB.p(emvVar, 2, khuVar.c);
        bl5VarB.p(emvVar, 3, khuVar.d);
        bl5VarB.p(emvVar, 4, khuVar.e);
        bl5VarB.p(emvVar, 5, khuVar.f);
        bl5VarB.q(emvVar, 6, gdx.a, khuVar.g);
        bl5VarB.a(emvVar);
    }
}
