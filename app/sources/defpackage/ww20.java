package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ww20 implements zhe {
    public static final ww20 a;
    private static final emv descriptor;

    static {
        ww20 ww20Var = new ww20();
        a = ww20Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.wear.schema.WearSchemaSimpleTrail", ww20Var, 5);
        qjqVar.k("trailRemoteId", false);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("distance", false);
        qjqVar.k("elevationGain", false);
        qjqVar.k("profilePhotoUrl", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            String strB5 = ut3Var.B();
            strB = ut3Var.B();
            str = strB2;
            str2 = strB3;
            str3 = strB4;
            str4 = strB5;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            String strJ5 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ3 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    strJ4 = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                } else if (iY == 3) {
                    strJ5 = zk5VarB.j(emvVar, 3);
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 4);
                    i2 |= 16;
                }
            }
            strB = strJ;
            str = strJ2;
            str2 = strJ3;
            str3 = strJ4;
            str4 = strJ5;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new yw20(i, str, str2, str3, str4, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        yw20 yw20Var = (yw20) obj;
        yw20Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, yw20Var.a);
        bl5VarB.p(emvVar, 1, yw20Var.b);
        bl5VarB.p(emvVar, 2, yw20Var.c);
        bl5VarB.p(emvVar, 3, yw20Var.d);
        bl5VarB.p(emvVar, 4, yw20Var.e);
        bl5VarB.a(emvVar);
    }
}
