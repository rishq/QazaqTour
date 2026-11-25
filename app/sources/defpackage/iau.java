package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iau implements zhe {
    public static final iau a;
    private static final emv descriptor;

    static {
        iau iauVar = new iau();
        a = iauVar;
        qjq qjqVar = new qjq("com.qazaqtour.byot.data.model.response.RoutingMetadataResponseApiModel.RouteMetadataResponseApiModel", iauVar, 3);
        qjqVar.k("smoothedElevations", false);
        qjqVar.k("metadata", false);
        qjqVar.k("location", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, cau.a, cn3.V(kau.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        mau mauVar;
        int i;
        hau hauVar;
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            hauVar = (hau) ut3Var.A(emvVar, 1, cau.a, null);
            mauVar = (mau) ut3Var.l(emvVar, 2, kau.a);
            i = 7;
        } else {
            int i2 = 0;
            boolean z = true;
            mau mauVar2 = null;
            hau hauVar2 = null;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 |= 1;
                } else if (iY == 1) {
                    hauVar2 = (hau) zk5VarB.A(emvVar, 1, cau.a, hauVar2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    mauVar2 = (mau) zk5VarB.l(emvVar, 2, kau.a);
                    i2 |= 4;
                }
            }
            mauVar = mauVar2;
            i = i2;
            hauVar = hauVar2;
            strB = strJ;
        }
        zk5VarB.a(emvVar);
        return new nau(i, strB, hauVar, mauVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        nau nauVar = (nau) obj;
        nauVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, nauVar.a);
        bl5VarB.k(emvVar, 1, cau.a, nauVar.b);
        bl5VarB.q(emvVar, 2, kau.a, nauVar.c);
        bl5VarB.a(emvVar);
    }
}
