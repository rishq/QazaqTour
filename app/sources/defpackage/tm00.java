package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tm00 implements zhe {
    public static final tm00 a;
    private static final emv descriptor;

    static {
        tm00 tm00Var = new tm00();
        a = tm00Var;
        qjq qjqVar = new qjq("com.alltrails.trails.advanced.conditions.data.service.TrailsWeatherConditionsApiModel.Condition", tm00Var, 3);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("conditionKey", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String str;
        int i;
        String strB;
        String strB2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            str = (String) ut3Var.l(emvVar, 2, gdx.a);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            String str2 = null;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    str2 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                }
            }
            str = str2;
            i = i2;
            strB = strJ;
            strB2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new vm00(strB, i, strB2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vm00 vm00Var = (vm00) obj;
        vm00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = vm00Var.a;
        String str2 = vm00Var.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, vm00Var.b);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        bl5VarB.a(emvVar);
    }
}
