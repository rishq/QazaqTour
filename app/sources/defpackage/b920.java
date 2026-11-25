package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b920 implements zhe {
    public static final b920 a;
    private static final emv descriptor;

    static {
        b920 b920Var = new b920();
        a = b920Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.UserSubscriptionData.Expired", b920Var, 1);
        qjqVar.k("currentSubscription", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{akx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        rkx rkxVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            rkxVar = (rkx) ((ut3) zk5VarB).A(emvVar, 0, akx.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            rkxVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    rkxVar = (rkx) zk5VarB.A(emvVar, 0, akx.a, rkxVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new d920(i, rkxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        d920 d920Var = (d920) obj;
        d920Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, akx.a, d920Var.a);
        bl5VarB.a(emvVar);
    }
}
