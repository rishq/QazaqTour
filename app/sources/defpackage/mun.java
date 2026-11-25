package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mun implements zhe {
    public static final mun a;
    private static final emv descriptor;

    static {
        mun munVar = new mun();
        a = munVar;
        qjq qjqVar = new qjq("com.alltrails.observations.data.models.ObservationStatsDataApiResponse", munVar, 2);
        qjqVar.k("numObservations", false);
        qjqVar.k("numSpecies", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        sug sugVar = sug.a;
        return new egh[]{sugVar, sugVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        int iK;
        int iK2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            iK2 = ut3Var.k();
            iK = ut3Var.k();
            i = 3;
        } else {
            boolean z = true;
            int iN = 0;
            int iN2 = 0;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    iN2 = zk5VarB.n(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    iN = zk5VarB.n(emvVar, 1);
                    i2 |= 2;
                }
            }
            iK = iN;
            iK2 = iN2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new oun(i, iK2, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        oun ounVar = (oun) obj;
        ounVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, ounVar.a, emvVar);
        bl5VarB.B(1, ounVar.b, emvVar);
        bl5VarB.a(emvVar);
    }
}
