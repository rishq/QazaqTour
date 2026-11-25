package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mn00 implements zhe {
    public static final mn00 a;
    private static final emv descriptor;

    static {
        mn00 mn00Var = new mn00();
        a = mn00Var;
        qjq qjqVar = new qjq("com.alltrails.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.Overview", mn00Var, 9);
        qjqVar.k("iconCode", false);
        qjqVar.k("summary", false);
        qjqVar.k("backgroundTheme", true);
        qjqVar.k("highTemperature", false);
        qjqVar.k("lowTemperature", false);
        qjqVar.k("sunriseTime", false);
        qjqVar.k("sunsetTime", false);
        qjqVar.k("currentTemperature", true);
        qjqVar.k("chanceOfPrecipitation", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = pn00.j;
        sug sugVar = sug.a;
        gdx gdxVar = gdx.a;
        return new egh[]{sugVar, gdxVar, cn3.V((egh) xvhVarArr[2].getValue()), sugVar, sugVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(sugVar), cn3.V(sugVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        nn00 nn00Var;
        Integer num;
        Integer num2;
        String str;
        String str2;
        int i2;
        int i3;
        String str3;
        int i4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = pn00.j;
        int i5 = 7;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            String strB = ut3Var.B();
            nn00 nn00Var2 = (nn00) ut3Var.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
            int iK2 = ut3Var.k();
            int iK3 = ut3Var.k();
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 6, gdxVar);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 7, sugVar);
            nn00Var = nn00Var2;
            num = (Integer) ut3Var.l(emvVar, 8, sugVar);
            num2 = num3;
            str = str5;
            str2 = str4;
            i = 511;
            i2 = iK2;
            i3 = iK;
            str3 = strB;
            i4 = iK3;
        } else {
            boolean z = true;
            int i6 = 0;
            int iN = 0;
            int iN2 = 0;
            int iN3 = 0;
            nn00 nn00Var3 = null;
            Integer num4 = null;
            Integer num5 = null;
            String str6 = null;
            String str7 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        iN2 = zk5VarB.n(emvVar, 0);
                        i6 |= 1;
                        break;
                    case 1:
                        strJ = zk5VarB.j(emvVar, 1);
                        i6 |= 2;
                        break;
                    case 2:
                        nn00Var3 = (nn00) zk5VarB.l(emvVar, 2, (egh) xvhVarArr[2].getValue());
                        i6 |= 4;
                        break;
                    case 3:
                        iN = zk5VarB.n(emvVar, 3);
                        i6 |= 8;
                        break;
                    case 4:
                        iN3 = zk5VarB.n(emvVar, 4);
                        i6 |= 16;
                        break;
                    case 5:
                        str7 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i6 |= 32;
                        continue;
                    case 6:
                        str6 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i6 |= 64;
                        continue;
                    case 7:
                        num5 = (Integer) zk5VarB.l(emvVar, i5, sug.a);
                        i6 |= 128;
                        continue;
                    case 8:
                        num4 = (Integer) zk5VarB.l(emvVar, 8, sug.a);
                        i6 |= 256;
                        continue;
                    default:
                        lr6.g(iY);
                        return null;
                }
                i5 = 7;
            }
            i = i6;
            nn00Var = nn00Var3;
            num = num4;
            num2 = num5;
            str = str6;
            str2 = str7;
            i2 = iN;
            i3 = iN2;
            str3 = strJ;
            i4 = iN3;
        }
        zk5VarB.a(emvVar);
        return new pn00(i, i3, str3, nn00Var, i2, i4, str2, str, num2, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        pn00 pn00Var = (pn00) obj;
        pn00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = pn00.j;
        int i = pn00Var.a;
        Integer num = pn00Var.i;
        Integer num2 = pn00Var.h;
        nn00 nn00Var = pn00Var.c;
        bl5VarB.B(0, i, emvVar);
        bl5VarB.p(emvVar, 1, pn00Var.b);
        if (bl5VarB.e(emvVar) || nn00Var != null) {
            bl5VarB.q(emvVar, 2, (egh) xvhVarArr[2].getValue(), nn00Var);
        }
        bl5VarB.B(3, pn00Var.d, emvVar);
        bl5VarB.B(4, pn00Var.e, emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 5, gdxVar, pn00Var.f);
        bl5VarB.q(emvVar, 6, gdxVar, pn00Var.g);
        if (bl5VarB.e(emvVar) || num2 != null) {
            bl5VarB.q(emvVar, 7, sug.a, num2);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 8, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
