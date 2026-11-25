package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oe10 implements zhe {
    public static final oe10 a;
    private static final emv descriptor;

    static {
        oe10 oe10Var = new oe10();
        a = oe10Var;
        qjq qjqVar = new qjq("com.alltrails.byot.data.model.request.UpdateMapRouteRequestApiModel", oe10Var, 2);
        qjqVar.k(xwt.TYPE, false);
        qjqVar.k("combine_segments", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ze10.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bf10 bf10Var;
        boolean zV;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            bf10Var = (bf10) ut3Var.A(emvVar, 0, ze10.a, null);
            zV = ut3Var.v();
            i = 3;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            bf10 bf10Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bf10Var2 = (bf10) zk5VarB.A(emvVar, 0, ze10.a, bf10Var2);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                }
            }
            bf10Var = bf10Var2;
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new cf10(i, bf10Var, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cf10 cf10Var = (cf10) obj;
        cf10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, ze10.a, cf10Var.a);
        bl5VarB.j(emvVar, 1, cf10Var.b);
        bl5VarB.a(emvVar);
    }
}
