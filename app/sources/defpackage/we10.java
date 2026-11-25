package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class we10 implements zhe {
    public static final we10 a;
    private static final emv descriptor;

    static {
        we10 we10Var = new we10();
        a = we10Var;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.request.UpdateMapRouteRequestApiModel.Polyline", we10Var, 2);
        qjqVar.k("elevationData", false);
        qjqVar.k("pointsData", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        String strB2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB2 = ut3Var.B();
            strB = ut3Var.B();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                }
            }
            strB = strJ;
            strB2 = strJ2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ye10(i, strB2, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ye10 ye10Var = (ye10) obj;
        ye10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, ye10Var.a);
        bl5VarB.p(emvVar, 1, ye10Var.b);
        bl5VarB.a(emvVar);
    }
}
