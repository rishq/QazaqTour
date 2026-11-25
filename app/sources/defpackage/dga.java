package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dga implements zhe {
    public static final dga a;
    private static final emv descriptor;

    static {
        dga dgaVar = new dga();
        a = dgaVar;
        qjq qjqVar = new qjq("com.qazaqtour.navigator.data.service.EndpointGetTrailNavigatorModalData.Response", dgaVar, 1);
        qjqVar.k("navModal", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(fga.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hga hgaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            hgaVar = (hga) ((ut3) zk5VarB).l(emvVar, 0, fga.a);
        } else {
            hga hgaVar2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    hgaVar2 = (hga) zk5VarB.l(emvVar, 0, fga.a);
                    i2 = 1;
                }
            }
            hgaVar = hgaVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new iga(i, hgaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        iga igaVar = (iga) obj;
        igaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, fga.a, igaVar.a);
        bl5VarB.a(emvVar);
    }
}
