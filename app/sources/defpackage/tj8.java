package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tj8 implements zhe {
    public static final tj8 a;
    private static final emv descriptor;

    static {
        tj8 tj8Var = new tj8();
        a = tj8Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.DeepLinkingResult.DeepLinkingSuccess", tj8Var, 2);
        qjqVar.k("deeplinkUri", false);
        qjqVar.k("navStack", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ik8.a, pol.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        hk8 hk8Var;
        rol rolVar;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            hk8Var = (hk8) ut3Var.A(emvVar, 0, ik8.a, null);
            rolVar = (rol) ut3Var.A(emvVar, 1, pol.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            hk8Var = null;
            rol rolVar2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    hk8Var = (hk8) zk5VarB.A(emvVar, 0, ik8.a, hk8Var);
                    i2 |= 1;
                } else {
                    if (iY != 1) {
                        lr6.g(iY);
                        return null;
                    }
                    rolVar2 = (rol) zk5VarB.A(emvVar, 1, pol.a, rolVar2);
                    i2 |= 2;
                }
            }
            rolVar = rolVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new vj8(i, hk8Var, rolVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        vj8 vj8Var = (vj8) obj;
        vj8Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, ik8.a, vj8Var.a);
        bl5VarB.k(emvVar, 1, pol.a, vj8Var.b);
        bl5VarB.a(emvVar);
    }
}
