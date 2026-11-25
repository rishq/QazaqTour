package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qcs implements zhe {
    public static final qcs a;
    private static final emv descriptor;

    static {
        qcs qcsVar = new qcs();
        a = qcsVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.RecordingDetailIdentifier.bySlug", qcsVar, 1);
        qjqVar.k("slug", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        String strB;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            strB = ((ut3) zk5VarB).B();
        } else {
            int i2 = 0;
            boolean z = true;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    strJ = zk5VarB.j(emvVar, 0);
                    i2 = 1;
                }
            }
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new scs(i, strB);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        scs scsVar = (scs) obj;
        scsVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.p(emvVar, 0, scsVar.c);
        bl5VarB.a(emvVar);
    }
}
