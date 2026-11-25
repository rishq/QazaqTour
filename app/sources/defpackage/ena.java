package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ena implements zhe {
    public static final ena a;
    private static final emv descriptor;

    static {
        ena enaVar = new ena();
        a = enaVar;
        qjq qjqVar = new qjq("com.alltrails.infra.network.service.oauth.retrofit.EndpointUpdateMe.Request", enaVar, 14);
        qjqVar.k("first_name", true);
        qjqVar.k("last_name", true);
        qjqVar.k("email", true);
        qjqVar.k("zip", true);
        qjqVar.k("activities", true);
        qjqVar.k("private", true);
        qjqVar.k("latitude", true);
        qjqVar.k("longitude", true);
        qjqVar.k("metric", true);
        qjqVar.k("email_none", true);
        qjqVar.k("algolia_location_object_id", true);
        qjqVar.k("display_speed", true);
        qjqVar.k("locale", true);
        qjqVar.k("ageRestrictionInfo", true);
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
        ig3 ig3Var = ig3.a;
        egh eghVarV6 = cn3.V(ig3Var);
        ql9 ql9Var = ql9.a;
        return new egh[]{eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, eghVarV6, cn3.V(ql9Var), cn3.V(ql9Var), cn3.V(ig3Var), cn3.V(ig3Var), cn3.V(sug.a), cn3.V(ig3Var), cn3.V(gdxVar), cn3.V(gna.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        String str;
        ina inaVar;
        String str2;
        Integer num;
        Boolean bool;
        Double d;
        Boolean bool2;
        Boolean bool3;
        Double d2;
        Boolean bool4;
        String str3;
        String str4;
        String str5;
        String str6;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i2 = 9;
        boolean z = true;
        boolean z2 = false;
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str7 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 4, gdxVar);
            ig3 ig3Var = ig3.a;
            Boolean bool5 = (Boolean) ut3Var.l(emvVar, 5, ig3Var);
            ql9 ql9Var = ql9.a;
            Double d3 = (Double) ut3Var.l(emvVar, 6, ql9Var);
            Double d4 = (Double) ut3Var.l(emvVar, 7, ql9Var);
            Boolean bool6 = (Boolean) ut3Var.l(emvVar, 8, ig3Var);
            Boolean bool7 = (Boolean) ut3Var.l(emvVar, 9, ig3Var);
            Integer num2 = (Integer) ut3Var.l(emvVar, 10, sug.a);
            Boolean bool8 = (Boolean) ut3Var.l(emvVar, 11, ig3Var);
            str = (String) ut3Var.l(emvVar, 12, gdxVar);
            inaVar = (ina) ut3Var.l(emvVar, 13, gna.a);
            num = num2;
            i = 16383;
            bool = bool8;
            d = d4;
            bool2 = bool7;
            bool3 = bool6;
            d2 = d3;
            bool4 = bool5;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            str6 = str8;
            str2 = str7;
        } else {
            int i3 = 0;
            boolean z3 = true;
            String str12 = null;
            ina inaVar2 = null;
            String str13 = null;
            Integer num3 = null;
            Boolean bool9 = null;
            Double d5 = null;
            Boolean bool10 = null;
            Boolean bool11 = null;
            Double d6 = null;
            Boolean bool12 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            String str17 = null;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = z;
                        z3 = z2;
                        i2 = 9;
                        break;
                    case 0:
                        i3 |= 1;
                        str13 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        z2 = false;
                        z = z;
                        i2 = 9;
                        break;
                    case 1:
                        str17 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i3 |= 2;
                        z = true;
                        z2 = false;
                        i2 = 9;
                        break;
                    case 2:
                        str16 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i3 |= 4;
                        z2 = false;
                        z = true;
                        break;
                    case 3:
                        str14 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i3 |= 8;
                        z2 = false;
                        z = true;
                        break;
                    case 4:
                        str15 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        z2 = false;
                        z = true;
                        break;
                    case 5:
                        bool12 = (Boolean) zk5VarB.l(emvVar, 5, ig3.a);
                        i3 |= 32;
                        z2 = false;
                        z = true;
                        break;
                    case 6:
                        d6 = (Double) zk5VarB.l(emvVar, 6, ql9.a);
                        i3 |= 64;
                        z2 = false;
                        z = true;
                        break;
                    case 7:
                        d5 = (Double) zk5VarB.l(emvVar, 7, ql9.a);
                        i3 |= 128;
                        z2 = false;
                        z = true;
                        break;
                    case 8:
                        bool11 = (Boolean) zk5VarB.l(emvVar, 8, ig3.a);
                        i3 |= 256;
                        z2 = false;
                        z = true;
                        break;
                    case 9:
                        bool10 = (Boolean) zk5VarB.l(emvVar, i2, ig3.a);
                        i3 |= 512;
                        z2 = false;
                        z = true;
                        break;
                    case 10:
                        num3 = (Integer) zk5VarB.l(emvVar, 10, sug.a);
                        i3 |= 1024;
                        z2 = false;
                        z = true;
                        break;
                    case 11:
                        bool9 = (Boolean) zk5VarB.l(emvVar, 11, ig3.a);
                        i3 |= 2048;
                        z2 = false;
                        z = true;
                        break;
                    case 12:
                        str12 = (String) zk5VarB.l(emvVar, 12, gdx.a);
                        i3 |= 4096;
                        z2 = false;
                        break;
                    case 13:
                        inaVar2 = (ina) zk5VarB.l(emvVar, 13, gna.a);
                        i3 |= 8192;
                        z2 = false;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            i = i3;
            str = str12;
            inaVar = inaVar2;
            str2 = str13;
            num = num3;
            bool = bool9;
            d = d5;
            bool2 = bool10;
            bool3 = bool11;
            d2 = d6;
            bool4 = bool12;
            str3 = str14;
            str4 = str15;
            str5 = str16;
            str6 = str17;
        }
        zk5VarB.a(emvVar);
        return new jna(i, str2, str6, str5, str3, str4, bool4, d2, d, bool3, bool2, num, bool, str, inaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jna jnaVar = (jna) obj;
        jnaVar.getClass();
        ina inaVar = jnaVar.n;
        String str = jnaVar.m;
        Boolean bool = jnaVar.l;
        Integer num = jnaVar.k;
        Boolean bool2 = jnaVar.j;
        Boolean bool3 = jnaVar.i;
        Double d = jnaVar.h;
        Double d2 = jnaVar.g;
        Boolean bool4 = jnaVar.f;
        String str2 = jnaVar.e;
        String str3 = jnaVar.d;
        String str4 = jnaVar.c;
        String str5 = jnaVar.b;
        String str6 = jnaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str6 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str6);
        }
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || bool4 != null) {
            bl5VarB.q(emvVar, 5, ig3.a, bool4);
        }
        if (bl5VarB.e(emvVar) || d2 != null) {
            bl5VarB.q(emvVar, 6, ql9.a, d2);
        }
        if (bl5VarB.e(emvVar) || d != null) {
            bl5VarB.q(emvVar, 7, ql9.a, d);
        }
        if (bl5VarB.e(emvVar) || bool3 != null) {
            bl5VarB.q(emvVar, 8, ig3.a, bool3);
        }
        if (bl5VarB.e(emvVar) || bool2 != null) {
            bl5VarB.q(emvVar, 9, ig3.a, bool2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 10, sug.a, num);
        }
        if (bl5VarB.e(emvVar) || bool != null) {
            bl5VarB.q(emvVar, 11, ig3.a, bool);
        }
        if (bl5VarB.e(emvVar) || str != 0) {
            bl5VarB.q(emvVar, 12, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || inaVar != 0) {
            bl5VarB.q(emvVar, 13, gna.a, inaVar);
        }
        bl5VarB.a(emvVar);
    }
}
