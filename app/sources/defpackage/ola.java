package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ola implements zhe {
    public static final ola a;
    private static final emv descriptor;

    static {
        ola olaVar = new ola();
        a = olaVar;
        qjq qjqVar = new qjq("com.qazaqtour.feature.yearinreview.data.service.EndpointReelsActiveSlides.Response.Theme", olaVar, 7);
        qjqVar.k("backgroundColor", true);
        qjqVar.k("backgroundImage", true);
        qjqVar.k("cardColor", true);
        qjqVar.k("cardImage", true);
        qjqVar.k("textColor", false);
        qjqVar.k("textColorSecondary", true);
        qjqVar.k("accentColor", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        aka akaVar = aka.a;
        return new egh[]{eghVarV, cn3.V(akaVar), cn3.V(gdxVar), cn3.V(akaVar), gdxVar, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        cka ckaVar;
        String str3;
        cka ckaVar2;
        String str4;
        String str5;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str6 = (String) ut3Var.l(emvVar, 0, gdxVar);
            aka akaVar = aka.a;
            cka ckaVar3 = (cka) ut3Var.l(emvVar, 1, akaVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            cka ckaVar4 = (cka) ut3Var.l(emvVar, 3, akaVar);
            String strB = ut3Var.B();
            String str8 = (String) ut3Var.l(emvVar, 5, gdxVar);
            str = (String) ut3Var.l(emvVar, 6, gdxVar);
            i = 127;
            str2 = str8;
            ckaVar = ckaVar4;
            str3 = str7;
            ckaVar2 = ckaVar3;
            str4 = str6;
            str5 = strB;
        } else {
            Object obj = null;
            String str9 = null;
            String str10 = null;
            cka ckaVar5 = null;
            String str11 = null;
            cka ckaVar6 = null;
            String str12 = null;
            String strJ = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        continue;
                    case 0:
                        str12 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                        i2 |= 1;
                        break;
                    case 1:
                        ckaVar6 = (cka) zk5VarB.l(emvVar, 1, aka.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str11 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        ckaVar5 = (cka) zk5VarB.l(emvVar, 3, aka.a);
                        i2 |= 8;
                        break;
                    case 4:
                        strJ = zk5VarB.j(emvVar, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        str10 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        continue;
                    case 6:
                        str9 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        continue;
                    default:
                        lr6.g(iY);
                        return obj;
                }
                obj = null;
            }
            str = str9;
            i = i2;
            str2 = str10;
            ckaVar = ckaVar5;
            str3 = str11;
            ckaVar2 = ckaVar6;
            str4 = str12;
            str5 = strJ;
        }
        zk5VarB.a(emvVar);
        return new qla(i, str4, ckaVar2, str3, ckaVar, str5, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        qla qlaVar = (qla) obj;
        qlaVar.getClass();
        cka ckaVar = qlaVar.d;
        String str = qlaVar.c;
        cka ckaVar2 = qlaVar.b;
        String str2 = qlaVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || ckaVar2 != null) {
            bl5VarB.q(emvVar, 1, aka.a, ckaVar2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || ckaVar != null) {
            bl5VarB.q(emvVar, 3, aka.a, ckaVar);
        }
        String str3 = qlaVar.e;
        String str4 = qlaVar.g;
        String str5 = qlaVar.f;
        bl5VarB.p(emvVar, 4, str3);
        if (bl5VarB.e(emvVar) || str5 != null) {
            bl5VarB.q(emvVar, 5, gdx.a, str5);
        }
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 6, gdx.a, str4);
        }
        bl5VarB.a(emvVar);
    }
}
