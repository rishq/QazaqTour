package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uya implements zhe {
    public static final uya a;
    private static final emv descriptor;

    static {
        uya uyaVar = new uya();
        a = uyaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.hike.together.data.model.EventUserApiModel", uyaVar, 5);
        qjqVar.k("id", false);
        qjqVar.k("firstName", true);
        qjqVar.k("lastName", true);
        qjqVar.k("slug", true);
        qjqVar.k("uuid", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        long j;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 3, gdxVar);
            str = (String) ut3Var.l(emvVar, 4, gdxVar);
            str2 = str7;
            i = 31;
            str3 = str6;
            str4 = str5;
            j = jO;
        } else {
            boolean z = true;
            long jR = 0;
            String str8 = null;
            String str9 = null;
            int i2 = 0;
            String str10 = null;
            String str11 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    str11 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str10 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    str8 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                    i2 |= 16;
                }
            }
            str = str8;
            str2 = str9;
            i = i2;
            str3 = str10;
            str4 = str11;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new wya(i, j, str4, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        wya wyaVar = (wya) obj;
        wyaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = wyaVar.a;
        String str = wyaVar.e;
        String str2 = wyaVar.d;
        String str3 = wyaVar.c;
        String str4 = wyaVar.b;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || str4 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str4);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 4, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
