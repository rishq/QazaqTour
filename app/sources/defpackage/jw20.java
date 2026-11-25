package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jw20 implements zhe {
    public static final jw20 a;
    private static final emv descriptor;

    static {
        jw20 jw20Var = new jw20();
        a = jw20Var;
        qjq qjqVar = new qjq("com.alltrails.infra.wear.schema.WearSchemaMapIdentity", jw20Var, 5);
        qjqVar.k("canonicalId", false);
        qjqVar.k("localId", false);
        qjqVar.k("clientUniqueId", true);
        qjqVar.k("mapSlug", true);
        qjqVar.k("trailRemoteId", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ojjVar, ojjVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        String str;
        int i;
        String str2;
        long j;
        long j2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            long jO2 = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 3, gdxVar);
            l = (Long) ut3Var.l(emvVar, 4, ojj.a);
            str = str4;
            i = 31;
            str2 = str3;
            j = jO;
            j2 = jO2;
        } else {
            boolean z = true;
            long jR = 0;
            long jR2 = 0;
            Long l2 = null;
            String str5 = null;
            int i2 = 0;
            String str6 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR2 = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    str6 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    str5 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    l2 = (Long) zk5VarB.l(emvVar, 4, ojj.a);
                    i2 |= 16;
                }
            }
            l = l2;
            str = str5;
            i = i2;
            str2 = str6;
            j = jR;
            j2 = jR2;
        }
        zk5VarB.a(emvVar);
        return new lw20(i, j, j2, l, str2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lw20 lw20Var = (lw20) obj;
        lw20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = lw20Var.a;
        Long l = lw20Var.e;
        String str = lw20Var.d;
        String str2 = lw20Var.c;
        bl5VarB.g(emvVar, 0, j);
        bl5VarB.g(emvVar, 1, lw20Var.b);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || str != null) {
            bl5VarB.q(emvVar, 3, gdx.a, str);
        }
        if (bl5VarB.e(emvVar) || l != null) {
            bl5VarB.q(emvVar, 4, ojj.a, l);
        }
        bl5VarB.a(emvVar);
    }
}
