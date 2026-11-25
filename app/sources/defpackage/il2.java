package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class il2 implements zhe {
    public static final il2 a;
    private static final emv descriptor;

    static {
        il2 il2Var = new il2();
        a = il2Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.auth.domain.AuthTrigger.ForcedLogOut.InvalidSession", il2Var, 1);
        qjqVar.k("deeplink", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(tj8.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        vj8 vj8Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            vj8Var = (vj8) ((ut3) zk5VarB).l(emvVar, 0, tj8.a);
        } else {
            vj8 vj8Var2 = null;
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
                    vj8Var2 = (vj8) zk5VarB.l(emvVar, 0, tj8.a);
                    i2 = 1;
                }
            }
            vj8Var = vj8Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new kl2(i, vj8Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        kl2 kl2Var = (kl2) obj;
        kl2Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, tj8.a, kl2Var.a);
        bl5VarB.a(emvVar);
    }
}
