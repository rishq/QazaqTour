package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a330 implements zhe {
    public static final a330 a;
    private static final emv descriptor;

    static {
        a330 a330Var = new a330();
        a = a330Var;
        qjq qjqVar = new qjq("com.alltrails.overlays.data.model.WidgetsApiModel.SunAndMoon", a330Var, 5);
        qjqVar.k("sunrise", false);
        qjqVar.k("sunset", false);
        qjqVar.k("totalDaylightDescription", false);
        qjqVar.k("moonPhase", false);
        qjqVar.k("moonPhaseDescription", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = c330.f;
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar, xvhVarArr[3].getValue(), gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        w230 w230Var;
        String strB;
        int i;
        String str;
        String str2;
        String str3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = c330.f;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB2 = ut3Var.B();
            String strB3 = ut3Var.B();
            String strB4 = ut3Var.B();
            w230Var = (w230) ut3Var.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), null);
            strB = ut3Var.B();
            i = 31;
            str = strB2;
            str2 = strB3;
            str3 = strB4;
        } else {
            boolean z = true;
            w230 w230Var2 = null;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            String strJ4 = null;
            int i2 = 0;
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
                    w230Var2 = (w230) zk5VarB.A(emvVar, 3, (egh) xvhVarArr[3].getValue(), w230Var2);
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
            w230Var = w230Var2;
            strB = strJ;
            i = i2;
            str = strJ2;
            str2 = strJ3;
            str3 = strJ4;
        }
        zk5VarB.a(emvVar);
        return new c330(i, str, str2, str3, w230Var, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        c330 c330Var = (c330) obj;
        c330Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = c330.f;
        bl5VarB.p(emvVar, 0, c330Var.a);
        bl5VarB.p(emvVar, 1, c330Var.b);
        bl5VarB.p(emvVar, 2, c330Var.c);
        bl5VarB.k(emvVar, 3, (egh) xvhVarArr[3].getValue(), c330Var.d);
        bl5VarB.p(emvVar, 4, c330Var.e);
        bl5VarB.a(emvVar);
    }
}
