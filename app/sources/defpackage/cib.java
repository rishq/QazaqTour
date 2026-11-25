package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class cib implements zhe {
    public static final cib a;
    private static final emv descriptor;

    static {
        cib cibVar = new cib();
        a = cibVar;
        qjq qjqVar = new qjq("com.alltrails.shared.page.ui.data.dto.ExploreMoreCardDto", cibVar, 6);
        qjqVar.k("slug", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("subtitle", true);
        qjqVar.k("imageUrl", true);
        qjqVar.k("sponsorName", true);
        qjqVar.k("sponsorLogoImage", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(qyw.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        syw sywVar;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str6 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            sywVar = (syw) ut3Var.l(emvVar, 5, qyw.a);
            str2 = str9;
            i = 63;
            str3 = str8;
            str4 = str7;
            str5 = str6;
        } else {
            String str10 = null;
            syw sywVar2 = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str14 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str13 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str12 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        str11 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str10 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        sywVar2 = (syw) zk5VarB.l(emvVar, 5, qyw.a);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            str = str10;
            sywVar = sywVar2;
            str2 = str11;
            i = i2;
            str3 = str12;
            str4 = str13;
            str5 = str14;
        }
        zk5VarB.a(emvVar);
        return new eib(i, str5, str4, str3, str2, str, sywVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        eib eibVar = (eib) obj;
        eibVar.getClass();
        syw sywVar = eibVar.f;
        String str = eibVar.e;
        String str2 = eibVar.d;
        String str3 = eibVar.c;
        String str4 = eibVar.b;
        String str5 = eibVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || sywVar != null) {
            bl5VarB.q(emvVar, 5, qyw.a, sywVar);
        }
        bl5VarB.a(emvVar);
    }
}
