package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class trl implements zhe {
    public static final trl a;
    private static final emv descriptor;

    static {
        trl trlVar = new trl();
        a = trlVar;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.NavigationEntry.External", trlVar, 1);
        qjqVar.k("deeplinkUri", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ik8.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hk8 hk8Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            hk8Var = (hk8) ((ut3) zk5VarB).A(emvVar, 0, ik8.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            hk8Var = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    hk8Var = (hk8) zk5VarB.A(emvVar, 0, ik8.a, hk8Var);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new vrl(i, hk8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vrl vrlVar = (vrl) obj;
        vrlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, ik8.a, vrlVar.b);
        bl5VarB.a(emvVar);
    }
}
