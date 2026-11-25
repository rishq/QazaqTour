package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kcs implements zhe {
    public static final kcs a;
    private static final emv descriptor;

    static {
        kcs kcsVar = new kcs();
        a = kcsVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.RecordingDetailIdentifier.byLocalId", kcsVar, 2);
        qjqVar.k("localId", false);
        qjqVar.k("isDownload", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ojj.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        long jO;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            zV = ut3Var.v();
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            long jR = 0;
            boolean zE = false;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    jR = zk5VarB.r(emvVar, 0);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    zE = zk5VarB.E(emvVar, 1);
                    i2 |= 2;
                }
            }
            zV = zE;
            jO = jR;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new mcs(i, jO, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        mcs mcsVar = (mcs) obj;
        mcsVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        long j = mcsVar.c;
        boolean z = mcsVar.d;
        bl5VarB.g(emvVar, 0, j);
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 1, z);
        }
        bl5VarB.a(emvVar);
    }
}
