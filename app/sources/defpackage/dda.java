package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dda implements zhe {
    public static final dda a;
    private static final emv descriptor;

    static {
        dda ddaVar = new dda();
        a = ddaVar;
        qjq qjqVar = new qjq("com.alltrails.landmark.lens.data.service.EndpointExploreLandmarks.ArFinderLandmarksRequestApiModel.Location", ddaVar, 2);
        qjqVar.k("center", false);
        qjqVar.k("maxRadius", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{eda.a, sug.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        gda gdaVar;
        int iK;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            gdaVar = (gda) ut3Var.A(emvVar, 0, eda.a, null);
            iK = ut3Var.k();
            i = 3;
        } else {
            boolean z = true;
            int iN = 0;
            int i2 = 0;
            gda gdaVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    gdaVar2 = (gda) zk5VarB.A(emvVar, 0, eda.a, gdaVar2);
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
            gdaVar = gdaVar2;
            iK = iN;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new ida(i, gdaVar, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        ida idaVar = (ida) obj;
        idaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, eda.a, idaVar.a);
        bl5VarB.B(1, idaVar.b, emvVar);
        bl5VarB.a(emvVar);
    }
}
