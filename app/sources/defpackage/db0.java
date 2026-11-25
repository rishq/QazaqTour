package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class db0 implements zhe {
    public static final db0 a;
    private static final emv descriptor;

    static {
        db0 db0Var = new db0();
        a = db0Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.experiment.experiments.payload.locationbatching.AmplitudeLocationBatchingPayload", db0Var, 1);
        qjqVar.k("max_update_interval", false);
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
        return new fb0(i, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fb0 fb0Var = (fb0) obj;
        fb0Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, fb0Var.a, emvVar);
        bl5VarB.a(emvVar);
    }
}
