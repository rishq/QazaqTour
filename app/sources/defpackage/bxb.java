package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bxb implements zhe {
    public static final bxb a;
    private static final emv descriptor;

    static {
        bxb bxbVar = new bxb();
        a = bxbVar;
        qjq qjqVar = new qjq("com.alltrails.explore.search.data.model.request.ExploreSuggestionsRequestApiModel.Location", bxbVar, 1);
        qjqVar.k("center", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cxb.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        exb exbVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            exbVar = (exb) ((ut3) zk5VarB).A(emvVar, 0, cxb.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            exbVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    exbVar = (exb) zk5VarB.A(emvVar, 0, cxb.a, exbVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new gxb(i, exbVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        gxb gxbVar = (gxb) obj;
        gxbVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, cxb.a, gxbVar.a);
        bl5VarB.a(emvVar);
    }
}
