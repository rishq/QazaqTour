package defpackage;

import io.ktor.http.LinkHeader;
import java.time.ZonedDateTime;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oga implements zhe {
    public static final oga a;
    private static final emv descriptor;

    static {
        oga ogaVar = new oga();
        a = ogaVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.service.EndpointGetWildfireAlert.WildfireAlertApiModel", ogaVar, 10);
        qjqVar.k("id", false);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("shortName", true);
        qjqVar.k("content", true);
        qjqVar.k("contentHtml", true);
        qjqVar.k("alertType", true);
        qjqVar.k("status", true);
        qjqVar.k("updatedAt", true);
        qjqVar.k("startDate", true);
        qjqVar.k("endDate", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        egh eghVarV6 = cn3.V(gdxVar);
        af30 af30Var = af30.a;
        return new egh[]{ojj.a, eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, cn3.V(af30Var), cn3.V(af30Var), cn3.V(af30Var)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ZonedDateTime zonedDateTime;
        int i;
        ZonedDateTime zonedDateTime2;
        String str;
        String str2;
        String str3;
        ZonedDateTime zonedDateTime3;
        String str4;
        String str5;
        String str6;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 9;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str7 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str12 = (String) ut3Var.l(emvVar, 6, gdxVar);
            af30 af30Var = af30.a;
            ZonedDateTime zonedDateTime4 = (ZonedDateTime) ut3Var.l(emvVar, 7, af30Var);
            ZonedDateTime zonedDateTime5 = (ZonedDateTime) ut3Var.l(emvVar, 8, af30Var);
            zonedDateTime = (ZonedDateTime) ut3Var.l(emvVar, 9, af30Var);
            i = 1023;
            zonedDateTime2 = zonedDateTime4;
            str = str12;
            str2 = str11;
            str3 = str9;
            zonedDateTime3 = zonedDateTime5;
            str4 = str10;
            str5 = str8;
            str6 = str7;
            j = jO;
        } else {
            boolean z = true;
            long jR = 0;
            ZonedDateTime zonedDateTime6 = null;
            ZonedDateTime zonedDateTime7 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            ZonedDateTime zonedDateTime8 = null;
            String str16 = null;
            String str17 = null;
            String str18 = null;
            int i3 = 0;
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
                        str18 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        break;
                    case 2:
                        str17 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        break;
                    case 3:
                        str15 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        break;
                    case 4:
                        str16 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        break;
                    case 5:
                        str14 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        str13 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        break;
                    case 7:
                        zonedDateTime7 = (ZonedDateTime) zk5VarB.l(emvVar, 7, af30.a);
                        i3 |= 128;
                        break;
                    case 8:
                        zonedDateTime8 = (ZonedDateTime) zk5VarB.l(emvVar, 8, af30.a);
                        i3 |= 256;
                        break;
                    case 9:
                        zonedDateTime6 = (ZonedDateTime) zk5VarB.l(emvVar, i2, af30.a);
                        i3 |= 512;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 9;
            }
            zonedDateTime = zonedDateTime6;
            i = i3;
            zonedDateTime2 = zonedDateTime7;
            str = str13;
            str2 = str14;
            str3 = str15;
            zonedDateTime3 = zonedDateTime8;
            str4 = str16;
            str5 = str17;
            str6 = str18;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new qga(i, j, str6, str5, str3, str4, str2, str, zonedDateTime2, zonedDateTime3, zonedDateTime);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qga qgaVar = (qga) obj;
        qgaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = qgaVar.a;
        ZonedDateTime zonedDateTime = qgaVar.j;
        ZonedDateTime zonedDateTime2 = qgaVar.i;
        ZonedDateTime zonedDateTime3 = qgaVar.h;
        String str = qgaVar.g;
        String str2 = qgaVar.f;
        String str3 = qgaVar.e;
        String str4 = qgaVar.d;
        String str5 = qgaVar.c;
        String str6 = qgaVar.b;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || zonedDateTime3 != null) {
            bl5VarB.q(emvVar, 7, af30.a, zonedDateTime3);
        }
        if (bl5VarB.e(emvVar) || zonedDateTime2 != null) {
            bl5VarB.q(emvVar, 8, af30.a, zonedDateTime2);
        }
        if (bl5VarB.e(emvVar) || zonedDateTime != null) {
            bl5VarB.q(emvVar, 9, af30.a, zonedDateTime);
        }
        bl5VarB.a(emvVar);
    }
}
