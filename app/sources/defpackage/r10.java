package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r10 implements zhe {
    public static final r10 a;
    private static final emv descriptor;

    static {
        r10 r10Var = new r10();
        a = r10Var;
        qjq qjqVar = new qjq("com.alltrails.infra.purchases.domain.subscription.AllTrailsSubscription.BillingPeriod.Months", r10Var, 1);
        qjqVar.k("value", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            iK = ((ut3) zk5VarB).k();
        } else {
            int iN = 0;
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
                    iN = zk5VarB.n(emvVar, 0);
                    i2 = 1;
                }
            }
            iK = iN;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new t10(i, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        t10 t10Var = (t10) obj;
        t10Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, t10Var.a, emvVar);
        bl5VarB.a(emvVar);
    }
}
