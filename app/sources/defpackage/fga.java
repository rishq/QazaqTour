package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fga implements zhe {
    public static final fga a;
    private static final emv descriptor;

    static {
        fga fgaVar = new fga();
        a = fgaVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.data.service.EndpointGetTrailNavigatorModalData.Response.NavigatorModal", fgaVar, 7);
        qjqVar.k("modalType", false);
        qjqVar.k("assetName", false);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("description", false);
        qjqVar.k("buttonText", false);
        qjqVar.k("dismissButtonText", false);
        qjqVar.k("modalSubType", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, cn3.V(gdxVar), gdxVar, gdxVar, gdxVar, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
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
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            i = 127;
            str2 = str8;
            str3 = strB;
            str4 = strB2;
            str5 = strB3;
            str6 = strB4;
            str7 = strB5;
        } else {
            boolean z = true;
            int i2 = 0;
            String str9 = null;
            String str10 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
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
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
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
                        str9 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = str9;
            i = i2;
            str2 = str10;
            str3 = strJ;
            str4 = strJ2;
            str5 = strJ3;
            str6 = strJ4;
            str7 = strJ5;
        }
        zk5VarB.a(emvVar);
        return new hga(i, str3, str4, str2, str5, str6, str7, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        hga hgaVar = (hga) obj;
        hgaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = hgaVar.a;
        String str2 = hgaVar.g;
        String str3 = hgaVar.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, hgaVar.b);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        bl5VarB.p(emvVar, 3, hgaVar.d);
        bl5VarB.p(emvVar, 4, hgaVar.e);
        bl5VarB.p(emvVar, 5, hgaVar.f);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
