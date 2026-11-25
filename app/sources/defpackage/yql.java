package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yql implements zhe {
    public static final yql a;
    private static final emv descriptor;

    static {
        yql yqlVar = new yql();
        a = yqlVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.Challenge", yqlVar, 3);
        qjqVar.k("challengeId", false);
        qjqVar.k("shouldAutoJoin", false);
        qjqVar.k("shouldShare", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{gdx.a, ig3Var, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        String strB;
        boolean zV2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            zV2 = ut3Var.v();
            zV = ut3Var.v();
            i = 7;
        } else {
            boolean z = true;
            boolean zE = false;
            boolean zE2 = false;
            int i2 = 0;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE2 = zk5VarB.E(emvVar, 1);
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
            zV = zE;
            strB = strJ;
            zV2 = zE2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new arl(strB, i, zV2, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        arl arlVar = (arl) obj;
        arlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, arlVar.b);
        bl5VarB.j(emvVar, 1, arlVar.c);
        bl5VarB.j(emvVar, 2, arlVar.d);
        bl5VarB.a(emvVar);
    }
}
