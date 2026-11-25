package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vb7 implements zhe {
    public static final vb7 a;
    private static final emv descriptor;

    static {
        vb7 vb7Var = new vb7();
        a = vb7Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.VerifiedRouteSlug", vb7Var, 2);
        qjqVar.k("trailSlug", false);
        qjqVar.k("withRouteAssistantGtmModal", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{gdx.a, ig3.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        boolean zV;
        String strB;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            strB = ut3Var.B();
            zV = ut3Var.v();
            i = 3;
        } else {
            boolean z = true;
            boolean zE = false;
            int i2 = 0;
            String strJ = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    strJ = zk5VarB.j(emvVar, 0);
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
            strB = strJ;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new xb7(i, strB, zV);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        xb7 xb7Var = (xb7) obj;
        xb7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        String str = xb7Var.c;
        boolean z = xb7Var.d;
        bl5VarB.p(emvVar, 0, str);
        if (bl5VarB.e(emvVar) || z) {
            bl5VarB.j(emvVar, 1, z);
        }
        bl5VarB.a(emvVar);
    }
}
