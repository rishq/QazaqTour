package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ab7 implements zhe {
    public static final ab7 a;
    private static final emv descriptor;

    static {
        ab7 ab7Var = new ab7();
        a = ab7Var;
        qjq qjqVar = new qjq("com.qazaqtour.infra.deeplink.navtypes.CustomRouteEditorAction.InitWith.ActivityRoute", ab7Var, 2);
        qjqVar.k("mapLocalId", false);
        qjqVar.k("mapRemoteId", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        return new egh[]{ojjVar, cn3.V(ojjVar)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        Long l;
        int i;
        long jO;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            jO = ut3Var.o();
            l = (Long) ut3Var.l(emvVar, 1, ojj.a);
            i = 3;
        } else {
            boolean z = true;
            long jR = 0;
            Long l2 = null;
            int i2 = 0;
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
                    l2 = (Long) zk5VarB.l(emvVar, 1, ojj.a);
                    i2 |= 2;
                }
            }
            l = l2;
            i = i2;
            jO = jR;
        }
        zk5VarB.a(emvVar);
        return new cb7(i, jO, l);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        cb7 cb7Var = (cb7) obj;
        cb7Var.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.g(emvVar, 0, cb7Var.c);
        bl5VarB.q(emvVar, 1, ojj.a, cb7Var.d);
        bl5VarB.a(emvVar);
    }
}
