package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ikx implements zhe {
    public static final ikx a;
    private static final emv descriptor;

    static {
        ikx ikxVar = new ikx();
        a = ikxVar;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.SubscriptionStatus.Cancelled", ikxVar, 1);
        qjqVar.k("wasTrial", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            zV = ((ut3) zk5VarB).v();
        } else {
            boolean zE = false;
            int i2 = 0;
            boolean z = true;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 0);
                    i2 = 1;
                }
            }
            zV = zE;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new kkx(i, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kkx kkxVar = (kkx) obj;
        kkxVar.getClass();
        boolean z = kkxVar.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 0, z);
        }
        bl5VarB.a(emvVar);
    }
}
