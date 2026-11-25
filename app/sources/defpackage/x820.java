package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x820 implements zhe {
    public static final x820 a;
    private static final emv descriptor;

    static {
        x820 x820Var = new x820();
        a = x820Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.UserSubscriptionData.Active", x820Var, 2);
        qjqVar.k("currentSubscription", false);
        qjqVar.k("pendingSubscription", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        akx akxVar = akx.a;
        return new egh[]{akxVar, cn3.V(akxVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        rkx rkxVar;
        int i;
        rkx rkxVar2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            akx akxVar = akx.a;
            ut3 ut3Var = (ut3) zk5VarB;
            rkxVar2 = (rkx) ut3Var.A(emvVar, 0, akxVar, null);
            rkxVar = (rkx) ut3Var.l(emvVar, 1, akxVar);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            rkxVar = null;
            rkx rkxVar3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    rkxVar3 = (rkx) zk5VarB.A(emvVar, 0, akx.a, rkxVar3);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    rkxVar = (rkx) zk5VarB.l(emvVar, 1, akx.a);
                    i2 |= 2;
                }
            }
            i = i2;
            rkxVar2 = rkxVar3;
        }
        zk5VarB.a(emvVar);
        return new z820(i, rkxVar2, rkxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        z820 z820Var = (z820) obj;
        z820Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        akx akxVar = akx.a;
        rkx rkxVar = z820Var.a;
        rkx rkxVar2 = z820Var.b;
        bl5VarB.k(emvVar, 0, akxVar, rkxVar);
        if (bl5VarB.e(emvVar) || rkxVar2 != null) {
            bl5VarB.q(emvVar, 1, akxVar, rkxVar2);
        }
        bl5VarB.a(emvVar);
    }
}
