package defpackage;

import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wm00 implements zhe {
    public static final wm00 a;
    private static final emv descriptor;

    static {
        wm00 wm00Var = new wm00();
        a = wm00Var;
        qjq qjqVar = new qjq("com.alltrails.trails.advanced.conditions.data.service.TrailsWeatherConditionsApiModel.TerrainCondition", wm00Var, 5);
        qjqVar.k(LinkHeader.Parameters.Title, false);
        qjqVar.k("description", false);
        qjqVar.k("conditionKey", true);
        qjqVar.k("subtitleSource", true);
        qjqVar.k("relatedReviewCount", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = an00.f;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, cn3.V(gdxVar), cn3.V((egh) xvhVarArr[3].getValue()), cn3.V(sug.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        zm00 zm00Var;
        Integer num;
        int i;
        String str;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = an00.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            String str4 = (String) ut3Var.l(emvVar, 2, gdx.a);
            zm00Var = (zm00) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            num = (Integer) ut3Var.l(emvVar, 4, sug.a);
            i = 31;
            str = str4;
            str2 = strB;
            str3 = strB2;
        } else {
            boolean z = true;
            zm00 zm00Var2 = null;
            Integer num2 = null;
            int i2 = 0;
            String str5 = null;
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
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i2 |= 4;
                } else if (iY == 3) {
                    zm00Var2 = (zm00) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                    i2 |= 8;
                } else {
                    if (iY != 4) {
                        lr6.g(iY);
                        return null;
                    }
                    num2 = (Integer) zk5VarB.l(emvVar, 4, sug.a);
                    i2 |= 16;
                }
            }
            zm00Var = zm00Var2;
            num = num2;
            i = i2;
            str = str5;
            str2 = strJ;
            str3 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new an00(i, str2, str3, str, zm00Var, num);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        an00 an00Var = (an00) obj;
        an00Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = an00.f;
        String str = an00Var.a;
        Integer num = an00Var.e;
        zm00 zm00Var = an00Var.d;
        String str2 = an00Var.c;
        bl5VarB.p(emvVar, 0, str);
        bl5VarB.p(emvVar, 1, an00Var.b);
        if (bl5VarB.e(emvVar) || str2 != null) {
            bl5VarB.q(emvVar, 2, gdx.a, str2);
        }
        if (bl5VarB.e(emvVar) || zm00Var != null) {
            bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), zm00Var);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 4, sug.a, num);
        }
        bl5VarB.a(emvVar);
    }
}
