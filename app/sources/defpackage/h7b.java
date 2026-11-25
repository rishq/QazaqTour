package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h7b implements zhe {
    public static final h7b a;
    private static final emv descriptor;

    static {
        h7b h7bVar = new h7b();
        a = h7bVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.premium.upsell.ui.featurebenefits.ExpiringRetentionState.Unresolved", h7bVar, 1);
        qjqVar.k("renewalOffer", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{g2t.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        j2t j2tVar;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            j2tVar = (j2t) ((ut3) zk5VarB).A(emvVar, 0, g2t.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            j2tVar = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    j2tVar = (j2t) zk5VarB.A(emvVar, 0, g2t.a, j2tVar);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new j7b(i, j2tVar);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        j7b j7bVar = (j7b) obj;
        j7bVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, g2t.a, j7bVar.a);
        bl5VarB.a(emvVar);
    }
}
