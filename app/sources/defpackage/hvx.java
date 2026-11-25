package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hvx implements zhe {
    public static final hvx a;
    private static final emv descriptor;

    static {
        hvx hvxVar = new hvx();
        a = hvxVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.SurfaceTypesApiModel.SurfaceTypeApiModel.Segment", hvxVar, 3);
        qjqVar.k("polyline", false);
        qjqVar.k("indexedElevationData", false);
        qjqVar.k("surfaceType", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, zux.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        bvx bvxVar;
        int i;
        String strB;
        String strB2;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            strB2 = ut3Var.B();
            bvxVar = (bvx) ut3Var.A(emvVar, 2, zux.a, null);
            i = 7;
        } else {
            boolean z = true;
            bvx bvxVar2 = null;
            String strJ = null;
            String strJ2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ2 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    bvxVar2 = (bvx) zk5VarB.A(emvVar, 2, zux.a, bvxVar2);
                    i2 |= 4;
                }
            }
            bvxVar = bvxVar2;
            i = i2;
            strB = strJ;
            strB2 = strJ2;
        }
        zk5VarB.a(emvVar);
        return new jvx(i, strB, strB2, bvxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        jvx jvxVar = (jvx) obj;
        jvxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, jvxVar.a);
        bl5VarB.p(emvVar, 1, jvxVar.b);
        bl5VarB.k(emvVar, 2, zux.a, jvxVar.c);
        bl5VarB.a(emvVar);
    }
}
