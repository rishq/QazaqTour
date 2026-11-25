package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sb7 implements zhe {
    public static final sb7 a;
    private static final emv descriptor;

    static {
        sb7 sb7Var = new sb7();
        a = sb7Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.VerifiedRoute", sb7Var, 3);
        qjqVar.k("trailRemoteId", false);
        qjqVar.k("openRouteAssistantMenu", true);
        qjqVar.k("withRouteAssistantGtmModal", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ig3 ig3Var = ig3.a;
        return new egh[]{ojj.a, ig3Var, ig3Var};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        long j;
        boolean z;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            boolean zV2 = ut3Var.v();
            zV = ut3Var.v();
            j = jO;
            z = zV2;
            i = 7;
        } else {
            boolean z2 = true;
            boolean zE = false;
            int i2 = 0;
            long jR = 0;
            boolean zE2 = false;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    zE2 = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                }
            }
            zV = zE2;
            j = jR;
            z = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ub7(j, z, i, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ub7 ub7Var = (ub7) obj;
        ub7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = ub7Var.c;
        boolean z = ub7Var.e;
        boolean z2 = ub7Var.d;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || z2) {
            bl5VarB.j(emvVar, 1, z2);
        }
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 2, z);
        }
        bl5VarB.a(emvVar);
    }
}
