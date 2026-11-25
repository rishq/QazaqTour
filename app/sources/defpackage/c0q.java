package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c0q implements zhe {
    public static final c0q a;
    private static final emv descriptor;

    static {
        c0q c0qVar = new c0q();
        a = c0qVar;
        qjq qjqVar = new qjq("com.alltrails.permits.data.model.PermitPeriodApiModel", c0qVar, 4);
        qjqVar.k("id", true);
        qjqVar.k("name", true);
        qjqVar.k("availabilityType", true);
        qjqVar.k("applicationUrl", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(ojj.a);
        gdx gdxVar = gdx.a;
        return new egh[]{eghVarV, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        String str;
        String str2;
        String str3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            Long l2 = (Long) ut3Var.l(emvVar, 0, ojj.a);
            gdx gdxVar = gdx.a;
            String str4 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str5 = (String) ut3Var.l(emvVar, 2, gdxVar);
            l = l2;
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            str2 = str5;
            str3 = str4;
            i = 15;
        } else {
            Long l3 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    l3 = (Long) zk5VarB.l(emvVar, 0, ojj.a);
                    i2 |= 1;
                } else if (iY == 1) {
                    str8 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                    i2 |= 2;
                } else if (iY == 2) {
                    str7 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str6 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                }
            }
            l = l3;
            str = str6;
            str2 = str7;
            str3 = str8;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new e0q(i, l, str3, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        e0q e0qVar = (e0q) obj;
        e0qVar.getClass();
        String str = e0qVar.d;
        String str2 = e0qVar.c;
        String str3 = e0qVar.b;
        Long l = e0qVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 0, ojj.a, l);
        }
        if (bl5VarB.e(emvVar) || str3 != null) {
            bl5VarB.q(emvVar, 1, gdx.a, str3);
        }
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        bl5VarB.a(emvVar);
    }
}
