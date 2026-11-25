package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class yla implements zhe {
    public static final yla a;
    private static final emv descriptor;

    static {
        yla ylaVar = new yla();
        a = ylaVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.data.subscription.EndpointResumeRecurlySubscription.Response", ylaVar, 1);
        qjqVar.k("currentSubscription", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{q27.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        y27 y27Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            y27Var = (y27) ((ut3) zk5VarB).A(emvVar, 0, q27.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            y27Var = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    y27Var = (y27) zk5VarB.A(emvVar, 0, q27.a, y27Var);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ama(i, y27Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ama amaVar = (ama) obj;
        amaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, q27.a, amaVar.a);
        bl5VarB.a(emvVar);
    }
}
