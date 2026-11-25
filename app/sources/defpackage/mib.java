package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mib implements zhe {
    public static final mib a;
    private static final emv descriptor;

    static {
        mib mibVar = new mib();
        a = mibVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.ExploreNavigation.List", mibVar, 4);
        qjqVar.k("activityUid", false);
        qjqVar.k("featureUid", false);
        qjqVar.k("suitabilityUid", false);
        qjqVar.k("algoliaObjectId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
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
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str5 = (String) ut3Var.l(emvVar, 0, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 2, gdxVar);
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            i = 15;
            str2 = str7;
            str3 = str6;
            str4 = str5;
        } else {
            String str8 = null;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str11 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str10 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str9 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str8 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                }
            }
            str = str8;
            i = i2;
            str2 = str9;
            str3 = str10;
            str4 = str11;
        }
        zk5VarB.a(emvVar);
        return new oib(i, str4, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oib oibVar = (oib) obj;
        oibVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 0, gdxVar, oibVar.b);
        bl5VarB.q(emvVar, 1, gdxVar, oibVar.c);
        bl5VarB.q(emvVar, 2, gdxVar, oibVar.d);
        bl5VarB.q(emvVar, 3, gdxVar, oibVar.e);
        bl5VarB.a(emvVar);
    }
}
