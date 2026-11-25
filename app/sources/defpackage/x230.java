package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x230 implements zhe {
    public static final x230 a;
    private static final emv descriptor;

    static {
        x230 x230Var = new x230();
        a = x230Var;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.WidgetsApiModel.Precipitation", x230Var, 3);
        qjqVar.k("day", false);
        qjqVar.k("value", false);
        qjqVar.k("valueHtml", false);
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
        return new z230(strB, i, strB2, str);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        z230 z230Var = (z230) obj;
        z230Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, z230Var.a);
        bl5VarB.p(emvVar, 1, z230Var.b);
        bl5VarB.q(emvVar, 2, gdx.a, z230Var.c);
        bl5VarB.a(emvVar);
    }
}
