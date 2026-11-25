package defpackage;

import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dn00 implements zhe {
    public static final dn00 a;
    private static final emv descriptor;

    static {
        dn00 dn00Var = new dn00();
        a = dn00Var;
        qjq qjqVar = new qjq("com.qazaqtour.trails.advanced.conditions.data.service.TrailsWeatherOverviewApiModel.Alert", dn00Var, 3);
        qjqVar.k("alertType", true);
        qjqVar.k("iconCode", true);
        qjqVar.k(ContentType.Text.TYPE, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) gn00.d[0].getValue()), cn3.V(sug.a), gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        en00 en00Var;
        String strB;
        Integer num;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = gn00.d;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            en00Var = (en00) ut3Var.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
            num = (Integer) ut3Var.l(emvVar, 1, sug.a);
            strB = ut3Var.B();
            i = 7;
        } else {
            en00 en00Var2 = null;
            String strJ = null;
            Integer num2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    en00Var2 = (en00) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 |= 1;
                } else if (iY == 1) {
                    num2 = (Integer) zk5VarB.l(emvVar, 1, sug.a);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            en00Var = en00Var2;
            strB = strJ;
            num = num2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gn00(i, en00Var, num, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gn00 gn00Var = (gn00) obj;
        gn00Var.getClass();
        Integer num = gn00Var.b;
        en00 en00Var = gn00Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = gn00.d;
        if (bl5VarB.e(emvVar) || en00Var != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), en00Var);
        }
        if (bl5VarB.e(emvVar) || num != null) {
            bl5VarB.q(emvVar, 1, sug.a, num);
        }
        bl5VarB.p(emvVar, 2, gn00Var.c);
        bl5VarB.a(emvVar);
    }
}
