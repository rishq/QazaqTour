package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wyi implements zhe {
    public static final wyi a;
    private static final emv descriptor;

    static {
        wyi wyiVar = new wyi();
        a = wyiVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.LoadConfig.Activities", wyiVar, 4);
        qjqVar.k("isSelfUser", false);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("isCurrentSelfUser", false);
        qjqVar.k("showActivityWidgets", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{ig3Var, ojj.a, ig3Var, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        boolean z;
        long j;
        boolean z2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            boolean zV2 = ut3Var.v();
            long jO = ut3Var.o();
            boolean zV3 = ut3Var.v();
            zV = ut3Var.v();
            z = zV2;
            j = jO;
            z2 = zV3;
            i = 15;
        } else {
            boolean z3 = true;
            boolean zE = false;
            int i2 = 0;
            long jR = 0;
            boolean zE2 = false;
            boolean zE3 = false;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z3 = false;
                } else if (iY == 0) {
                    zE3 = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    zE = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    zE2 = zk5VarB.E(emvVar, 3);
                    i2 |= 8;
                }
            }
            zV = zE2;
            z = zE3;
            j = jR;
            z2 = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new yyi(i, z, j, z2, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        yyi yyiVar = (yyi) obj;
        yyiVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.j(emvVar, 0, yyiVar.b);
        long j = yyiVar.d;
        boolean z = yyiVar.f;
        bl5VarB.g(emvVar, 1, j);
        bl5VarB.j(emvVar, 2, yyiVar.e);
        if (bl5VarB.e(emvVar) || !z) {
            bl5VarB.j(emvVar, 3, z);
        }
        bl5VarB.a(emvVar);
    }
}
