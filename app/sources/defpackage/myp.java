package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class myp implements zhe {
    public static final myp a;
    private static final emv descriptor;

    static {
        myp mypVar = new myp();
        a = mypVar;
        qjq qjqVar = new qjq("com.alltrails.permits.data.model.PermitImportantDateApiModel", mypVar, 3);
        qjqVar.k("description", true);
        qjqVar.k("startDate", true);
        qjqVar.k("endDate", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            gdx gdxVar = gdx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            str3 = (String) ut3Var.l(emvVar, 0, gdxVar);
            str2 = (String) ut3Var.l(emvVar, 1, gdxVar);
            str = (String) ut3Var.l(emvVar, 2, gdxVar);
            i = 7;
        } else {
            String str4 = null;
            String str5 = null;
            String str6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    str6 = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str5 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            str = str4;
            i = i2;
            str2 = str5;
            str3 = str6;
        }
        zk5VarB.a(emvVar);
        return new oyp(str3, i, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oyp oypVar = (oyp) obj;
        oypVar.getClass();
        String str = oypVar.c;
        String str2 = oypVar.b;
        String str3 = oypVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 0, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
