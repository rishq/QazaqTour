package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vql implements zhe {
    public static final vql a;
    private static final emv descriptor;

    static {
        vql vqlVar = new vql();
        a = vqlVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.NavigationEntry.Authentication", vqlVar, 1);
        qjqVar.k("deeplink", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{tj8.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vj8 vj8Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            vj8Var = (vj8) ((ut3) zk5VarB).A(emvVar, 0, tj8.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            vj8Var = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    vj8Var = (vj8) zk5VarB.A(emvVar, 0, tj8.a, vj8Var);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new xql(i, vj8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xql xqlVar = (xql) obj;
        xqlVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, tj8.a, xqlVar.b);
        bl5VarB.a(emvVar);
    }
}
