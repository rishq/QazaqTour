package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yts implements zhe {
    public static final yts a;
    private static final emv descriptor;

    static {
        yts ytsVar = new yts();
        a = ytsVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.rei.ReiMembershipState.PremiumUser.DiscountInactive.PendingDiscountClaimed", ytsVar, 4);
        qjqVar.k("memberId", false);
        qjqVar.k("currentSub", false);
        qjqVar.k("pendingDiscount", false);
        qjqVar.k("upgradeOffer", false);
        descriptor = qjqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = aus.e;
        return new egh[]{gdx.a, akx.a, xvhVarArr[2].getValue(), cn3.V((egh) xvhVarArr[3].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        wrs wrsVar;
        int i;
        wrs wrsVar2;
        rkx rkxVar;
        String str;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = aus.e;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            rkx rkxVar2 = (rkx) ut3Var.A(emvVar, 1, akx.a, null);
            wrs wrsVar3 = (wrs) ut3Var.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), null);
            wrsVar = (wrs) ut3Var.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
            i = 15;
            wrsVar2 = wrsVar3;
            rkxVar = rkxVar2;
            str = strB;
        } else {
            int i2 = 0;
            boolean z = true;
            wrs wrsVar4 = null;
            wrs wrsVar5 = null;
            rkx rkxVar3 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    rkxVar3 = (rkx) zk5VarB.A(emvVar, 1, akx.a, rkxVar3);
                    i2 |= 2;
                } else if (iY == 2) {
                    wrsVar5 = (wrs) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), wrsVar5);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    wrsVar4 = (wrs) zk5VarB.l(emvVar, 3, (egh) xvhVarArr[3].getValue());
                    i2 |= 8;
                }
            }
            wrsVar = wrsVar4;
            i = i2;
            wrsVar2 = wrsVar5;
            rkxVar = rkxVar3;
            str = strJ;
        }
        zk5VarB.a(emvVar);
        return new aus(i, str, rkxVar, wrsVar2, wrsVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        aus ausVar = (aus) obj;
        ausVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = aus.e;
        bl5VarB.p(emvVar, 0, ausVar.a);
        bl5VarB.k(emvVar, 1, akx.a, ausVar.b);
        bl5VarB.k(emvVar, 2, (egh) xvhVarArr[2].getValue(), ausVar.c);
        bl5VarB.q(emvVar, 3, (egh) xvhVarArr[3].getValue(), ausVar.d);
        bl5VarB.a(emvVar);
    }
}
