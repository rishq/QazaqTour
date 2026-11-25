package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j6t implements zhe {
    public static final j6t a;
    private static final emv descriptor;

    static {
        j6t j6tVar = new j6t();
        a = j6tVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.promotion.RepositoryPromotion", j6tVar, 6);
        qjqVar.k("campaignId", false);
        qjqVar.k("productId", false);
        qjqVar.k("offerId", false);
        qjqVar.k("sheetHeaderText", true);
        qjqVar.k("sheetSubHeaderText", true);
        qjqVar.k("sheetButtonText", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{s54.a, o20.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 5;
        int i3 = 3;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            u54 u54Var = (u54) ut3Var.A(emvVar, 0, s54.a, null);
            str = u54Var != null ? u54Var.a : null;
            q20 q20Var = (q20) ut3Var.A(emvVar, 1, o20.a, null);
            String str7 = q20Var != null ? q20Var.a : null;
            gdx gdxVar = gdx.a;
            String str8 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 4, gdxVar);
            str2 = (String) ut3Var.l(emvVar, 5, gdxVar);
            str3 = str9;
            str4 = str10;
            str5 = str8;
            i = 63;
            str6 = str7;
        } else {
            boolean z = true;
            int i4 = 0;
            str = null;
            String str11 = null;
            String str12 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        u54 u54Var2 = (u54) zk5VarB.A(emvVar, 0, s54.a, str != null ? new u54(str) : null);
                        str = u54Var2 != null ? u54Var2.a : null;
                        i4 |= 1;
                        break;
                    case 1:
                        q20 q20Var2 = (q20) zk5VarB.A(emvVar, 1, o20.a, str15 != null ? new q20(str15) : null);
                        str15 = q20Var2 != null ? q20Var2.a : null;
                        i4 |= 2;
                        break;
                    case 2:
                        str14 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i4 |= 4;
                        continue;
                    case 3:
                        str12 = (String) zk5VarB.l(emvVar, i3, gdx.a);
                        i4 |= 8;
                        continue;
                    case 4:
                        str13 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i4 |= 16;
                        continue;
                    case 5:
                        str11 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i4 |= 32;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i2 = 5;
                i3 = 3;
            }
            str2 = str11;
            str3 = str12;
            str4 = str13;
            str5 = str14;
            i = i4;
            str6 = str15;
        }
        String str16 = str;
        zk5VarB.a(emvVar);
        return new l6t(i, str16, str6, str5, str3, str4, str2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        l6t l6tVar = (l6t) obj;
        l6tVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        s54 s54Var = s54.a;
        String str = l6tVar.a;
        String str2 = l6tVar.f;
        String str3 = l6tVar.e;
        String str4 = l6tVar.d;
        bl5VarB.k(emvVar, 0, s54Var, new u54(str));
        bl5VarB.k(emvVar, 1, o20.a, new q20(l6tVar.b));
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 2, gdxVar, l6tVar.c);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 3, gdxVar, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 4, gdxVar, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 5, gdxVar, str2);
        }
        bl5VarB.a(emvVar);
    }
}
