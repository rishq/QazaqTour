package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e7b implements zhe {
    public static final e7b a;
    private static final emv descriptor;

    static {
        e7b e7bVar = new e7b();
        a = e7bVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.featurebenefits.ExpiringRetentionState.Resolved", e7bVar, 3);
        qjqVar.k("currentSubscription", false);
        qjqVar.k("subscriptionDetails", false);
        qjqVar.k("renewalOffer", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{akx.a, c20.a, g2t.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        rkx rkxVar;
        j2t j2tVar;
        e20 e20Var;
        int i;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            rkxVar = (rkx) ut3Var.A(emvVar, 0, akx.a, null);
            e20Var = (e20) ut3Var.A(emvVar, 1, c20.a, null);
            j2tVar = (j2t) ut3Var.A(emvVar, 2, g2t.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            rkxVar = null;
            j2t j2tVar2 = null;
            e20 e20Var2 = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else if (iY == 0) {
                    rkxVar = (rkx) zk5VarB.A(emvVar, 0, akx.a, rkxVar);
                    i2 |= 1;
                } else if (iY == 1) {
                    e20Var2 = (e20) zk5VarB.A(emvVar, 1, c20.a, e20Var2);
                    i2 |= 2;
                } else {
                    if (iY != 2) {
                        lr6.g(iY);
                        return null;
                    }
                    j2tVar2 = (j2t) zk5VarB.A(emvVar, 2, g2t.a, j2tVar2);
                    i2 |= 4;
                }
            }
            j2tVar = j2tVar2;
            e20Var = e20Var2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new g7b(i, rkxVar, e20Var, j2tVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        g7b g7bVar = (g7b) obj;
        g7bVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, akx.a, g7bVar.a);
        bl5VarB.k(emvVar, 1, c20.a, g7bVar.b);
        bl5VarB.k(emvVar, 2, g2t.a, g7bVar.c);
        bl5VarB.a(emvVar);
    }
}
