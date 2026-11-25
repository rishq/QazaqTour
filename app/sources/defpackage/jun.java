package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jun implements zhe {
    public static final jun a;
    private static final emv descriptor;

    static {
        jun junVar = new jun();
        a = junVar;
        qjq qjqVar = new qjq("com.qazaqtour.observations.data.models.ObservationStatsApiResponse", junVar, 1);
        qjqVar.k("stats", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{mun.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        oun ounVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            ounVar = (oun) ((ut3) zk5VarB).A(emvVar, 0, mun.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            ounVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ounVar = (oun) zk5VarB.A(emvVar, 0, mun.a, ounVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new lun(i, ounVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        lun lunVar = (lun) obj;
        lunVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, mun.a, lunVar.a);
        bl5VarB.a(emvVar);
    }
}
