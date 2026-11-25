package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sib implements zhe {
    public static final sib a;
    private static final emv descriptor;

    static {
        sib sibVar = new sib();
        a = sibVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.Search", sibVar, 4);
        qjqVar.k("query", false);
        qjqVar.k("activityUid", false);
        qjqVar.k("featureUid", false);
        qjqVar.k("suitabilityUid", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            i = 15;
            str2 = str6;
            str3 = str5;
            str4 = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str9 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str8 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str7 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                }
            }
            str = str7;
            i = i2;
            str2 = str8;
            str3 = str9;
            str4 = strJ;
        }
        zk5VarB.a(emvVar);
        return new uib(i, str4, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        uib uibVar = (uib) obj;
        uibVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, uibVar.b);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 1, gdxVar, uibVar.c);
        bl5VarB.q(emvVar, 2, gdxVar, uibVar.d);
        bl5VarB.q(emvVar, 3, gdxVar, uibVar.e);
        bl5VarB.a(emvVar);
    }
}
