package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ija implements zhe {
    public static final ija a;
    private static final emv descriptor;

    static {
        ija ijaVar = new ija();
        a = ijaVar;
        qjq qjqVar = new qjq("com.alltrails.feature.yearinreview.data.service.EndpointReelsActive.Response", ijaVar, 1);
        qjqVar.k("reel", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{qja.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        sja sjaVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            sjaVar = (sja) ((ut3) zk5VarB).A(emvVar, 0, qja.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            sjaVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    sjaVar = (sja) zk5VarB.A(emvVar, 0, qja.a, sjaVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new tja(i, sjaVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tja tjaVar = (tja) obj;
        tjaVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, qja.a, tjaVar.a);
        bl5VarB.a(emvVar);
    }
}
