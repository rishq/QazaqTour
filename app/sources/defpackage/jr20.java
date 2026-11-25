package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jr20 implements zhe {
    public static final jr20 a;
    private static final emv descriptor;

    static {
        jr20 jr20Var = new jr20();
        a = jr20Var;
        qjq qjqVar = new qjq("com.qazaqtour.byot.domain.draft.WaypointDraft", jr20Var, 16);
        qjqVar.k("localId", false);
        qjqVar.k("canonicalId", false);
        qjqVar.k("mapLocalId", false);
        qjqVar.k("name", false);
        qjqVar.k("nameLocale", false);
        qjqVar.k("nameOriginal", false);
        qjqVar.k("description", false);
        qjqVar.k("descriptionLocale", false);
        qjqVar.k("descriptionOriginal", false);
        qjqVar.k("order", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k("altitudeHAE", false);
        qjqVar.k("waypointCategory", false);
        qjqVar.k("isPublic", false);
        qjqVar.k("isGlobal", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = lr20.q;
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        egh eghVarV2 = cn3.V(gdxVar);
        egh eghVarV3 = cn3.V(gdxVar);
        egh eghVarV4 = cn3.V(gdxVar);
        egh eghVarV5 = cn3.V(gdxVar);
        ql9 ql9Var = ql9.a;
        egh eghVarV6 = cn3.V(ql9Var);
        egh eghVarV7 = cn3.V((egh) xvhVarArr[13].getValue());
        ig3 ig3Var = ig3.a;
        egh eghVarV8 = cn3.V(ig3Var);
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, ojjVar, ojjVar, gdxVar, eghVarV, eghVarV2, eghVarV3, eghVarV4, eghVarV5, sug.a, ql9Var, ql9Var, eghVarV6, eghVarV7, eghVarV8, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        g50 g50Var;
        Boolean bool;
        int i;
        boolean zV;
        String str;
        Double d;
        String str2;
        String str3;
        String str4;
        int i2;
        String str5;
        long j;
        long j2;
        long j3;
        String str6;
        double d2;
        double d3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = lr20.q;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            long jO3 = ut3Var.o();
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str7 = (String) ut3Var.l(emvVar, 4, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str9 = (String) ut3Var.l(emvVar, 6, gdxVar);
            String str10 = (String) ut3Var.l(emvVar, 7, gdxVar);
            String str11 = (String) ut3Var.l(emvVar, 8, gdxVar);
            int iK = ut3Var.k();
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            Double d4 = (Double) ut3Var.l(emvVar, 12, ql9.a);
            g50Var = (g50) ut3Var.l(emvVar, 13, (egh) xvhVarArr[13].getValue());
            bool = (Boolean) ut3Var.l(emvVar, 14, ig3.a);
            zV = ut3Var.v();
            str = str11;
            d = d4;
            str2 = str10;
            str3 = str9;
            str4 = str8;
            i2 = iK;
            str5 = str7;
            i = 65535;
            j = jO;
            j2 = jO2;
            j3 = jO3;
            str6 = strB;
            d2 = dS;
            d3 = dS2;
        } else {
            boolean z = true;
            long jR = 0;
            long jR2 = 0;
            long jR3 = 0;
            double dG = 0.0d;
            double dG2 = 0.0d;
            g50 g50Var2 = null;
            Boolean bool2 = null;
            int i3 = 0;
            boolean zE = false;
            String str12 = null;
            Double d5 = null;
            String str13 = null;
            String str14 = null;
            String str15 = null;
            int iN = 0;
            String str16 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i3 |= 1;
                        break;
                    case 1:
                        jR2 = zk5VarB.r(emvVar, 1);
                        i3 |= 2;
                        break;
                    case 2:
                        jR3 = zk5VarB.r(emvVar, 2);
                        i3 |= 4;
                        break;
                    case 3:
                        strJ = zk5VarB.j(emvVar, 3);
                        i3 |= 8;
                        break;
                    case 4:
                        str16 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i3 |= 16;
                        break;
                    case 5:
                        str15 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i3 |= 32;
                        break;
                    case 6:
                        str14 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i3 |= 64;
                        break;
                    case 7:
                        str13 = (String) zk5VarB.l(emvVar, 7, gdx.a);
                        i3 |= 128;
                        break;
                    case 8:
                        str12 = (String) zk5VarB.l(emvVar, 8, gdx.a);
                        i3 |= 256;
                        break;
                    case 9:
                        iN = zk5VarB.n(emvVar, 9);
                        i3 |= 512;
                        break;
                    case 10:
                        dG = zk5VarB.G(emvVar, 10);
                        i3 |= 1024;
                        break;
                    case 11:
                        dG2 = zk5VarB.G(emvVar, 11);
                        i3 |= 2048;
                        break;
                    case 12:
                        d5 = (Double) zk5VarB.l(emvVar, 12, ql9.a);
                        i3 |= 4096;
                        break;
                    case 13:
                        i3 |= 8192;
                        g50Var2 = (g50) zk5VarB.l(emvVar, 13, (egh) xvhVarArr[13].getValue());
                        break;
                    case 14:
                        bool2 = (Boolean) zk5VarB.l(emvVar, 14, ig3.a);
                        i3 |= 16384;
                        break;
                    case 15:
                        zE = zk5VarB.E(emvVar, 15);
                        i3 |= 32768;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            g50Var = g50Var2;
            bool = bool2;
            i = i3;
            zV = zE;
            str = str12;
            d = d5;
            str2 = str13;
            str3 = str14;
            str4 = str15;
            i2 = iN;
            str5 = str16;
            j = jR;
            j2 = jR2;
            j3 = jR3;
            str6 = strJ;
            d2 = dG;
            d3 = dG2;
        }
        zk5VarB.a(emvVar);
        return new lr20(i, j, j2, j3, str6, str5, str4, str3, str2, str, i2, d2, d3, d, g50Var, bool, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lr20 lr20Var = (lr20) obj;
        lr20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = lr20.q;
        bl5VarB.g(emvVar, 0, lr20Var.a);
        bl5VarB.g(emvVar, 1, lr20Var.b);
        bl5VarB.g(emvVar, 2, lr20Var.c);
        bl5VarB.p(emvVar, 3, lr20Var.d);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 4, gdxVar, lr20Var.e);
        bl5VarB.q(emvVar, 5, gdxVar, lr20Var.f);
        bl5VarB.q(emvVar, 6, gdxVar, lr20Var.g);
        bl5VarB.q(emvVar, 7, gdxVar, lr20Var.h);
        bl5VarB.q(emvVar, 8, gdxVar, lr20Var.i);
        bl5VarB.B(9, lr20Var.j, emvVar);
        bl5VarB.l(emvVar, 10, lr20Var.k);
        bl5VarB.l(emvVar, 11, lr20Var.l);
        bl5VarB.q(emvVar, 12, ql9.a, lr20Var.m);
        bl5VarB.q(emvVar, 13, (egh) xvhVarArr[13].getValue(), lr20Var.n);
        bl5VarB.q(emvVar, 14, ig3.a, lr20Var.o);
        bl5VarB.j(emvVar, 15, lr20Var.p);
        bl5VarB.a(emvVar);
    }
}
