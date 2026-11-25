package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rlx implements zhe {
    public static final rlx a;
    private static final emv descriptor;

    static {
        rlx rlxVar = new rlx();
        a = rlxVar;
        qjq qjqVar = new qjq("com.alltrails.infra.deeplink.navtypes.SubscriptionManagementScreen.RetentionOffer", rlxVar, 1);
        qjqVar.k("renewalOffer", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(g2t.a)};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        j2t j2tVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            j2tVar = (j2t) ((ut3) zk5VarB).l(emvVar, 0, g2t.a);
        } else {
            j2t j2tVar2 = null;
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
                    j2tVar2 = (j2t) zk5VarB.l(emvVar, 0, g2t.a);
                    i2 = 1;
                }
            }
            j2tVar = j2tVar2;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new tlx(i, j2tVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        tlx tlxVar = (tlx) obj;
        tlxVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.q(emvVar, 0, g2t.a, tlxVar.a);
        bl5VarB.a(emvVar);
    }
}
