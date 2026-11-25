package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dvx implements zhe {
    public static final dvx a;
    private static final emv descriptor;

    static {
        dvx dvxVar = new dvx();
        a = dvxVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.SurfaceTypesApiModel.SurfaceTypeApiModel.AggregationApiModel", dvxVar, 3);
        qjqVar.k("surfaceType", false);
        qjqVar.k("percentOfSurface", false);
        qjqVar.k("totalLength", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        fcd fcdVar = fcd.a;
        return new egh[]{zux.a, fcdVar, fcdVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bvx bvxVar;
        float fQ;
        float fQ2;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            bvxVar = (bvx) ut3Var.A(emvVar, 0, zux.a, null);
            fQ = ut3Var.q();
            fQ2 = ut3Var.q();
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            float fX = 0.0f;
            float fX2 = 0.0f;
            bvx bvxVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    bvxVar2 = (bvx) zk5VarB.A(emvVar, 0, zux.a, bvxVar2);
                    i2 |= 1;
                } else if (iY == 1) {
                    fX = zk5VarB.x(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    fX2 = zk5VarB.x(emvVar, 2);
                    i2 |= 4;
                }
            }
            bvxVar = bvxVar2;
            fQ = fX;
            fQ2 = fX2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new fvx(i, bvxVar, fQ, fQ2);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        fvx fvxVar = (fvx) obj;
        fvxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, zux.a, fvxVar.a);
        bl5VarB.H(emvVar, 1, fvxVar.b);
        bl5VarB.H(emvVar, 2, fvxVar.c);
        bl5VarB.a(emvVar);
    }
}
