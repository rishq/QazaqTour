package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dzi implements zhe {
    public static final dzi a;
    private static final emv descriptor;

    static {
        dzi dziVar = new dzi();
        a = dziVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.LoadConfig.CustomRoutesAndMaps", dziVar, 3);
        qjqVar.k("isSelfUser", false);
        qjqVar.k("isCurrentSelfUser", false);
        qjqVar.k("userRemoteId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{ig3Var, ig3Var, ojj.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        boolean zV;
        boolean zV2;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            i = 7;
            zV = ut3Var.v();
            zV2 = ut3Var.v();
            jO = ut3Var.o();
        } else {
            boolean z = true;
            boolean zE = false;
            long jR = 0;
            int i2 = 0;
            boolean zE2 = false;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    zE2 = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    jR = zk5VarB.r(emvVar, 2);
                    i2 |= 4;
                }
            }
            i = i2;
            zV = zE2;
            zV2 = zE;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new fzi(jO, zV, i, zV2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fzi fziVar = (fzi) obj;
        fziVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.j(emvVar, 0, fziVar.b);
        bl5VarB.j(emvVar, 1, fziVar.d);
        bl5VarB.g(emvVar, 2, fziVar.e);
        bl5VarB.a(emvVar);
    }
}
