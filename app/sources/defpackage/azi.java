package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class azi implements zhe {
    public static final azi a;
    private static final emv descriptor;

    static {
        azi aziVar = new azi();
        a = aziVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.LoadConfig.Completed", aziVar, 4);
        qjqVar.k("isSelfUser", false);
        qjqVar.k("userRemoteId", false);
        qjqVar.k("isCurrentSelfUser", false);
        qjqVar.k("userUuid", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        egh eghVarV = cn3.V(x30.a);
        ig3 ig3Var = ig3.a;
        return new egh[]{ig3Var, ojj.a, ig3Var, eghVarV};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int i;
        mb20 mb20Var;
        boolean z;
        long j;
        boolean z2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            boolean zV = ut3Var.v();
            long jO = ut3Var.o();
            boolean zV2 = ut3Var.v();
            z30 z30Var = (z30) ut3Var.l(emvVar, 3, x30.a);
            i = 15;
            mb20Var = z30Var != null ? z30Var.a : null;
            z = zV;
            j = jO;
            z2 = zV2;
        } else {
            boolean z3 = true;
            boolean zE = false;
            boolean zE2 = false;
            long jR = 0;
            mb20 mb20Var2 = null;
            int i2 = 0;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z3 = false;
                } else if (iY == 0) {
                    zE = zk5VarB.E(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    jR = zk5VarB.r(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    zE2 = zk5VarB.E(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    z30 z30Var2 = (z30) zk5VarB.l(emvVar, 3, x30.a);
                    mb20Var2 = z30Var2 != null ? z30Var2.a : null;
                    i2 |= 8;
                }
            }
            i = i2;
            mb20Var = mb20Var2;
            z = zE;
            j = jR;
            z2 = zE2;
        }
        zk5VarB.a(emvVar);
        return new czi(i, z, j, z2, mb20Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        czi cziVar = (czi) obj;
        cziVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.j(emvVar, 0, cziVar.b);
        long j = cziVar.d;
        mb20 mb20Var = cziVar.f;
        bl5VarB.g(emvVar, 1, j);
        bl5VarB.j(emvVar, 2, cziVar.e);
        if (bl5VarB.e(emvVar) || mb20Var != null) {
            bl5VarB.q(emvVar, 3, x30.a, mb20Var != null ? new z30(mb20Var) : null);
        }
        bl5VarB.a(emvVar);
    }
}
