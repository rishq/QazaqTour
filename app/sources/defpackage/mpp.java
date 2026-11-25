package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mpp implements zhe {
    public static final mpp a;
    private static final emv descriptor;

    static {
        mpp mppVar = new mpp();
        a = mppVar;
        qjq qjqVar = new qjq("com.qazaqtour.shared.page.ui.data.envelope.PartnerCollectionEnvelopeDto", mppVar, 1);
        qjqVar.k("partner_collection", false);
        descriptor = qjqVar;
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{ah6.a};
    }

    @Override // defpackage.egh
    public final Object deserialize(xh8 xh8Var) {
        ch6 ch6Var;
        emv emvVar = descriptor;
        zk5 zk5VarB = xh8Var.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            ch6Var = (ch6) ((ut3) zk5VarB).A(emvVar, 0, ah6.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            ch6Var = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    ch6Var = (ch6) zk5VarB.A(emvVar, 0, ah6.a, ch6Var);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new opp(i, ch6Var);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa taaVar, Object obj) {
        opp oppVar = (opp) obj;
        oppVar.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = taaVar.b(emvVar);
        bl5VarB.k(emvVar, 0, ah6.a, oppVar.a);
        bl5VarB.a(emvVar);
    }
}
