package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r2u implements zhe {
    public static final r2u a;
    private static final emv descriptor;

    static {
        r2u r2uVar = new r2u();
        a = r2uVar;
        qjq qjqVar = new qjq("com.qazaqtour.custom.route.details.data.model.response.RoutePhotosCarouselResponseApiModel.MetadataResponseApiModel", r2uVar, 1);
        qjqVar.k("itemCount", false);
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
        return new t2u(i, iK);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        t2u t2uVar = (t2u) obj;
        t2uVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.B(0, t2uVar.a, emvVar);
        bl5VarB.a(emvVar);
    }
}
