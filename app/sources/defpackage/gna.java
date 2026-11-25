package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gna implements zhe {
    public static final gna a;
    private static final emv descriptor;

    static {
        gna gnaVar = new gna();
        a = gnaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.network.service.oauth.retrofit.EndpointUpdateMe.Request.ServerAgeRestrictionInfo", gnaVar, 5);
        qjqVar.k("installId", false);
        qjqVar.k("minimumAge", false);
        qjqVar.k("maximumAge", false);
        qjqVar.k("declarationStatus", false);
        qjqVar.k("mostRecentApprovalDate", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        egh eghVarV = cn3.V(gdxVar);
        sug sugVar = sug.a;
        return new egh[]{eghVarV, cn3.V(sugVar), cn3.V(sugVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        String str2;
        int i;
        Integer num;
        Integer num2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            String str4 = (String) ut3Var.l(emvVar, 0, gdxVar);
            sug sugVar = sug.a;
            Integer num3 = (Integer) ut3Var.l(emvVar, 1, sugVar);
            Integer num4 = (Integer) ut3Var.l(emvVar, 2, sugVar);
            String str5 = (String) ut3Var.l(emvVar, 3, gdxVar);
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            str2 = str5;
            i = 31;
            num = num4;
            num2 = num3;
            str3 = str4;
        } else {
            boolean z = true;
            int i2 = 0;
            String str6 = null;
            String str7 = null;
            Integer num5 = null;
            Integer num6 = null;
            String str8 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str8 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    num6 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    num5 = (Integer) zk5VarB.l(emvVar, 2, sug.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    str7 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    str6 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i2 |= 16;
                }
            }
            str = str6;
            str2 = str7;
            i = i2;
            num = num5;
            num2 = num6;
            str3 = str8;
        }
        zk5VarB.a(emvVar);
        return new ina(i, str3, num2, num, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ina inaVar = (ina) obj;
        inaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        gdx gdxVar = gdx.a;
        bl5VarB.q(emvVar, 0, gdxVar, inaVar.a);
        sug sugVar = sug.a;
        bl5VarB.q(emvVar, 1, sugVar, inaVar.b);
        bl5VarB.q(emvVar, 2, sugVar, inaVar.c);
        bl5VarB.q(emvVar, 3, gdxVar, inaVar.d);
        bl5VarB.q(emvVar, 4, gdxVar, inaVar.e);
        bl5VarB.a(emvVar);
    }
}
