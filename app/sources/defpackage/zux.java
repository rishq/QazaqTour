package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zux implements zhe {
    public static final zux a;
    private static final emv descriptor;

    static {
        zux zuxVar = new zux();
        a = zuxVar;
        qjq qjqVar = new qjq("com.qazaqtour.overlays.data.model.SurfaceTypesApiModel.SurfaceType", zuxVar, 3);
        qjqVar.k("identifier", false);
        qjqVar.k(onh.MAP_MARKER_TYPE, false);
        qjqVar.k("color", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{gdxVar, gdxVar, gdxVar};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        String strB2;
        String strB3;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB2 = ut3Var.B();
            strB3 = ut3Var.B();
            strB = ut3Var.B();
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            String strJ = null;
            String strJ2 = null;
            String strJ3 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ2 = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    strJ3 = zk5VarB.j(emvVar, 1);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 2);
                    i2 |= 4;
                }
            }
            strB = strJ;
            strB2 = strJ2;
            strB3 = strJ3;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new bvx(strB2, i, strB3, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        bvx bvxVar = (bvx) obj;
        bvxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, bvxVar.a);
        bl5VarB.p(emvVar, 1, bvxVar.b);
        bl5VarB.p(emvVar, 2, bvxVar.c);
        bl5VarB.a(emvVar);
    }
}
