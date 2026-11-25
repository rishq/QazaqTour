package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f2u implements zhe {
    public static final f2u a;
    private static final emv descriptor;

    static {
        f2u f2uVar = new f2u();
        a = f2uVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutePhotoTourResponseApiModel.LocationResponseApiModel", f2uVar, 4);
        qjqVar.k("distanceTo", false);
        qjqVar.k("latitude", false);
        qjqVar.k("longitude", false);
        qjqVar.k(a8k.MAP_MARKER_TYPE, false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ql9 ql9Var = ql9.a;
        return new egh[]{ql9Var, ql9Var, ql9Var, i2u.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        k2u k2uVar;
        int i;
        double d;
        double d2;
        double d3;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        Object obj = null;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            double dS = ut3Var.s();
            double dS2 = ut3Var.s();
            double dS3 = ut3Var.s();
            k2uVar = (k2u) ut3Var.A(emvVar, 3, i2u.a, null);
            i = 15;
            d = dS;
            d2 = dS2;
            d3 = dS3;
        } else {
            boolean z = true;
            double dG = 0.0d;
            double dG2 = 0.0d;
            double dG3 = 0.0d;
            k2u k2uVar2 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                obj = obj;
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    dG = zk5VarB.G(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    dG2 = zk5VarB.G(emvVar, 1);
                    i2 |= 2;
                } else if (iY == 2) {
                    dG3 = zk5VarB.G(emvVar, 2);
                    i2 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return obj;
                    }
                    k2uVar2 = (k2u) zk5VarB.A(emvVar, 3, i2u.a, k2uVar2);
                    i2 |= 8;
                }
            }
            k2uVar = k2uVar2;
            i = i2;
            d = dG;
            d2 = dG2;
            d3 = dG3;
        }
        zk5VarB.a(emvVar);
        return new h2u(i, d, d2, d3, k2uVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        h2u h2uVar = (h2u) obj;
        h2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.l(emvVar, 0, h2uVar.a);
        bl5VarB.l(emvVar, 1, h2uVar.b);
        bl5VarB.l(emvVar, 2, h2uVar.c);
        bl5VarB.k(emvVar, 3, i2u.a, h2uVar.d);
        bl5VarB.a(emvVar);
    }
}
