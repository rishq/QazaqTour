package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g920 implements zhe {
    public static final g920 a;
    private static final emv descriptor;

    static {
        g920 g920Var = new g920();
        a = g920Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.purchases.domain.subscription.UserSubscriptionData.OnHold", g920Var, 1);
        qjqVar.k("subscriptionPlatform", true);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V((egh) i920.b[0].getValue())};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        smx smxVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        xvh[] xvhVarArr = i920.b;
        int i = 1;
        if (zk5VarB instanceof q78) {
            smxVar = (smx) ((ut3) zk5VarB).l(emvVar, 0, (egh) xvhVarArr[0].getValue());
        } else {
            smx smxVar2 = null;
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
                    smxVar2 = (smx) zk5VarB.l(emvVar, 0, (egh) xvhVarArr[0].getValue());
                    i2 = 1;
                }
            }
            smxVar = smxVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new i920(i, smxVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        i920 i920Var = (i920) obj;
        i920Var.getClass();
        smx smxVar = i920Var.a;
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        xvh[] xvhVarArr = i920.b;
        if (bl5VarB.e(emvVar) || smxVar != null) {
            bl5VarB.q(emvVar, 0, (egh) xvhVarArr[0].getValue(), smxVar);
        }
        bl5VarB.a(emvVar);
    }
}
