package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zkl implements zhe {
    public static final zkl a;
    private static final emv descriptor;

    static {
        zkl zklVar = new zkl();
        a = zklVar;
        qjq qjqVar = new qjq("com.alltrails.parks.passport.data.model.NationalParkVisitApiResponse", zklVar, 7);
        qjqVar.k("id", true);
        qjqVar.k("name", true);
        qjqVar.k("parkId", true);
        qjqVar.k("parkSlug", true);
        qjqVar.k("welcomeTitle", true);
        qjqVar.k("welcomeSubtitle", true);
        qjqVar.k("assetName", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojj.a), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        Long l;
        String str5;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str7 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 1, gdxVar);
            Long l2 = (Long) ut3Var.l(emvVar, 2, ojj.a);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 5, gdxVar);
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            i = 127;
            str2 = str11;
            str3 = str9;
            str4 = str10;
            l = l2;
            str5 = str8;
            str6 = str7;
        } else {
            Object obj = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            Long l3 = null;
            String str16 = null;
            String str17 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str17 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        str16 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        l3 = (Long) zk5VarB.l(emvVar, 2, ojj.a);
                        i2 |= 4;
                        continue;
                    case 3:
                        str14 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        continue;
                    case 4:
                        str15 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        continue;
                    case 5:
                        str13 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        str12 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str12;
            i = i2;
            str2 = str13;
            str3 = str14;
            str4 = str15;
            l = l3;
            str5 = str16;
            str6 = str17;
        }
        zk5VarB.a(emvVar);
        return new bll(i, l, str6, str5, str3, str4, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bll bllVar = (bll) obj;
        bllVar.getClass();
        String str = bllVar.g;
        String str2 = bllVar.f;
        String str3 = bllVar.e;
        String str4 = bllVar.d;
        Long l = bllVar.c;
        String str5 = bllVar.b;
        String str6 = bllVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 2, ojj.a, l);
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
        bl5VarB.a(emvVar);
    }
}
