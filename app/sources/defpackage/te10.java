package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class te10 implements zhe {
    public static final te10 a;
    private static final emv descriptor;

    static {
        te10 te10Var = new te10();
        a = te10Var;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.request.UpdateMapRouteRequestApiModel.LineSegment", te10Var, 3);
        qjqVar.k("polyline", false);
        qjqVar.k("sequence_num", false);
        qjqVar.k("freeDraw", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{we10.a, ojj.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ye10 ye10Var;
        long jO;
        boolean zV;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            ye10Var = (ye10) ut3Var.A(emvVar, 0, we10.a, null);
            jO = ut3Var.o();
            zV = ut3Var.v();
            i = 7;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            long jR = 0;
            ye10 ye10Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    ye10Var2 = (ye10) zk5VarB.A(emvVar, 0, we10.a, ye10Var2);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                }
            }
            ye10Var = ye10Var2;
            jO = jR;
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ve10(i, ye10Var, jO, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ve10 ve10Var = (ve10) obj;
        ve10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, we10.a, ve10Var.a);
        bl5VarB.g(emvVar, 1, ve10Var.b);
        bl5VarB.j(emvVar, 2, ve10Var.c);
        bl5VarB.a(emvVar);
    }
}
