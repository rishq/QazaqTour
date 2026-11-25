package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wxp implements zhe {
    public static final wxp a;
    private static final emv descriptor;

    static {
        wxp wxpVar = new wxp();
        a = wxpVar;
        qjq qjqVar = new qjq("com.qazaqtour.permits.data.model.PermitAvailabilityDateApiModel", wxpVar, 13);
        qjqVar.k("tripDate", true);
        qjqVar.k("seasonStartDate", true);
        qjqVar.k("seasonEndDate", true);
        qjqVar.k("name", true);
        qjqVar.k("applicationOpensAt", true);
        qjqVar.k("applicationClosesAt", true);
        qjqVar.k("resultsAvailableAt", true);
        qjqVar.k("availableQuota", true);
        qjqVar.k("remaining", true);
        qjqVar.k("isWalkup", true);
        qjqVar.k("applicationUrl", true);
        qjqVar.k("permitPeriodId", true);
        qjqVar.k("permitPeriodName", true);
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
        egh eghVarV7 = cn3.V(gdxVar);
        sug sugVar = sug.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, eghVarV7, cn3.V(sugVar), cn3.V(sugVar), cn3.V(ig3.a), cn3.V(gdxVar), cn3.V(ojj.a), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Integer num;
        String str;
        int i;
        Long l;
        String str2;
        Boolean bool;
        Integer num2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 10;
        boolean z = false;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str10 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str12 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str13 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str14 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str15 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str16 = (String) ut3Var.l(emvVar, 6, gdxVar);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 7, sugVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 8, sugVar);
            Boolean bool2 = (Boolean) ut3Var.l(emvVar, 9, ig3.a);
            String str17 = (String) ut3Var.l(emvVar, 10, gdxVar);
            num = num4;
            Long l2 = (Long) ut3Var.l(emvVar, 11, ojj.a);
            str = (String) ut3Var.l(emvVar, 12, gdxVar);
            i = 8191;
            l = l2;
            str2 = str17;
            bool = bool2;
            num2 = num3;
            str3 = str16;
            str4 = str15;
            str5 = str13;
            str6 = str14;
            str7 = str12;
            str8 = str11;
            str9 = str10;
        } else {
            Object obj = null;
            String str18 = null;
            num = null;
            Long l3 = null;
            String str19 = null;
            Boolean bool3 = null;
            Integer num5 = null;
            String str20 = null;
            String str21 = null;
            String str22 = null;
            String str23 = null;
            String str24 = null;
            String str25 = null;
            String str26 = null;
            boolean z2 = true;
            int i3 = 0;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z;
                        z2 = z;
                        i2 = 10;
                        break;
                    case 0:
                        str26 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i3 |= 1;
                        z = false;
                        obj = null;
                        i2 = 10;
                        break;
                    case 1:
                        str25 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        obj = null;
                        z = false;
                        break;
                    case 2:
                        str24 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        obj = null;
                        z = false;
                        break;
                    case 3:
                        str22 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        obj = null;
                        z = false;
                        break;
                    case 4:
                        str23 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        obj = null;
                        z = false;
                        break;
                    case 5:
                        str21 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        obj = null;
                        z = false;
                        break;
                    case 6:
                        str20 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        obj = null;
                        z = false;
                        break;
                    case 7:
                        num5 = (Integer) zk5VarB.l(emvVar, 7, sug.a);
                        i3 |= 128;
                        obj = null;
                        z = false;
                        break;
                    case 8:
                        num = (Integer) zk5VarB.l(emvVar, 8, sug.a);
                        i3 |= 256;
                        obj = null;
                        z = false;
                        break;
                    case 9:
                        bool3 = (Boolean) zk5VarB.l(emvVar, 9, ig3.a);
                        i3 |= 512;
                        obj = null;
                        z = false;
                        break;
                    case 10:
                        str19 = (String) zk5VarB.l(emvVar, i2, gdx.a);
                        i3 |= 1024;
                        obj = null;
                        z = false;
                        break;
                    case 11:
                        l3 = (Long) zk5VarB.l(emvVar, 11, ojj.a);
                        i3 |= 2048;
                        obj = null;
                        z = false;
                        break;
                    case 12:
                        str18 = (String) zk5VarB.l(emvVar, 12, gdx.a);
                        i3 |= 4096;
                        obj = null;
                        break;
                    default:
                        lr6.g(iY);
                        return obj;
                }
            }
            str = str18;
            i = i3;
            l = l3;
            str2 = str19;
            bool = bool3;
            num2 = num5;
            str3 = str20;
            str4 = str21;
            str5 = str22;
            str6 = str23;
            str7 = str24;
            str8 = str25;
            str9 = str26;
        }
        Integer num6 = num;
        zk5VarB.a(emvVar);
        return new yxp(i, str9, str8, str7, str5, str6, str4, str3, num2, num6, bool, str2, l, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        yxp yxpVar = (yxp) obj;
        yxpVar.getClass();
        String str = yxpVar.m;
        Long l = yxpVar.l;
        String str2 = yxpVar.k;
        Boolean bool = yxpVar.j;
        Integer num = yxpVar.i;
        Integer num2 = yxpVar.h;
        String str3 = yxpVar.g;
        String str4 = yxpVar.f;
        String str5 = yxpVar.e;
        String str6 = yxpVar.d;
        String str7 = yxpVar.c;
        String str8 = yxpVar.b;
        String str9 = yxpVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str9 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str9);
        }
        if (bl5VarB.e(emvVar) || str8 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str8);
        }
        if (bl5VarB.e(emvVar) || str7 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str7);
        }
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str6);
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
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 7, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 8, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 9, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 10, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 11, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str != 0) {
            bl5VarB.q(emvVar, 12, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
